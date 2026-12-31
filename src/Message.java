public class Message {
    // =========================================================
    //                    선택 인터페이스 화면
    // =========================================================
    public void showMenu() {
        System.out.println("""
        ==============================================================
                             [재고관리 CLI 프로그램]
                                 1. 재고 확인
                                  2. 입고
                                  3. 출고
                               4. 유통기한 확인
                                5. 시스템 정지
        ==============================================================
        """);
    }

    public void showCategory() {
        System.out.println("""
        ===============================================================
                               [카테고리를 입력하세요]
                                    1. 주류
                                    2. 음료
                                    3. 냉동
                                    4. 냉장
        ================================================================
        """);
    }

    // =========================================================
    //                      SYSTEM 메시지 관리
    // =========================================================
    public void startSystemMessage() {
        System.out.println("[SYSTEM] CLI 재고관리 프로그램 입니다. 1 ~ 4번을 눌러주세요");
    }

    public void endSystemMessage() {
        System.out.println("[SYSTEM] 이용해주셔서 감사합니다 :)");
    }

    // ==========================================================
    //                      INFO 메시지 관리
    // ==========================================================
    public void askMenuNumber() {
        System.out.print("[INFO] 메뉴를 선택하세요 > ");
    }

    public void askCategory() {
        System.out.print("[INFO] 재고 분류 번호를 입력해주세요 > ");
    }

    // ==========================================================
    //                      Error 메시지 관리
    // ==========================================================
    public void validCategoryError() {
        System.out.println("[ERROR] 올바른 입력이 아닙니다.(1 ~ 4 입력)");
    }

    public void validMenuError() {
        System.out.println("[ERROR] 올바른 입력이 아닙니다.(1 ~ 5 입력)");
    }

    // ==========================================================
    //                      공통 입력 메시지 관리
    // ==========================================================
    public void askProductName() {
        System.out.print("[INFO] 제품 이름을 입력해 주세요 > ");
    }

    public void askReceivedDate() {
        System.out.print("[INFO] 제품 입고 날짜를 입력해주세요 > ");
    }

    public void askInventoryQuantity() {
        System.out.print("[INFO] 제품 재고 수량을 입력해주세요 > ");
    }

    public void askProductPrice() {
        System.out.print("[INFO] 상품 금액을 입력해주세요 > ");
    }

    public void askExpirationDate() {
        System.out.print("[INFO] 유통기한을 입력해주세요 > ");
    }

    public void askAlcoholContent() {
        System.out.print("[INFO] 알콜 도수를 입력해주세요 > ");
    }

    public void askVolume() {
        System.out.print("[System] 용량을 입력해주세요 > ");
    }
}
