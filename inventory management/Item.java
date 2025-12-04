public abstract class Item implements Comparable<Item> {
    private final String id;
    private final String name;
    private final int quantity;
    private final int price;

    Item(String id, String name, int quantity, int price) {
        this.id = id;
        this.name = name;
        this.quantity = quantity;
        this.price = price;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getQuantity() {
        return quantity;
    }

    public int getPrice() {
        return price;
    }

    @Override
    public int compareTo(Item other) {
        if(this.price < other.price) {
            return -1;
        } else if (this.price > other.price) {
            return 1;
        }else {
            return 0;
        }
    }

}