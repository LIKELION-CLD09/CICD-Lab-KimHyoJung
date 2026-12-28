## 1. API 목록 (임시)

| Method | URL | 설명 | 권한 | 요구사항 ID |
| --- | --- | --- | --- | --- |
| POST | /api/auth/signup | 회원가입 | 없음 | FR-AUTH-[01~03] |
| POST | /api/auth/login | 로그인 | 없음 | FR-AUTH-04 |
| GET | /resources | 자원 목록 조회 | USER | FR-SR-05, 07 |
| GET | /resources/{resourceId} | 자원 상세 조회 | USER | FR-SR-04, 06 |
| GET | /resources/{resourceId}/reservations | 자원 예약 목록 조회 | USER | FR-RSV-08, 12, 13 |
| POST | /admin/resources | 자원 등록 | ADMIN | FR-SR-01 |
| PATCH | /admin/resources/{resourceId} | 자원 수정 | ADMIN | FR-SR-02 |
| DELETE | /admin/resources/{resourceId} | 자원 비활성화 | ADMIN | FR-SR-03 |
| POST | /reservations | 예약 신청 | USER | FR-RSV-[01~06], 11 |
| GET | /reservations/{reservationId} | 예약 상세 조회 | USER | FR-RSV-07, 09 |
| PATHCH | /reservations/{reservationId}/cancle | 예약 취소 | USER | FR-RSV-07, 10 |
| GET | /admin/reservations | 전체 예약 목록 조회 | ADMIN | FR-ADMIN-5 |
| PATCH | /admin/reservations/{reservationId}/approve | 예약 승인 | ADMIN | FR-ADMIN-01 |
| PATCH | /admin/reservations/{reservationId}/reject | 예약 반려 | ADMIN | FR-ADMIN-02 |
| PATCH | /admin/reservations/{reservationId}/complete | 반납 확인 | ADMIN | FR-ADMIN-03 |
| PATCH | /admin/reservations/{reservationId}/noShow | 예약 노쇼 처리 | ADMIN | FR-ADMIN-04 |

---

#### 2. 에러 응답

**2.1 에러 응답 형식**

```json
{
	"status": 404,
	"code": "NOT_FOUND",
	"message": "해당 리소스를 찾을 수 없습니다."
}
```

**2.2 에러 코드 정의**

| HTTP (status) | 에러 코드 (code) | 상황 (message) |
| --- | --- | --- |
| 400  | INVALID_INPUT | 입력값 검증 |
| 401 | UNAUTHORIZED | 비 로그인 접속 |