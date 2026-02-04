--liquibase formatted sql
--changeset Andr33w:itk.kafka.notifications-002
--logicalFilePath:1.0/processed-events.sql

CREATE TABLE IF NOT EXISTS processed_events (
    order_id            UUID            PRIMARY KEY,
    customer_id         UUID            NOT NULL,
    shipped_date        TIMESTAMPTZ,
    order_status        TEXT,
    shipment_id         UUID            NOT NULL,
    shipping_address    TEXT,
    processed_at        TIMESTAMPTZ     DEFAULT now()
);

--rollback DROP TABLE processed_events;