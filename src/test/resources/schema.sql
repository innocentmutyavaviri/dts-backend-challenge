CREATE SCHEMA case_worker;

CREATE TABLE IF NOT EXISTS t_case_worker
(
    id UUID NOT NULL,
    title VARCHAR(25),
    description VARCHAR(255) DEFAULT NULL,
    status VARCHAR(25),
    due_date VARCHAR(25),
    PRIMARY KEY (id)
);