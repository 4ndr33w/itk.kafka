--liquibase formatted sql
--changeset Andr33w:itk-kafka-orders-005
--logicalFilePath:1.0/outbox.sql

CREATE TABLE IF NOT EXISTS outbox (
    id              UUID                        PRIMARY KEY DEFAULT uuid_generate_v4(),
    aggregate_id    UUID                        NOT NULL,
    status          TEXT                        NOT NULL,
    payload         JSONB,
    created_at      TIMESTAMP WITH TIME ZONE    DEFAULT CURRENT_TIMESTAMP,
    sent_at         TIMESTAMP WITH TIME ZONE,
    retry_count     INTEGER                     DEFAULT 0
);

--rollback DROP TABLE outbox;