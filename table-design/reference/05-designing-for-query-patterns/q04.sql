CREATE TABLE counter_shards (
    counter_name TEXT NOT NULL,
    shard_id     INTEGER NOT NULL,
    value        BIGINT NOT NULL DEFAULT 0,
    PRIMARY KEY (counter_name, shard_id)
);
