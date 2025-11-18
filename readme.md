점심 메뉴 추천 앱

 코틀린

onBackPressed() 메서드 -> onBackPressedDispatcher

onBackPressedDispatcher란?
onBackPressedDispatcher는 AndroidX 라이브러리에서 제공하는 기능으로,
Activity와 Fragment 모두에서 뒤로가기 버튼 이벤트를 보다 세밀하게 처리할 수 있도록 지원합니다.
기존의 onBackPressed() 메서드를 단순히 오버라이드하는 방식과 달리,
onBackPressedDispatcher를 사용하면 여러 컴포넌트가 동시에 이벤트를 처리할 수 있어 복잡한 화면 전환이나 Fragment 간의 이벤트 처리에 유리합니다.
이 방식은 앱의 생명주기와 밀접하게 연동되어, 화면 전환이나 백스택 관리 측면에서 장점을 가져갈 수 있습니다.