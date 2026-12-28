-- 관리자 / 일반 직원 (비밀번호: password)
INSERT INTO users (email, name, password, role, created_at, updated_at)
SELECT 'admin@liontech.com', '관리자', '$2a$10$dXJ3SW6G7P50lGmMkkmwe.20cQQubK3.HZWzG3YB1tlRy.fqvM/BG', 'ADMIN', NOW(), NOW()
FROM DUAL WHERE NOT EXISTS (SELECT 1 FROM users WHERE email = 'admin@liontech.com');

INSERT INTO users (email, name, password, role, created_at, updated_at)
SELECT 'user@liontech.com', '김직원', '$2a$10$dXJ3SW6G7P50lGmMkkmwe.20cQQubK3.HZWzG3YB1tlRy.fqvM/BG', 'USER', NOW(), NOW()
FROM DUAL WHERE NOT EXISTS (SELECT 1 FROM users WHERE email = 'user@liontech.com');

-- 회의실
INSERT INTO resources (name, type, status, location, description, capacity, supplies, created_at, updated_at)
SELECT '대회의실 A', 'ROOM', 'AVAILABLE', '본관 3층', '전사 회의용 대회의실', 20, '빔프로젝터, 화이트보드', NOW(), NOW()
FROM DUAL WHERE NOT EXISTS (SELECT 1 FROM resources WHERE name = '대회의실 A');

INSERT INTO resources (name, type, status, location, description, capacity, supplies, created_at, updated_at)
SELECT '소회의실 B', 'ROOM', 'AVAILABLE', '본관 2층', '팀 미팅용 소회의실', 6, 'TV 모니터', NOW(), NOW()
FROM DUAL WHERE NOT EXISTS (SELECT 1 FROM resources WHERE name = '소회의실 B');

-- 장비
INSERT INTO resources (name, type, status, location, description, model_name, serial_number, created_at, updated_at)
SELECT '노트북 1', 'EQUIPMENT', 'AVAILABLE', '총무팀', '대여용 노트북', 'MacBook Pro 14', 'NB-0001', NOW(), NOW()
FROM DUAL WHERE NOT EXISTS (SELECT 1 FROM resources WHERE serial_number = 'NB-0001');

INSERT INTO resources (name, type, status, location, description, model_name, serial_number, created_at, updated_at)
SELECT '빔프로젝터 1', 'EQUIPMENT', 'AVAILABLE', '총무팀', '이동식 빔프로젝터', 'EPSON EB-X51', 'PJ-0001', NOW(), NOW()
FROM DUAL WHERE NOT EXISTS (SELECT 1 FROM resources WHERE serial_number = 'PJ-0001');