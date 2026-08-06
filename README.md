# ClearTalk

조음장애 사용자의 발음 연습과 교정을 지원하는 Android 학습 애플리케이션입니다.

- 진행 기간: 2024년 2학기
- 수업: 설계 및 프로젝트 기본 2
- 형태: 5인 팀 프로젝트
- 담당 역할: QA
- 개발 방식: Waterfall

## 주요 기능

- 기준 단어 발음 재생
- Android SpeechRecognizer를 이용한 사용자 음성 인식
- 편집 거리 기반 발음 일치도 계산
- 학습 단어와 즐겨찾기 관리
- 학습 정확도 및 성취도 확인

## 사용 기술

- Android Studio
- Java
- Firebase Authentication
- Firebase Firestore
- Android SpeechRecognizer / TextToSpeech
- MPAndroidChart

## 담당 업무

QA 담당으로 요구사항 명세서, 위험관리 계획서, 품질관리 계획서를 작성했습니다.
단위시험과 통합시험의 계획 및 결과도 정리했습니다.

## 실행 전 준비

1. Firebase 콘솔에서 Android 앱을 등록합니다.
2. Authentication에서 이메일/비밀번호 로그인 방식을 활성화합니다.
3. 발급받은 `google-services.json`을 `app/google-services.json` 위치에 추가합니다.
4. `firestore.rules`를 Firebase 프로젝트에 배포합니다.

실제 Firebase 설정 파일은 Git에 포함하지 않습니다. 학습 기록과 즐겨찾기는 로그인한 사용자의
UID 아래에 저장되며, 다른 사용자의 데이터에는 접근하지 않도록 Firestore 규칙을 구성했습니다.

## 공개 저장소 정리 내용

기존 시연용 고정 로그인과 모든 사용자가 공유하던 고정 데이터 경로를 제거했습니다.
회원가입과 로그인은 Firebase Authentication을 사용하고, 즐겨찾기와 학습 기록은 사용자별로
분리했습니다. 원본 프로젝트에 있던 사용하지 않는 Compose 템플릿과 중복 Activity도 제외했습니다.

## 문서 자료

공개 가능한 화면 이미지는 `docs/images`에 추가할 예정입니다. 원본 발표 자료와 디버그 APK는 저장소에 포함하지 않습니다.

## 자동 빌드

`main` 브랜치에 변경 사항이 올라오면 GitHub Actions에서 Android 디버그 빌드를 실행합니다.
저장소의 `GOOGLE_SERVICES_JSON` Secret에 Firebase 설정 JSON을 등록해야 합니다.
