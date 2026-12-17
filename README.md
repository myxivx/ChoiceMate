# ChoiceMate

**일상 속 선택을 더 빠르고 똑똑하게**

선택에 드는 시간과 고민을 줄이기 위해 음식, 장소, 코디 추천과 랜덤 룰렛을 하나의 웹 서비스로 구성한 졸업작품입니다.

## 프로젝트 개요

사용자가 자신의 상황과 선호를 입력하면 추천 결과를 카드 형태로 확인할 수 있습니다. 직접 입력한 선택지 중 하나를 무작위로 결정하는 룰렛 기능도 제공합니다.

## 주요 기능

| 기능 | 구현 내용 |
| --- | --- |
| 음식 추천 | 기분·상황, 음식 종류, 제외 메뉴, 인원 입력 및 키워드·조건 기반 메뉴 추천 |
| 장소 추천 | 방문 목적과 지역을 반영한 유형별 예시 추천 카드 |
| 코디 추천 | 기본 날씨값을 사용한 코디 예시 및 날씨 요약 |
| 랜덤 룰렛 | 2~8개 선택지 입력, 회전 애니메이션 및 무작위 선택 결과 표시 |

## 기술 스택

| 구분 | 기술 |
| --- | --- |
| Frontend | HTML5, CSS3, JavaScript (ES Modules, Fetch API) |
| Backend | Java 11, Java Servlet 4.0 |
| Build & Server | Maven, Servlet 4.0 호환 Tomcat 9 |
| JSON & HTTP | Gson, OkHttp |
| External API | OpenAI API 클라이언트, OpenWeather API 호출 모듈 |

## 시스템 구조

```mermaid
flowchart LR
    A["사용자"] --> B["HTML / CSS / JavaScript"]
    B -->|"HTTP · JSON"| C["Java Servlet"]
    C --> D["추천 서비스 로직"]
    D -->|"추천 결과"| C
    C -->|"JSON 응답"| B
    B --> E["추천 카드 화면"]
    B --> F["랜덤 룰렛"]
```

### API 구성

| Method | Endpoint | 설명 |
| --- | --- | --- |
| POST | /api/food/recommend | 음식 추천 |
| POST | /api/place/recommend | 장소 추천 |
| POST | /api/outfit/recommend | 코디 추천 |
| GET | /api/weather | 외부 날씨 API 조회용 엔드포인트 |
| GET | /api/health | 서버 상태 확인 |

## 프로젝트 구조

```text
ChoiceMate/
├── pom.xml
├── .gitignore
├── .env.example
└── src/main/
    ├── java/com/choicemate/
    │   ├── ai/          # AI 연동용 클라이언트, 프롬프트, 파싱 모듈
    │   ├── config/      # 설정 및 필터
    │   ├── external/    # 외부 날씨 API 클라이언트
    │   ├── model/       # 요청·응답 모델
    │   ├── service/     # 추천 및 날씨 처리 로직
    │   ├── servlet/     # HTTP 요청 처리
    │   └── util/        # 환경설정, JSON, 입력값 검증
    └── webapp/
        ├── index.html
        ├── pages/
        ├── css/
        ├── js/
        └── WEB-INF/
```

## 실행 방법

1. JDK 11 이상, Maven, Tomcat 9를 준비합니다.
2. 프로젝트 루트에서 `mvn clean package`를 실행합니다.
3. 생성된 `target/choicemate.war`를 Tomcat에 배포하고 서버를 실행합니다.
4. 브라우저에서 `http://localhost:8080/choicemate/`에 접속합니다.

외부 API를 별도로 테스트할 경우 `.env.example`을 복사해 `src/main/resources/.env` 파일을 만들고 필요한 키를 로컬에서 설정합니다. 실제 API 키를 저장소에 커밋하지 않습니다.

## 구현 현황 및 개선 방향

- 음식 추천은 키워드 매핑과 선호·제외 조건을 활용합니다.
- 장소와 코디 추천은 예시 데이터를 활용하며, 코디는 기본 날씨값을 사용합니다.
- OpenAI 호출용 클라이언트와 날씨 조회용 모듈은 준비되어 있으나, 추천 화면은 현재 규칙·예시 데이터 기반입니다.
- 향후 AI 응답을 추천 로직에 통합하고 실제 장소 검색 및 날씨 정보 연동을 고도화할 수 있습니다.

## 개발 경험과 직무 연계

웹 프론트엔드와 Java Servlet 백엔드 간의 HTTP 요청 및 JSON 응답 구조, 기능별 서비스 분리, 요청 데이터 검증, 화면 렌더링을 다룬 프로젝트로 웹 서비스 개발 직무에 활용할 수 있는 개발 경험을 보여줍니다.


## 👩‍💻 담당 역할 및 기여도

- 프로젝트 형태: 개인 졸업작품
- 개발 인원: 1명 (금민지)

### 주요 수행 내용

- 서비스 주제 선정 및 사용자 요구사항 정의
- 전체 서비스 기능 및 사용자 인터페이스 기획
- 음식·장소·코디 추천 및 랜덤 룰렛 기능 구성
- Java Servlet 기반 백엔드와 프론트엔드 연동
- AI 개발 도구를 활용한 코드 구현 및 개선
- 기능별 동작 테스트 및 오류 수정
- 프로젝트 결과물 정리 및 문서화

### 프로젝트를 통해 습득한 역량

- 웹 애플리케이션의 전체 개발 과정에 대한 이해
- 프론트엔드와 백엔드 간 데이터 처리 구조 이해
- 외부 API 연동 구조 설계 경험
- 기능 구현 과정에서의 문제 해결 및 디버깅 경험

