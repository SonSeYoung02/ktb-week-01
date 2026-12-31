package inventory;

public class Alcohol extends Inventory {
    private int alcoholContent; // 알콜 도수
    private int volume;         // 용량

    public int checkVolume() {
        return this.volume;
    }

    public int checkAlcoholContent() {
        return this.alcoholContent;
    }
}
