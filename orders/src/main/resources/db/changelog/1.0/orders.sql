--liquibase formatted sql
--changeset Andr33w:itk-kafka-orders-003
--logicalFilePath:1.0/orders.sql

CREATE TABLE IF NOT EXISTS orders (
    id                  UUID            PRIMARY KEY DEFAULT uuid_generate_v4(),
    customer_id         UUID            NOT NULL,
    order_date          TIMESTAMPTZ     NOT NULL DEFAULT CURRENT_TIMESTAMP,
    shipping_address    TEXT            NOT NULL,
    total_price         DECIMAL(10,2)   NOT NULL,
    order_status        TEXT            NOT NULL DEFAULT 'CREATED'
);

--rollback drop table orders;