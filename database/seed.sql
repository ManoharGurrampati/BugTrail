-- BugTrail dev seed data: one user per role.
-- Run AFTER schema.sql. Safe to run more than once (existing rows are skipped).
-- FOR LOCAL DEVELOPMENT ONLY. Never load into a real deployment.
-- All four accounts share one dev password (see README). The value below is a
-- BCrypt hash, so the real login (PasswordUtil.verifyPassword) accepts it.
-- These users are permanent: do not delete them. Test projects reference them.
--
-- NOTE: column names below are assumed. Check them against schema.sql first.

INSERT IGNORE INTO users (username, full_name, mail_id, password, role) VALUES
('devAdmin',  'Dev Admin',   'admin@bugtrail.dev',      '$2a$10$lvzZman1CAMaKtnvvCQz..VmWFiA3yIIpYMLmnXf1FulNm9i77nay', 'ADMIN'),
('devManager','Dev Manager',     'manager@bugtrail.dev',     '$2a$10$lvzZman1CAMaKtnvvCQz..VmWFiA3yIIpYMLmnXf1FulNm9i77nay', 'MANAGER'),
('devDev',    'Dev Developer',   'developer@bugtrail.dev',   '$2a$10$lvzZman1CAMaKtnvvCQz..VmWFiA3yIIpYMLmnXf1FulNm9i77nay', 'DEVELOPER'),
('devTester', 'Dev Tester',      'tester@bugtrail.dev',      '$2a$10$lvzZman1CAMaKtnvvCQz..VmWFiA3yIIpYMLmnXf1FulNm9i77nay', 'TESTER');
