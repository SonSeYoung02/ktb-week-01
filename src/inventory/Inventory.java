package inventory;

public class Inventory {
    // 필드 변수
    private String productName;     // 상품 이름
    private int receivedDate;       // 입고 날짜
    private int inventoryQuantity;  // 재고 수량
    private long productPrice;       // 상품 금액
    private int expirationDate;     // 유통기한

    // 생성자
    public Inventory() {

    }

    public Inventory(String productName, int receivedDate, int inventoryQuantity,
                     long productPrice, int expirationDate) {

    }

    // 재입고
    public void reStock(int inventoryQuantity) {
        this.inventoryQuantity = inventoryQuantity;
    }

    // 유통기한 확인
    public int checkExpirationDate() {
        return this.expirationDate;
    }

}
