
### 테이블 정의

#### users

| 속성 | 타입 | 제약 조건 | 설명 |
| --- | --- | --- | --- |
| id | BIGINT | PK | AUTO_INCREMENT |
| email | VARCHAR(100) | NOT NULL, UNIQUE | 아이디 |
| password | VARCHAR(255) | NOT NULL | 비밀번호, BCrypt 해시 |
| name | VARCHAR(50) | NOT NULL | 사용자 이름 |
| role | ENUM (`USER`, `ADMIN`) | NOT NULL | 역할 |
| created_at | DATETIME | NOT NULL | 생성 시간 |
| updated_at | DATETIME | NOT NULL | 수정 시간 (최초 생성 시 생성 시간) |

#### resources

| 속성 | 타입 | 제약 조건 | 설명 |
| --- | --- | --- | --- |
| id | BIGINT | PK | AUTO_INCREMENT |
| name | VARCHAR(50) | NOT NULL | 자원 이름 |
| type | ENUM(`ROOM`, `EQUIPMENT`) | NOT NULL | 자원 종류 |
| description | VARCHAR(255) |  | 자원 설명 |
| location | VARCHAR(100) | NOT NULL | 자원 위치 |
| status | ENUM(`AVAILABLE`, `MAINTENANCE` , `UNAVAILABLE` , `DELETED` ) | NOT NULL | 상태 |
| capacity | BIGINT |  | 회의실 수용 인원 |
| supplies | VARCHAR(255) |  | 회의실 구비 비품 정보 |
| model_name | VARCHAR(100) |  | 장비 모델명 |
| serial_number | VARCHAR(30) | UNIQUE | 장비 관리 번호 |
| created_at | DATETIME | NOT NULL | 생성 시간 |
| updated_at | DATETIME | NOT NULL | 수정 시간 |

#### reservations

| 속성 | 타입 | 제약 조건 | 설명 |
| --- | --- | --- | --- |
| id | BIGINT | PK | AUTO_INCREMENT |
| user_id | BIGINT | FK → users.id, NOT NULL | 사용자 ID |
| resource_id | BIGINT | FK → resources.id, NOT NULL | 자원 ID |
| start_at | DATETIME | NOT NULL | 사용 시작 일시 |
| end_at | DATETIME | NOT NULL | 사용 종료 일시 |
| purpose | VARCHAR(255) | NOT NULL | 사용 목적 |
| status | ENUM (`PENDING`, `CONFIRMED`, `REJECTED`, `CANCELED`, `COMPLETED`, `NO_SHOW`) | NOT NULL | 예약 상태 |
| reject_reason | VARCHAR(255) |  | 반려 사유 |
| created_at | DATETIME | NOT NULL | 생성 시간 |
| updated_at | DATETIME | NOT NULL | 수정 시간 |