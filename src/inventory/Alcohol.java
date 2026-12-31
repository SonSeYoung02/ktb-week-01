package inventory;

import java.util.Scanner;

public class Alcohol<Message> extends Inventory {
    private int alcoholContent; // 알콜 도수
    private int volume;         // 용량

    public Alcohol(
            String productName,
            String receivedDate,
            int inventoryQuantity,
            long productPrice,
            String expirationDate,
            int alcoholContent,
            int volume
    ) {
        super(
            productName,
            receivedDate,
            inventoryQuantity,
            productPrice,
            expirationDate
        );
        this.alcoholContent = alcoholContent;
        this.volume = volume;
    }

    public void alcoholInventoryQuantity() {
        System.out.println("알콜의 남은 수량은 " + getInventoryQuantity() + "개 입니다.");
    }

    public int getVolume() {
        return this.volume;
    }

    public int getAlcoholContent() {
        return this.alcoholContent;
    }
}
