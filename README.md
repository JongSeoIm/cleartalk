# ClearTalk

> 기준 단어 듣기, 음성 인식과 반복 학습을 연결한 Android 발음 연습 애플리케이션

<p align="center">
  <img src="https://img.shields.io/badge/Android-3DDC84?style=flat-square&logo=android&logoColor=white" alt="Android">
  <img src="https://img.shields.io/badge/Java_11-007396?style=flat-square&logo=openjdk&logoColor=white" alt="Java 11">
  <img src="https://img.shields.io/badge/Firebase_Authentication-DD2C00?style=flat-square&logo=firebase&logoColor=white" alt="Firebase Authentication">
  <img src="https://img.shields.io/badge/Cloud_Firestore-FFCA28?style=flat-square&logo=firebase&logoColor=111" alt="Cloud Firestore">
  <img src="https://img.shields.io/badge/SpeechRecognizer-4285F4?style=flat-square" alt="Android SpeechRecognizer">
  <img src="https://img.shields.io/badge/TextToSpeech-5C6BC0?style=flat-square" alt="Android TextToSpeech">
</p>

> 이 저장소는 5인 팀 설계 프로젝트를 공개 포트폴리오 형태로 정리한 버전입니다.
> 발음 연습을 돕는 학습용 프로토타입이며, 언어·음성 장애의 진단이나 치료 효과 판정을 목적으로 하지 않습니다.

| 진행 기간 | 수업 | 참여 인원 | 개발 방식 | 담당 역할 |
| --- | --- | ---: | --- | --- |
| 2024년 2학기 | 설계 및 프로젝트 기본 2 | 5명 | Waterfall | QA |

| PM | QA | CM | ENG1 | ENG2 |
| --- | --- | --- | --- | --- |
| 이서경 | 임종서 | 송성헌 | 금진호 | 조은채 |

## 문제와 목적

발음 연습은 기준 발음을 듣고 직접 말한 결과를 반복해서 비교할 수 있어야 합니다. ClearTalk는 Android 기기에서 다음 학습 흐름을 제공하는 것을 목표로 했습니다.

1. 이메일과 비밀번호로 개인 학습 계정에 로그인합니다.
2. 주제별 단어를 선택하고 TextToSpeech로 기준 단어를 듣습니다.
3. SpeechRecognizer로 한국어 음성을 문자열로 변환합니다.
4. 기준 단어와 인식 문자열의 편집 거리를 이용해 일치율을 계산합니다.
5. 즐겨찾기와 학습 기록을 사용자별로 저장해 반복 학습에 활용합니다.

계산되는 값은 두 문자열의 유사도이며 실제 발음의 음향학적 정확도나 임상 상태를 평가하지 않습니다.

## 시스템 구조

Android Activity가 학습 화면과 사용자 입력을 처리하고, Android 음성 API가 기준 단어 재생과 음성 인식을 담당합니다. Firebase Authentication으로 사용자를 식별한 뒤 Firestore의 사용자 UID 경로에 즐겨찾기와 학습 기록을 분리해 저장합니다.

| 구성 요소 | 실제 역할 | 코드 근거 |
| --- | --- | --- |
| 로그인·회원가입 | 이메일/비밀번호 기반 계정 생성과 로그인 | [`LoginActivity.java`](app/src/main/java/com/example/ct_001/LoginActivity.java), [`SignupActivity.java`](app/src/main/java/com/example/ct_001/SignupActivity.java) |
| 단어 선택·듣기 | 주제와 단어 선택, Firestore 단어 조회, TextToSpeech 재생 | [`MainActivity.java`](app/src/main/java/com/example/ct_001/MainActivity.java), [`LearningActivity_1.java`](app/src/main/java/com/example/ct_001/LearningActivity_1.java) |
| 말하기·비교 | 한국어 음성 인식, 편집 거리 기반 문자열 일치율 계산 | [`LearningActivity_2.java`](app/src/main/java/com/example/ct_001/LearningActivity_2.java) |
| 복습 | 사용자 즐겨찾기 조회와 무작위 복습 단어 선택 | [`ReviewActivity.java`](app/src/main/java/com/example/ct_001/ReviewActivity.java) |
| 사용자별 저장 | UID 아래 즐겨찾기와 학습 기록 저장, 다른 사용자 경로 접근 제한 | [`firestore.rules`](firestore.rules) |

## 핵심 기능과 확인 가능한 결과

### 기준 단어 학습과 음성 비교

- Firestore의 `Keywords` 컬렉션에서 단어와 발음 선택지를 조회합니다.
- Android TextToSpeech를 한국어로 설정해 선택한 단어를 재생합니다.
- 마이크 권한을 확인한 뒤 SpeechRecognizer를 `ko-KR`로 실행합니다.
- 기준 단어와 첫 번째 음성 인식 결과의 Levenshtein 편집 거리를 백분율로 환산해 화면에 표시합니다.

### 개인별 학습 데이터

