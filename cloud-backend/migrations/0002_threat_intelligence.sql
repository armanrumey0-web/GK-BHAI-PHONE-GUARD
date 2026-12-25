CREATE TABLE IF NOT EXISTS threat_indicators (
    id TEXT PRIMARY KEY,
    indicator_type TEXT NOT NULL
        CHECK (indicator_type IN ('IP', 'DOMAIN', 'URL', 'MD5', 'SHA1', 'SHA256')),
    indicator_value TEXT NOT NULL,
    source TEXT NOT NULL,
    confidence INTEGER NOT NULL DEFAULT 0
        CHECK (confidence BETWEEN 0 AND 100),
    first_seen TEXT,
    last_seen TEXT,
    created_at TEXT NOT NULL DEFAULT CURRENT_TIMESTAMP,
    UNIQUE (indicator_type, indicator_value, source)
);

CREATE INDEX IF NOT EXISTS idx_threat_indicator_lookup
ON threat_indicators(indicator_type, indicator_value);

CREATE INDEX IF NOT EXISTS idx_threat_indicator_confidence
ON threat_indicators(confidence DESC);

CREATE TABLE IF NOT EXISTS threat_feed_status (
    source TEXT PRIMARY KEY,
    status TEXT NOT NULL DEFAULT 'pending'
        CHECK (status IN ('pending', 'success', 'failed')),
    records_count INTEGER NOT NULL DEFAULT 0,
    last_sync TEXT,
    last_error TEXT,
    updated_at TEXT NOT NULL DEFAULT CURRENT_TIMESTAMP
);
