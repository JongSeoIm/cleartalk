# ClearTalk

> 기준 단어 듣기와 음성 인식을 연결해 문자열 일치율을 확인하는 Android 발음 연습 앱

<p align="center">
  <img src="https://img.shields.io/badge/Android-3DDC84?style=flat-square&logo=android&logoColor=white" alt="Android">
  <img src="https://img.shields.io/badge/Java_11-007396?style=flat-square&logo=openjdk&logoColor=white" alt="Java 11">
  <img src="https://img.shields.io/badge/Firebase_Authentication-DD2C00?style=flat-square&logo=firebase&logoColor=white" alt="Firebase Authentication">
  <img src="https://img.shields.io/badge/Cloud_Firestore-FFCA28?style=flat-square&logo=firebase&logoColor=111" alt="Cloud Firestore">
  <img src="https://img.shields.io/badge/SpeechRecognizer-4285F4?style=flat-square" alt="Android SpeechRecognizer">
  <img src="https://img.shields.io/badge/TextToSpeech-5C6BC0?style=flat-square" alt="Android TextToSpeech">
</p>

- 진행 기간: 2024.08–2024.11
- 참여 인원: 5명

## 문제와 목적

기준 단어를 듣고 직접 발음한 결과를 비교하며 반복 학습할 수 있도록 구성했습니다.

### 문제

- 명확한 의사 전달이 어려울 경우 일상 대화에서 오해가 생기고 자신감 저하로 이어질 수 있습니다.
- 의사소통의 어려움은 학업, 사회적 관계, 일상 적응에 영향을 줄 수 있습니다.

## 핵심 기능

- **기준 단어 학습**: 주제별 단어를 선택하고 TextToSpeech로 기준 발음을 재생합니다.
- **음성 일치도 확인**: 한국어 음성 인식 결과와 기준 단어의 문자열 일치율을 표시합니다.
- **개인 학습 기록**: 로그인 사용자별로 즐겨찾기와 학습 기록을 저장합니다.

## 앱 화면

<table align="center">
  <thead>
    <tr>
      <th>표준 발음 선택</th>
      <th>음성 일치도 확인</th>
      <th>학습 성취도 확인</th>
    </tr>
  </thead>
  <tbody>
    <tr>
      <td align="center"><img src="docs/images/pronunciation-selection.png" height="360" alt="표준 발음 선택 화면"></td>
      <td align="center"><img src="docs/images/speech-match.png" height="360" alt="음성 일치도 확인 화면"></td>
      <td align="center"><img src="docs/images/learning-progress.png" height="360" alt="학습 성취도 확인 화면"></td>
    </tr>
  </tbody>
</table>

<p align="center">
  표준 발음을 선택하고 음성 일치도를 확인한 뒤 학습 성취도 화면으로 결과를 살펴볼 수 있습니다.
</p>

## 내가 담당한 역할

### 임종서 · QA

- 요구사항 분석서와 요구사항 심사서 작성
- 위험관리 계획서와 품질관리 계획서 작성
- 단위시험과 통합시험 계획 수립 및 결과 정리
- 학습→저장→성취도 조회 흐름과 녹음 권한·음성 인식을 시험 기준에 포함하고, 성취도 미표시 원인(화면별 저장 위치 분리)을 찾아 통일안 제시

애플리케이션 구현과 프로젝트 산출물은 5인 팀의 공동 결과입니다.

## 제한 사항 및 출처

- 일치율은 음성 인식 문자열과 기준 단어의 유사도를 계산한 값입니다.
- Firebase 설정 파일과 학습 단어 데이터는 공개 저장소에 포함하지 않았습니다.
- 학습 성취도 화면은 최종 발표 자료에 포함된 화면이며, 현재 공개 코드에서는 저장 기록을 차트로 연결하는 로직을 확인할 수 없습니다.
- 음성 입력과 재생에는 Android [SpeechRecognizer](https://developer.android.com/reference/android/speech/SpeechRecognizer), [TextToSpeech](https://developer.android.com/reference/android/speech/tts/TextToSpeech)를 사용합니다.
- 인증과 데이터 저장에는 [Firebase Authentication](https://firebase.google.com/docs/auth/android/password-auth), [Cloud Firestore](https://firebase.google.com/docs/firestore)를 사용합니다.

---

© 2024 ClearTalk 프로젝트 참여자. All rights reserved. 자세한 내용은 [LICENSE](LICENSE)를 참고하세요.
