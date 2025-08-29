#### **`api` 모듈의 역할: "구현 (Implementation)"**

`api` 모듈은 `comm`에서 정의된 인터페이스를 **"구현"** 하고, 실제 실행에 필요한 모든 런타임 기술을 조합.

* `@RestController` 구현체
* Spring Boot Starter 의존성을 통한 자동 설정 활성화 (Web, Actuator, Redis, MyBatis 등)
* 데이터베이스 드라이버
* API 문서 UI 생성
