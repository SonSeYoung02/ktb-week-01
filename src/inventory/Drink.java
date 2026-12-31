package inventory;

public class Drink extends Inventory {
    private int volume;

    public Drink(
            String productName,
            String receivedDate,
            int inventoryQuantity,
            long productPrice,
            String expirationDate,
            int volume
    ) {
        super(
                productName,
                receivedDate,
                inventoryQuantity,
                productPrice,
                expirationDate
        );
        this.volume = volume;
    }

    public int getVolume() {
        return this.volume;
    }
}
