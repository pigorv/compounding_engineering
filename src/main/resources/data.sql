-- Products
INSERT INTO products (name, description, price, category, created_at, updated_at) VALUES
('Mechanical Keyboard', 'Cherry MX Brown switches, hot-swappable', 149.99, 'Electronics', CURRENT_TIMESTAMP, NULL),
('Standing Desk', 'Electric height-adjustable, 60x30 inches', 499.00, 'Furniture', CURRENT_TIMESTAMP, NULL),
('Noise Cancelling Headphones', 'Over-ear, 30hr battery, ANC', 299.95, 'Electronics', CURRENT_TIMESTAMP, NULL),
('Ergonomic Mouse', 'Vertical design, wireless, USB-C charging', 69.99, 'Electronics', CURRENT_TIMESTAMP, NULL),
('Monitor Light Bar', 'LED desk lamp, no screen glare, auto-dimming', 89.00, 'Accessories', CURRENT_TIMESTAMP, NULL);

-- Customers
INSERT INTO customers (first_name, last_name, email, phone, address, active, registered_date) VALUES
('Alice', 'Johnson', 'alice@company.com', '555-0101', '123 Main St, Springfield', true, '2023-01-15'),
('Bob', 'Smith', 'bob.smith@gmail.com', '555-0102', '456 Oak Ave, Portland', true, '2023-03-22'),
('Carol', 'Williams', 'carol@vip.com', '555-0103', '789 Pine Rd, Austin', true, '2023-06-10'),
('Dave', 'Brown', 'dave.brown@yahoo.com', NULL, '321 Elm St, Denver', false, '2022-11-05');

-- Orders (references customer IDs by convention, not FK)
INSERT INTO customer_orders (customer_id, status, total_amount, order_date, notes) VALUES
(1, 'DELIVERED', 649.99, CURRENT_TIMESTAMP, 'Rush delivery requested'),
(1, 'PENDING', 89.00, CURRENT_TIMESTAMP, NULL),
(2, 'CONFIRMED', 299.95, CURRENT_TIMESTAMP, 'Gift wrap please'),
(3, 'SHIPPED', 219.98, CURRENT_TIMESTAMP, NULL),
(4, 'CANCELLED', 499.00, CURRENT_TIMESTAMP, 'Customer changed mind');

-- Order Items (references orders and products)
INSERT INTO order_items (order_id, product_id, quantity, unit_price, discount) VALUES
(1, 1, 1, 149.99, NULL),
(1, 2, 1, 499.00, 0.00),
(2, 5, 1, 89.00, NULL),
(3, 3, 1, 299.95, 10.00),
(4, 4, 2, 69.99, 5.00),
(4, 5, 1, 89.00, NULL);

-- Reviews (references products and customers)
INSERT INTO reviews (product_id, customer_id, rating, title, comment, verified, created_at) VALUES
(1, 1, 5, 'Best keyboard ever', 'The Cherry MX Browns are perfect for coding. Hot-swap is a great bonus.', true, CURRENT_TIMESTAMP),
(1, 2, 4, 'Great but loud', 'Excellent build quality but louder than expected.', true, CURRENT_TIMESTAMP),
(2, 1, 5, 'Life changing', 'My back pain is gone after switching to a standing desk.', true, CURRENT_TIMESTAMP),
(3, 3, 3, 'Decent ANC', 'Noise cancelling is good but not the best at this price.', false, CURRENT_TIMESTAMP),
(4, 2, 4, 'Comfortable mouse', 'Vertical design took getting used to but very comfortable now.', true, CURRENT_TIMESTAMP);
