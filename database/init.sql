-- Initialize database with roles

-- Insert default roles
INSERT INTO roles (id, name, description) VALUES
(1, 'ROLE_TAXPAYER', 'Standard taxpayer role'),
(2, 'ROLE_TAX_OFFICER', 'Tax officer role for GRA staff'),
(3, 'ROLE_AUDITOR', 'Auditor role for compliance monitoring'),
(4, 'ROLE_ADMIN', 'System administrator role')
ON CONFLICT (name) DO NOTHING;

-- Reset sequence
SELECT setval('roles_id_seq', (SELECT MAX(id) FROM roles));
