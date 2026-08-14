USE master;
GO

CREATE  LOGIN app_writer
    WITH PASSWORD = 'SalesDbWriter123',
    CHECK_POLICY = ON;
	USE SalesDB;
CREATE USER app_writer FOR LOGIN app_writer;

GRANT INSERT ON SCHEMA::sales TO app_writer;

DENY SELECT, UPDATE, DELETE, ALTER ON SCHEMA::sales TO app_writer;
DENY CREATE TABLE TO app_writer;


