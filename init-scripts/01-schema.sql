-- Crear base de trabajo: schema y search_path
CREATE SCHEMA IF NOT EXISTS data;

-- Establecer permisos
GRANT ALL PRIVILEGES ON SCHEMA data TO developer;
-- Asegurar search_path a nivel BD y usuario
ALTER DATABASE db_dn_formaciones SET search_path = data, public;
ALTER USER developer SET search_path = data, public;

-- Permisos sobre el schema
GRANT ALL PRIVILEGES ON SCHEMA data TO developer;
