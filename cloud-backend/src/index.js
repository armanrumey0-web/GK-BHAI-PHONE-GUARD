const HEADERS = {
    "Content-Type": "application/json; charset=utf-8",
    "Cache-Control": "no-store",
    "X-Content-Type-Options": "nosniff",
    "X-Frame-Options": "DENY",
    "Referrer-Policy": "no-referrer",
    "Content-Security-Policy": "default-src 'none'"
};

function json(data, status = 200) {
    return new Response(JSON.stringify(data), {
        status,
        headers: HEADERS
    });
}

async function checkDatabase(env) {
    try {
        if (!env.DB) {
            return "not_configured";
        }

        await env.DB.prepare("SELECT 1").first();
        return "connected";
    } catch {
        return "unavailable";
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
                service: env.APP_NAME || "GK-BHAI PHONE GUARD",
                status: "online",
                api_version: env.API_VERSION || "1.0.0"
            });
        }

        if (url.pathname === "/api/v1/status") {
            const database = await checkDatabase(env);

            return json({
                success: true,
                service: env.APP_NAME || "GK-BHAI PHONE GUARD",
                api_status: "online",
                database_status: database,
                environment: env.ENVIRONMENT || "development"
            });
        }

        return json({
            success: false,
            error: "NOT_FOUND"
        }, 404);
    }
};
