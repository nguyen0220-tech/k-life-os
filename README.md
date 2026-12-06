# 🇰🇷 k-life-os (Korea Life Operating System)

재한 유학생이나 외국인의 비자 규정 준수, 알바 급여 자동 계산 및 시간 관리를 위한 All-in-One 라이프 오퍼레이팅 시스템(Life OS) 백엔드 API입니다.

🌐 Live Demo (서비스 체험)

Try k-life-os: https://k-life-os-fe.vercel.app/

### 🔑 Demo Account

| 항목       | 계정 정보          |
|----------|----------------|
| Username | `userdemo`     |
| Password | `userdemo123@` |

본 프로젝트는 다음과 같은 일반적인 백엔드 과제들을 해결하는 데 중점을 둡니다:

* **복잡한 도메인 로직 및 룰 엔진 (Rule Engine):** 학점(GPA) 및 TOPIK 등급에 따른 비자 제한 근로 시간을 교차 검증합니다.
* **GraphQL 데이터 페칭 시 N+1 쿼리 문제 해결**
* **보안 및 무상태(Stateless) 데이터 처리:** 민감한 금융 및 법적 기록을 안전하게 관리합니다.

---

## 🛠 기술 스택 (Tech Stack)

* **백엔드:** Java 21, Spring Boot 4.1.3
* **API 아키텍처:** 하이브리드 API -> REST (인증, 파일 업로드) + GraphQL (알바, 비자, 일정 조회)
* **보안:** Spring Security (JWT)
* **데이터베이스:** PostgreSQL

---

## 🚀 주요 기능 (Main Features)

* **비자 규정 준수 엔진 (Visa Compliance Engine):** 사용자의 현재 학점(GPA) 및 TOPIK 등급을 기반으로 법적 허용 근로 시간 제한(예: 주 10시간 vs 25시간)을 자동으로
  계산합니다.
* **알바 시간 추적 (Alba Time Tracking):** 대학교 수업 시간표와의 중복 여부를 자동으로 감지하며 알바 근무 일정을 기록합니다.
* **스마트 급여 계산기 (Smart Salary Calculator):** 기본급, 연장 근로 수당, 그리고 의무 사항인 **주휴수당**을 정확하게 계산합니다.
* **활동 및 알림 피드 (Activity & Alert Feed):** 법적 허용 근로 시간 제한에 가까워지면 실시간 경고를 제공합니다.
* **무상태 인증 (Stateless Authentication):** JWT를 활용하여 사용자 세션을 안전하게 보호하고 역할 기반 접근 제어(RBAC)를 수행합니다.

---

## ⚡ 성능 최적화 (N+1 문제 해결)

* **문제 (Challenge):** 표준 GraphQL 필드 리졸버(Field Resolver)를 사용할 경우, 깊게 중첩된 연관 데이터(예: 여러 명의 사용자 목록 조회 시 각각의 월별 *알바 일정* 및 *급여
  기록*을 함께 조회)를 페칭할 때 N+1 쿼리 문제가 발생합니다.
* **해결책 (Solution):** Spring GraphQL의 `@BatchMapping`을 적용하여 하위 쿼리를 가로채고 이를 단일 배치(Batch) 요청으로 병합했습니다.
* **결과 (Result):** 데이터베이스 조회 횟수를 N+1회에서 단 **2회**로 줄여, API 응답 속도를 크게 개선하고 데이터베이스 부하를 최소화했습니다.

---

## 🛡️ 인증/인가 흐름 (Security Flow - JWT)

유학생들이 본인의 일정과 금융 데이터에만 안전하게 접근할 수 있도록, 본 애플리케이션은 엄격한 무상태(Stateless) 인증 메커니즘을 사용합니다.

* **흐름 (Flow):** `로그인` → `자격 증명 검증` → `JWT 발급 (Access + Refresh)` → `Authorization 헤더에 첨부 (Bearer)` →
  `Spring Security Filter Chain 인증 처리`
