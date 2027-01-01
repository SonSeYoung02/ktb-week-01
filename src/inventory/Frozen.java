package inventory;

public class Frozen extends Inventory{
    private int temperature;

    public Frozen(
            String productName,
            String receivedDate,
            int inventoryQuantity,
            long productPrice,
            String expirationDate,
            int temperature
    ) {
        super(
                productName,
                receivedDate,
                inventoryQuantity,
                productPrice,
                expirationDate
        );
        this.temperature = temperature;
    }

    public int getTemperature() {
        return this.temperature;
    }
}
