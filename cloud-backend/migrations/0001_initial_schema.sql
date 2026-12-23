CREATE TABLE IF NOT EXISTS users (
    id TEXT PRIMARY KEY,
    email_hash TEXT UNIQUE,
    account_status TEXT NOT NULL DEFAULT 'active'
        CHECK (account_status IN ('active', 'suspended', 'deleted')),
    plan TEXT NOT NULL DEFAULT 'free'
        CHECK (plan IN ('free', 'premium')),
    created_at TEXT NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TEXT NOT NULL DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE IF NOT EXISTS devices (
    id TEXT PRIMARY KEY,
    user_id TEXT NOT NULL,
    device_label TEXT,
    platform TEXT NOT NULL DEFAULT 'android',
    app_version TEXT,
    device_status TEXT NOT NULL DEFAULT 'active'
        CHECK (device_status IN ('active', 'revoked')),
    registered_at TEXT NOT NULL DEFAULT CURRENT_TIMESTAMP,
    last_seen_at TEXT,
    FOREIGN KEY (user_id) REFERENCES users(id)
        ON DELETE CASCADE
);

CREATE TABLE IF NOT EXISTS security_events (
    id TEXT PRIMARY KEY,
    user_id TEXT NOT NULL,
    device_id TEXT,
    event_type TEXT NOT NULL,
    severity TEXT NOT NULL DEFAULT 'info'
        CHECK (severity IN ('info', 'low', 'medium', 'high', 'critical')),
    description TEXT,
    created_at TEXT NOT NULL DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (user_id) REFERENCES users(id)
        ON DELETE CASCADE,
    FOREIGN KEY (device_id) REFERENCES devices(id)
        ON DELETE SET NULL
);

CREATE INDEX IF NOT EXISTS idx_devices_user
ON devices(user_id);

CREATE INDEX IF NOT EXISTS idx_events_user_created
ON security_events(user_id, created_at);
