CREATE USER authentik_db_user WITH PASSWORD 'authentik_db_pass';
CREATE DATABASE authentik_db OWNER authentik_db_user;
GRANT ALL PRIVILEGES ON DATABASE authentik_db TO authentik_db_user;

CREATE USER backoffice_db_user WITH PASSWORD 'backoffice_db_pass';
CREATE DATABASE asigurari_backoffice_db OWNER backoffice_db_user;
GRANT ALL PRIVILEGES ON DATABASE authentik_db TO authentik_db_user;
