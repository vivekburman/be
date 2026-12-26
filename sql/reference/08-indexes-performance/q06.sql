CREATE INDEX idx_scratch_temp ON products (name);
SELECT count(*) FROM pg_indexes WHERE indexname = 'idx_scratch_temp';

DROP INDEX idx_scratch_temp;
SELECT count(*) FROM pg_indexes WHERE indexname = 'idx_scratch_temp';
