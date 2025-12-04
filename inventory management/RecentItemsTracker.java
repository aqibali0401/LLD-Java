
import java.util.LinkedList;
public class RecentItemsTracker {
    private final int MAX_SIZE = 3;
    private final LinkedList<Item> recentItems;

    public RecentItemsTracker(){
        // this.MAX_SIZE = size;
        this.recentItems = new LinkedList<>();
    }

    public void addRecent(Item item){
        if(recentItems.contains(item)){
            recentItems.remove(item);
        }
        else if(recentItems.size() == MAX_SIZE){
            recentItems.removeLast();
        }
        recentItems.addFirst(item);
    }

    public LinkedList<Item> getRecentList(){       
        return recentItems;
    }

    public void clearRecent(){
        recentItems.clear();
    }    
}