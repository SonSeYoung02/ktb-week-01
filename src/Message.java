import inventory.Alcohol;
import inventory.Cold;
import inventory.Drink;
import inventory.Frozen;

import java.util.List;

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

    public void emptyInventoryQuantity() {
        System.out.println("[SYSTEM] 재고가 없습니다.");
    }

    public void sendProductDeleteMessage(String productName) {
        System.out.println("[SYSTEM]" + productName + "이 출고되었습니다.");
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
        System.out.print("[INFO] 제품 이름을 입력해 주세요(ex. 카스) > ");
    }

    public void askReceivedDate() {
        System.out.print("[INFO] 제품 입고 날짜를 입력해주세요(ex. 2027-01-01) > ");
    }

    public void askInventoryQuantity() {
        System.out.print("[INFO] 제품 재고 수량을 입력해주세요(ex. 3, 단위: 개) > ");
    }

    public void askProductPrice() {
        System.out.print("[INFO] 상품 금액을 입력해주세요(ex. 200000, 단위: 원) > ");
    }

    public void askExpirationDate() {
        System.out.print("[INFO] 유통기한을 입력해주세요(ex. 2027-01-01) > ");
    }

    public void askAlcoholContent() {
        System.out.print("[INFO] 알콜 도수를 입력해주세요(ex. 15, 단위: 도) > ");
    }

    public void askVolume() {
        System.out.print("[INFO] 용량을 입력해주세요(ex. 500, 단위:ml) > ");
    }

    public void askTemperature() {
        System.out.println("[INFO] 온도를 입력해주세요(ex. 25, 단위:도) > ");
    }

    // ==========================================================
    //                      재고 확인 메시지 관리
    // ==========================================================
    public void showAlcoholInventory(List<Alcohol> alcoholList) {
        for (Alcohol alcohol : alcoholList) {
            System.out.println("================================================================");
            System.out.println("재고 이름: " + alcohol.getProductName());
            System.out.println("재고 개수: " + alcohol.getInventoryQuantity() + " 개");
            System.out.println("입고 날짜: " + alcohol.getReceivedDate());
            System.out.println("상품 금액: " + alcohol.getProductPrice() + " 원");
            System.out.println("알콜 도수: " + alcohol.getAlcoholContent() + " 도");
            System.out.println("용량: " + alcohol.getVolume() + " ml");
        }
        System.out.println("----------------------------------------------------------------");
    }

    public void showDrinkInventory(List<Drink> drinkList) {
        for (Drink drink : drinkList) {
            System.out.println("================================================================");
            System.out.println("재고 이름: " + drink.getProductName());
            System.out.println("재고 개수: " + drink.getInventoryQuantity() + " 개");
            System.out.println("입고 날짜: " + drink.getReceivedDate());
            System.out.println("상품 금액: " + drink.getProductPrice() + " 원");
            System.out.println("용량: " + drink.getVolume() + " ml");
        }
        System.out.println("----------------------------------------------------------------");
    }

    public void showFrozenInventory(List<Frozen> frozenList) {
        for (Frozen frozen : frozenList) {
            System.out.println("================================================================");
            System.out.println("재고 이름: " + frozen.getProductName());
            System.out.println("재고 개수: " + frozen.getInventoryQuantity() + " 개");
            System.out.println("입고 날짜: " + frozen.getReceivedDate());
            System.out.println("상품 금액: " + frozen.getProductPrice() + " 원");
            System.out.println("온도: " + frozen.getTemperature() + " 도");
        }
        System.out.println("----------------------------------------------------------------");
    }

    public void showColdInventory(List<Cold> coldList) {
        for (Cold cold : coldList) {
            System.out.println("================================================================");
            System.out.println("재고 이름: " + cold.getProductName());
            System.out.println("재고 개수: " + cold.getInventoryQuantity() + "개");
            System.out.println("입고 날짜: " + cold.getReceivedDate());
            System.out.println("상품 금액: " + cold.getProductPrice() + " 원");
            System.out.println("용량: " + cold.getTemperature() + " ml");
        }
    }

    // ==========================================================
    //                   유통기한 확인 메시지 관리
    // ==========================================================
    public void showAlcoholExpirationDate(List<Alcohol> alcoholList) {
        for (Alcohol alcohol : alcoholList) {
            System.out.println("================================================================");
            System.out.println("재고 이름: " + alcohol.getProductName());
            System.out.println("유통 기한: " + alcohol.getExpirationDate());
        }
    }

    public void showDrinkExpirationDate(List<Drink> drinkList) {
        for (Drink drink : drinkList) {
            System.out.println("================================================================");
            System.out.println("재고 이름: " + drink.getProductName());
            System.out.println("유통 기한: " + drink.getExpirationDate());
        }
    }

    public void showFrozenExpirationDate(List<Frozen> frozenList) {
        for (Frozen frozen : frozenList) {
            System.out.println("================================================================");
            System.out.println("재고 이름: " + frozen.getProductName());
            System.out.println("유통 기한: " + frozen.getExpirationDate());
        }
    }

    public void showColdExpirationDate(List<Cold> coldList) {
        for (Cold cold : coldList) {
            System.out.println("================================================================");
            System.out.println("재고 이름: " + cold.getProductName());
            System.out.println("유통 기한: " + cold.getExpirationDate());
        }
    }
}
