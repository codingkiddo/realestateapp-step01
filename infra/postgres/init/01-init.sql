-- NOTE: docker-entrypoint-initdb.d/*.sql runs via `psql` with ON_ERROR_STOP=1.
-- IMPORTANT: `CREATE DATABASE` cannot run inside a transaction block.
-- This file is intended for FIRST INIT only (it won't re-run if the volume already exists).

-- Create roles
CREATE USER realestate WITH PASSWORD 'realestate';
CREATE USER keycloak  WITH PASSWORD 'keycloak';

-- Create databases
CREATE DATABASE realestate OWNER realestate;
CREATE DATABASE keycloak  OWNER keycloak;

-- Enable extensions for app DB
\connect realestate
CREATE EXTENSION IF NOT EXISTS postgis;
CREATE EXTENSION IF NOT EXISTS pgcrypto;
