
import java.util.HashMap;

public class Inventory <T extends Item>{

    // Inventory related code would  go here
    private final HashMap<String, T> inventoryStore;
    private final RecentItemsTracker recentItemsTracker = new RecentItemsTracker();

    public Inventory() {
        this.inventoryStore = new  HashMap<>();
    }   

    public void add(T item) {
        if (inventoryStore.containsKey(item.getId())) {
            throw new IllegalArgumentException("ID " + item.getId() + " already exists in Inventory");
        }
        inventoryStore.put(item.getId(), item);
    }

    public void remove(String id) {
        if (!inventoryStore.containsKey(id)) {
            throw new IllegalArgumentException("ID " + id + " does not exist in Inventory");
        }
        inventoryStore.remove(id);
    }

    public T getItem(String id) {
        if(inventoryStore.get(id) == null){
            throw  new IllegalArgumentException("ID " + id + " does not exist in Inventory");
        }
        recentItemsTracker.addRecent(inventoryStore.get(id));
        return inventoryStore.get(id);
    }

    public T[] getAllBooks() {
        return inventoryStore.values().toArray((T[]) new Item[0]);
    }
}
