CREATE TABLE IF NOT EXISTS users (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    username TEXT UNIQUE NOT NULL,
    password TEXT NOT NULL,
    role INTEGER NOT NULL DEFAULT 0
);

CREATE TABLE IF NOT EXISTS agent (
    name TEXT,
    id INTEGER CONSTRAINT agent_pk PRIMARY KEY AUTOINCREMENT,
    desc TEXT,
    content TEXT,
    icon TEXT
);

CREATE TABLE IF NOT EXISTS favorites (
    userId INT,
    agentId INT,
    PRIMARY KEY (userId, agentId)
);

CREATE TABLE IF NOT EXISTS history (
    sessionId TEXT NOT NULL CONSTRAINT history_pk PRIMARY KEY,
    userId INTEGER NOT NULL,
    title TEXT NOT NULL,
    message TEXT NOT NULL,
    "update" TEXT NOT NULL
);
CREATE INDEX IF NOT EXISTS history_userId_index ON history (userId);

CREATE TABLE IF NOT EXISTS usage (
    model TEXT,
    userId INTEGER
);
CREATE INDEX IF NOT EXISTS usage_model_index ON usage (model);
CREATE INDEX IF NOT EXISTS usage_userId_index ON usage (userId);
