public class Electronics extends Item {
    private int warenty;

    public Electronics(String id, String name, int quantity, int price, int warenty) {
        super(id, name, quantity, price);
        this.warenty = warenty;
    }

    public int getWarenty() {
        return warenty;
    }

    public void setWarenty(int warenty) {
        this.warenty = warenty;
    }
}   