- Firebase Authentication으로 이메일/비밀번호 회원가입과 로그인을 처리합니다.
- 즐겨찾기는 `users/{uid}/favorites`에, 계산한 일치율과 시각은 `users/{uid}/learning_data`에 저장합니다.
- Firestore 규칙은 로그인 사용자에게 공용 단어 읽기만 허용하고, 사용자 데이터는 본인의 UID 경로에서만 읽고 쓸 수 있게 제한합니다.

### 공개 저장소 검증 범위

- Gradle 설정은 Android API 35 컴파일, 최소 API 24와 Java 11 소스 호환성을 지정합니다.
- GitHub Actions는 `main` 브랜치에서 JDK 17과 저장소 Secret의 Firebase 설정을 사용해 디버그 APK 빌드를 실행하도록 구성되어 있습니다.
- 이 저장소에는 발음 일치율의 품질이나 학습 효과를 평가한 데이터셋, 실험 지표 또는 임상 검증 결과가 포함되어 있지 않습니다.

## 내가 담당한 역할

### 임종서 · QA

기말 발표의 완료 산출물 목록과 제공된 최종 QA 산출물 파일을 기준으로 품질 문서와 시험 활동을 담당 범위로 정리했습니다.

- 요구사항 분석서와 요구사항 심사서 작성
- 위험관리 계획서와 품질관리 계획서 작성
- 단위시험과 통합시험 계획 수립 및 결과 정리

애플리케이션 구현과 프로젝트 산출물은 5인 팀의 공동 결과입니다. 위 목록은 팀 전체 기능을 개인 성과로 간주하지 않고 QA 담당 범위만 구분한 것입니다. 원본 품질 문서와 발표 자료는 현재 공개 저장소에 포함되어 있지 않습니다.

## 실행·재현 방법

### 준비 사항

- Android Studio와 Android SDK 35
- JDK 17: Gradle 실행용. 앱 소스 호환성은 Java 11로 설정되어 있습니다.
- 이메일/비밀번호 로그인을 활성화한 Firebase 프로젝트
- 앱 패키지 `com.example.ct_001`로 발급한 `google-services.json`

### Firebase 설정

1. Firebase 콘솔에서 Android 앱을 등록합니다.
2. Authentication에서 이메일/비밀번호 로그인 방식을 활성화합니다.
3. 발급받은 `google-services.json`을 `app/google-services.json`에 둡니다.
4. 저장소의 [`firestore.rules`](firestore.rules)를 Firebase 프로젝트에 배포합니다.
5. `Keywords` 컬렉션에 앱이 참조하는 `finance`, `lifestyle`, `food`, `work` 문서와 `subcategories` 데이터를 준비합니다.

실제 Firebase 설정 파일과 학습 데이터는 Git에 포함하지 않습니다.

### 빌드와 실행

Windows에서는 다음 명령으로 디버그 APK를 빌드할 수 있습니다.

```powershell
.\gradlew.bat assembleDebug
```

macOS 또는 Linux에서는 다음 명령을 사용합니다.

```bash
./gradlew assembleDebug
```

빌드 후 Android Studio에서 API 24 이상의 에뮬레이터나 기기를 선택해 실행합니다. 음성 인식에는 마이크 권한과 네트워크 연결이 필요할 수 있습니다.

## 제한 사항과 출처

### 제한 사항

- 일치율은 SpeechRecognizer가 반환한 문자열과 기준 문자열의 편집 거리로 계산하므로 발음의 음소, 억양, 유창성 또는 음질을 직접 측정하지 않습니다.
- `ProgressActivity`와 차트 레이아웃은 존재하지만, 저장된 학습 기록을 조회해 차트를 구성하는 코드는 현재 연결되어 있지 않습니다.
- Firestore의 단어 데이터와 실제 `google-services.json`은 공개 저장소에 없으므로 별도 Firebase 구성이 필요합니다.
- 공개 저장소에는 자동화된 단위·통합 테스트와 실기기 검증 결과가 포함되어 있지 않습니다.
- 화면 이미지는 개인정보와 계정 정보를 포함하지 않는 테스트 데이터로 검증된 뒤에만 추가할 수 있습니다.

### 출처와 라이선스 확인 범위

- 음성 입력과 재생은 Android SDK의 [`SpeechRecognizer`](https://developer.android.com/reference/android/speech/SpeechRecognizer)와 [`TextToSpeech`](https://developer.android.com/reference/android/speech/tts/TextToSpeech)를 사용합니다.
- 인증과 데이터 저장은 [Firebase Authentication](https://firebase.google.com/docs/auth/android/password-auth)과 [Cloud Firestore](https://firebase.google.com/docs/firestore)를 사용합니다.
- 앱에서 사용하는 학습 단어 데이터의 별도 출처와 라이선스 정보는 현재 공개 저장소에서 확인되지 않습니다. 재배포 전 원본 자료의 권리를 확인해야 합니다.
