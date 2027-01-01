package inventory;

public class Cold extends Inventory{
    private int temperature;

    public Cold(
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

    public void setTemperature(int temperature) {
        this.temperature = temperature;
    }

    public int getTemperature() {
        return this.temperature;
    }
}
