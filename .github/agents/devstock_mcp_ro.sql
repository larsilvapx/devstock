SELECT current_database(), current_user;

SELECT rolname
FROM pg_roles
WHERE rolname = 'devstock_mcp_ro';

SELECT nspname, nspacl
FROM pg_namespace
WHERE nspname = 'public';

SELECT
    n.nspname AS schema,
    c.relname AS objeto,
    c.relkind,
    grantee.rolname,
    privilege_type
FROM pg_class c
JOIN pg_namespace n ON n.oid = c.relnamespace
JOIN aclexplode(COALESCE(c.relacl, acldefault(c.relkind::"char", c.relowner))) acl
  ON true
JOIN pg_roles grantee ON grantee.oid = acl.grantee
WHERE n.nspname = 'public'
  AND grantee.rolname = 'public';

GRANT CONNECT ON DATABASE devstock TO devstock_mcp_ro;
GRANT USAGE ON SCHEMA public TO devstock_mcp_ro;
GRANT SELECT ON ALL TABLES IN SCHEMA public TO devstock_mcp_ro;
ALTER DEFAULT PRIVILEGES IN SCHEMA public
GRANT SELECT ON TABLES TO devstock_mcp_ro;

  