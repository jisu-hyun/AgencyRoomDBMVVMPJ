# AgencyRoomDBMVVMPJ

Room 기반 CRUD와 MVVM 패턴을 연습한 샘플 앱입니다. (Fragment + ViewModel/LiveData, Coroutines/Flow 활용)

## 핵심 포인트

- **Architecture**: MVVM (Repository + ViewModel)
- **DB**: Room (KSP 사용)
- **Async/Stream**: Kotlin Coroutines + Flow 수집
- **UI**: Fragment + RecyclerView + ViewBinding

## 대략적인 동작

- 그룹(예: 소녀시대/트와이스)을 선택하고 멤버 이름/이미지를 입력
- Room DB에 저장 후 목록을 갱신해서 화면에 표시
- Flow 기반 상태(`Loading/Success/Error`)를 수집해 UI를 업데이트

## 실행 방법

- Android Studio에서 프로젝트 열기
- `app` 실행 (Run)

## 공개 저장소 업로드 주의

- 로컬 환경 경로가 들어가는 `local.properties`는 저장소에 포함하지 않습니다.
- `build/`, `app/build/`, `.gradle/` 같은 빌드 산출물 폴더는 저장소에 포함하지 않습니다.

