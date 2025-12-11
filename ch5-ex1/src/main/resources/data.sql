-- Insert test users with plain text passwords (using NoOpPasswordEncoder)
INSERT INTO users (id, username, password, role, created_at) VALUES (RANDOM_UUID(), 'admin', 'admin123', 'ROLE_ADMIN', CURRENT_TIMESTAMP);
INSERT INTO users (id, username, password, role, created_at) VALUES (RANDOM_UUID(), 'user', 'password', 'ROLE_USER', CURRENT_TIMESTAMP);
INSERT INTO users (id, username, password, role, created_at) VALUES (RANDOM_UUID(), 'john', 'john123', 'ROLE_USER', CURRENT_TIMESTAMP);

