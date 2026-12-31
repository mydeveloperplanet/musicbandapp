-- Empties every application table and restarts the identities, so generated ids are predictable.
-- Liquibase owns the schema; its own tables are kept.
DO $$
DECLARE
    tables text;
BEGIN
    SELECT string_agg(format('%I.%I', schemaname, tablename), ', ')
      INTO tables
      FROM pg_tables
     WHERE schemaname = 'public'
       AND tablename NOT IN ('databasechangelog', 'databasechangeloglock');
    IF tables IS NOT NULL THEN
        EXECUTE 'TRUNCATE TABLE ' || tables || ' RESTART IDENTITY CASCADE';
    END IF;
END
$$;
