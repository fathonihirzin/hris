CREATE SCHEMA IF NOT EXISTS hris_sc;

CREATE TABLE IF NOT EXISTS hris_sc.users (
    id BIGSERIAL PRIMARY KEY,
    email VARCHAR(255) UNIQUE NOT NULL,
    password VARCHAR(255) NOT NULL,
    name VARCHAR(255) NOT NULL
    );

CREATE TABLE IF NOT EXISTS hris_sc.competencies (
    id BIGSERIAL PRIMARY KEY,
    name VARCHAR(255) NOT NULL UNIQUE
    );

CREATE TABLE IF NOT EXISTS hris_sc.employees (
    id BIGSERIAL PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    gender VARCHAR(10) NOT NULL CHECK (gender IN ('MALE', 'FEMALE')),
    join_date DATE NOT NULL,
    email VARCHAR(255) UNIQUE NOT NULL,
    position VARCHAR(255) NOT NULL,
    created_at TIMESTAMP NOT NULL DEFAULT NOW()
    );

CREATE TABLE IF NOT EXISTS hris_sc.employee_competencies (
    id BIGSERIAL PRIMARY KEY,
    employee_id BIGINT NOT NULL REFERENCES hris_sc.employees(id) ON DELETE CASCADE,
    competency_id BIGINT NOT NULL REFERENCES hris_sc.competencies(id),
    grade CHAR(1) NOT NULL CHECK (grade IN ('A', 'B', 'C', 'D')),
    certificate_path VARCHAR(500),
    UNIQUE (employee_id, competency_id)
    );