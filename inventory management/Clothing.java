public class Clothing extends Item{
    private final String size;

    public Clothing(String size, String id, String name, int quantity, int price) {
        super(id, name, quantity, price);
        this.size = size;
    }
    
    public String getSize() {
        return size;
    }
}
