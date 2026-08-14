CREATE DATABASE SalesDB;

USE SalesDB;

CREATE SCHEMA sales;

CREATE LOGIN app_reader
    WITH PASSWORD = 'SalesDb123',
    CHECK_POLICY = ON;
CREATE USER app_reader FOR LOGIN app_reader;
GRANT SELECT ON SCHEMA::sales TO app_reader;
DENY INSERT, UPDATE, DELETE, ALTER ON SCHEMA::sales TO app_reader;
DENY CREATE TABLE TO app_reader;
CREATE TABLE sales.Customer (
    CustomerId    INT IDENTITY(1,1) PRIMARY KEY,
    UserName      NVARCHAR(50) NOT NULL UNIQUE,
    PasswordHash  VARBINARY(256) NOT NULL,
    CreatedAt     DATETIME2 NOT NULL DEFAULT SYSUTCDATETIME()
);
INSERT INTO sales.Customer (UserName, PasswordHash)
VALUES
    (N'sara_ahmed',  0x0102030405),
    (N'omar_khaled', 0x0607080910),
    (N'???? ????',   0x1112131415);
SELECT * FROM sales.Customer;

USE SalesDB;
SELECT CustomerId, UserName, PasswordHash FROM sales.Customer 
WHERE UserName IN ('testuser1', 'testuser2');


SELECT SUSER_NAME(), CURRENT_USER;