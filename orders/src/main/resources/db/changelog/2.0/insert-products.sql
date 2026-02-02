--liquibase formatted sql
--changeset Andr33w:itk-kafka-orders-021
--logicalFilePath:2.0/insert-products.sql

INSERT INTO products (id, name, description, price, quantity_in_stock) VALUES
('20c448e9-0da1-47c3-9aa2-33eb4b671b84', 'картофель', 'картофель', 100, '1000'),
('20c448e9-0da1-47c3-9aa2-33eb4b671b85', 'морковь', 'морковь', 80, '1005'),
('20c448e9-0da1-47c3-9aa2-33eb4b671b86', 'огурцы', 'огурцы', 101, '90');