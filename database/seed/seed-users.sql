-- Sample dev user (password: password123) - hash should be generated with BCrypt in backend tooling
-- This is illustrative; for real seeds, generate a BCrypt hash and paste here.

INSERT INTO users (name, email, password_hash, role)
VALUES ('Demo User', 'demo@example.com', '$2a$10$replace_with_real_bcrypt_hash', 'CUSTOMER')
ON CONFLICT (email) DO NOTHING;