* **데이터 격리 (Data Isolation):** 모든 쿼리(Query)와 뮤테이션(Mutation)은 인증된 사용자의 컨텍스트를 동적으로 확인하여 처리하므로, IDOR(부적절한 사용자 참조) 보안 취약점을
  원천 차단합니다.

---

## 📂 프로젝트 구조 (Project Structure)

본 프로젝트는 프레임워크(Spring Boot, JPA)와 핵심 비즈니스 로직을 분리하는 **글로벌 클린 아키텍처(Clean Architecture)** 구조를 채택하고 있습니다. 모든 도메인(Auth, Visa,
User 등)은 아래의 계층 구조 내부에 알맞게 배치됩니다.

### 🖥️ Backend Structure (Clean Architecture)

```text
backend/
├── core/                          # [내부 레이어] 프레임워크 의존성 제로 (순수 Java 영역)
│   ├── shared/                      # Core 전반에서 사용되는 공통 컴포넌트 및 이벤트
│   ├── domain/                      # 엔티티 계층: 핵심 비즈니스 객체 및 규칙
│   │   └── constant/                # 공통 도메인 상수 및 Enum
│   │
│   ├── exception/                   # # Core 전반에서 사용하는 비즈니스/Application 예외
│   │
│   └── feature/                     # 기능(Feature)
│       └── <feature_name>/          # 기능별 도메인 패키지 (예: auth, profile, usermanager 등)
│           ├── port/                # 해당 Feature 전용 인터페이스 계약 (ISP 원칙 준수)
│           │   ├── in/              # Input Ports: Controller/API에서 호출하는 유스케이스 인터페이스
│           │   │   ├── command/     # Use Case의 입력 파라미터 객체 (Command DTOs)        
│           │   │   ├── result/      # Use Case 실행 결과 응답 객체 (Result DTOs)       
│           │   │   └─── usecase/    # Use Case 인터페이스               
│           │   └── out/             # Output Ports: 유스케이스가 외부(DB, Mail, API)에 요구하는 인터페이스
│           ├── mapper/              # Domain 객체 - DTO/Result 간 변환 매퍼
│           └── service/             # 비즈니스 로직 구현체 (Interactor)
│
├── adapter/                       # [외부 레이어] 외부 세계(Web, DB, 외부 API)와의 상호작용
│   ├── in/                          # 들어오는 요청 처리 (Driving Adapters)
│   │   │── web/                     # 프레젠테이션 레이어 (GraphQL, REST API)
│   │   │    └── <feature_name>
│   │   │        ├── dto/            # 데이터 전송 레이어 (GraphQL Input/Payload, REST Request/Response)
│   │   │        └── mapper/         # Web DTO (요청/응답) <-> Core Command/Result 간 변환 매퍼
│   │   └── shared/                  # 여러 Web Feature에서 공유하는 입력이나 반환/components
│   └── out/                         # 나가는 요청 처리 (Driven Adapters)
│       ├── persistence/             # DB 영속성 처리 (Spring Data JPA)
│       │   └── <feature_name>
│       │       ├── data/            # JPA @Entity 객체 (DB 테이블 매핑), Spring Data JPA Repositories
│       │       └── mapper/          # Domain Entity <-> JPA Entity 변환 매퍼
│       │
│       ├── security/                # 보안 구현체 (JWT 발급/검증, PasswordEncoder 어댑터 등)
│       └── external/                # 외부 서비스 연동 (Email, Push Alert 알림 발송 등)
│
└── infrastructure/                # [인프라 설정] 글로벌 설정 및 의존성 조립
    ├── config/                      # Use Case에 Adapter를 주입하는 설정
    ├── security/                    # Spring Security 글로벌 설정 및 CORS
    └── exception/                   # Global Exception Handler, API 문서화(Swagger) 설정
frontend
 └── graphql         # GraphQL 쿼리(Queries) 및 뮤테이션(Mutations) 스키마 정의 파일