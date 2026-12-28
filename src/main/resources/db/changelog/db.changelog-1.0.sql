--liquibase formatted sql

--changeset bogdan:1
CREATE TABLE IF NOT EXISTS urls
(
    url_id     BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    url_long   TEXT NOT NULL,
    url_code   VARCHAR(255),
    created_at TIMESTAMP(6),
    updated_at TIMESTAMP(6)
)