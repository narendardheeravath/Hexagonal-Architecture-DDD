-- Sample seed data loaded on every startup
-- Table name is "users" as defined in @Table(name = "users") in the User entity

INSERT INTO users (user_id, role, name, address) VALUES ('USR-001', 'ADMIN', 'Alice Johnson', '10 Downing St, London, UK');
INSERT INTO users (user_id, role, name, address) VALUES ('USR-002', 'USER', 'Bob Smith', '221B Baker St, London, UK');
INSERT INTO users (user_id, role, name, address) VALUES ('USR-003', 'MANAGER', 'Carol White', '1600 Pennsylvania Ave, Washington, DC');
INSERT INTO users (user_id, role, name, address) VALUES ('USR-004', 'USER', 'David Brown', '42 Wallaby Way, Sydney, Australia');
INSERT INTO users (user_id, role, name, address) VALUES ('USR-005', 'DEVELOPER', 'Eva Martinez', '9 Rue de Rivoli, Paris, France');
