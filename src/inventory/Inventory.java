package inventory;

public class Inventory {
    // 필드 변수
    private String productName;     // 상품 이름
    private String receivedDate;       // 입고 날짜
    private int inventoryQuantity;  // 재고 수량
    private long productPrice;       // 상품 금액
    private String expirationDate;     // 유통기한

    // 생성자
    public Inventory() {
    }

    public Inventory(
            String productName,
            String receivedDate,
            int inventoryQuantity,
            long productPrice,
            String expirationDate
    ) {
        this.productName = productName;
        this.receivedDate = receivedDate;
        this.inventoryQuantity = inventoryQuantity;
        this.productPrice = productPrice;
        this.expirationDate = expirationDate;
    }

    // 재입고
    public void reStock(int inventoryQuantity) {
        this.inventoryQuantity += inventoryQuantity;
    }

    public String getProductName() {
        return this.productName;
    }

    public String getReceivedDate() {
        return this.receivedDate;
    }

    public int getInventoryQuantity() {
        return this.inventoryQuantity;
    }

    public String getExpirationDate() {
        return this.expirationDate;
    }

    public long getProductPrice() {
        return this.productPrice;
    }
}
