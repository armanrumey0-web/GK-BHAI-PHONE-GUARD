const HEADERS = {
    "Content-Type": "application/json; charset=utf-8",
    "Cache-Control": "no-store",
    "X-Content-Type-Options": "nosniff",
    "X-Frame-Options": "DENY",
    "Referrer-Policy": "no-referrer",
    "Content-Security-Policy": "default-src 'none'"
};

const ALLOWED_TYPES = new Set([
    "IP", "DOMAIN", "URL", "MD5", "SHA1", "SHA256"
]);

function json(data, status = 200) {
    return new Response(JSON.stringify(data), {
        status,
        headers: HEADERS
    });
}

function databaseUnavailable() {
    return json({
        success: false,
        error: "DATABASE_UNAVAILABLE"
    }, 503);
}

async function checkDatabase(env) {
    try {
        if (!env.DB) return "not_configured";

        await env.DB.prepare("SELECT 1").first();
        return "connected";
    } catch {
        return "unavailable";
    }
}

async function threatSummary(env) {
    if (!env.DB) return databaseUnavailable();

    try {
        const [total, byType, feeds] = await Promise.all([
            env.DB.prepare(
                "SELECT COUNT(*) AS total FROM threat_indicators"
            ).first(),

            env.DB.prepare(`
                SELECT indicator_type, COUNT(*) AS count
                FROM threat_indicators
                GROUP BY indicator_type
                ORDER BY indicator_type
            `).all(),

            env.DB.prepare(`
                SELECT status, COUNT(*) AS count
                FROM threat_feed_status
                GROUP BY status
            `).all()
        ]);

        return json({
            success: true,
            total_indicators: total?.total ?? 0,
            by_type: byType.results ?? [],
            feed_status: feeds.results ?? []
        });
    } catch {
        return databaseUnavailable();
    }
}

async function threatFeeds(env) {
    if (!env.DB) return databaseUnavailable();

    try {
        const result = await env.DB.prepare(`
            SELECT source, status, records_count, last_sync
            FROM threat_feed_status
            ORDER BY source
        `).all();

        return json({
            success: true,
            feeds: result.results ?? []
        });
    } catch {
        return databaseUnavailable();
    }
}

async function searchThreats(url, env) {
    if (!env.DB) return databaseUnavailable();

    const type = (url.searchParams.get("type") || "").toUpperCase();
    const value = (url.searchParams.get("value") || "").trim();

    if (!ALLOWED_TYPES.has(type)) {
        return json({
            success: false,
            error: "INVALID_INDICATOR_TYPE"
        }, 400);
    }

    if (
        value.length < 1 ||
        value.length > 2048 ||
        /[\u0000-\u001F\u007F]/.test(value)
    ) {
        return json({
            success: false,
            error: "INVALID_INDICATOR_VALUE"
        }, 400);
    }

    try {
        const result = await env.DB.prepare(`
            SELECT indicator_type, indicator_value, source,
                   confidence, first_seen, last_seen
            FROM threat_indicators
            WHERE indicator_type = ? AND indicator_value = ?
            ORDER BY confidence DESC
            LIMIT 20
        `).bind(type, value).all();

        return json({
            success: true,
            found: (result.results ?? []).length > 0,
            count: (result.results ?? []).length,
            results: result.results ?? []
        });
    } catch {
        return databaseUnavailable();
    }
}

export default {
    async fetch(request, env) {
        const url = new URL(request.url);

        if (request.method !== "GET") {
            return json({
                success: false,
                error: "METHOD_NOT_ALLOWED"
            }, 405);
        }

        if (url.pathname === "/health") {
            return json({
                success: true,
                service: env.APP_NAME || "MALWARE ANALYSTS",
                status: "online",
                api_version: env.API_VERSION || "1.1.0"
            });
        }

        if (url.pathname === "/api/v1/status") {
            const database = await checkDatabase(env);

            return json({
                success: true,
                service: env.APP_NAME || "MALWARE ANALYSTS",
                api_status: "online",
                database_status: database,
                environment: env.ENVIRONMENT || "development"
            });
        }

        if (url.pathname === "/api/v1/threats/summary") {
            return threatSummary(env);
        }

        if (url.pathname === "/api/v1/threats/feeds") {
            return threatFeeds(env);
        }

        if (url.pathname === "/api/v1/threats/search") {
            return searchThreats(url, env);
        }

        return json({
            success: false,
            error: "NOT_FOUND"
        }, 404);
    }
};
