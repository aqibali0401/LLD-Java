
import java.util.PriorityQueue;

public class Orders implements Comparable<Orders> {

    private final String orderId;
    private final String itemId;
    private final int quantity;
    private final boolean isExpress;

    // orders with be in sorted order, like when we need to delever express will be delever first and then normal orders based on order date. but in express orders also orderid will be consider shortest order id will be delever first in both in express and normal orders.
    public Orders(String orderId, String itemId, int quantity, boolean isExpress) {
        this.orderId = orderId;
        this.itemId = itemId;
        this.quantity = quantity;
        this.isExpress = isExpress;
    }

    private final PriorityQueue<Orders> orderQueue = new PriorityQueue<>();

    public String getOrderId() {
        return orderId;
    }
    public String getItemId() {
        return itemId;
    }
    public int getQuantity() {
        return quantity;
    }
    public boolean isExpress() {
        return isExpress;
    }
    public void addOrder(Orders order) {
        orderQueue.add(order);  // Auto-sorts!
    }
    public Orders deliverNextOrder() {
        return orderQueue.poll();  // Gets & removes highest priority order
    }

    @Override
    public int compareTo(Orders other) {
        // 1. Express orders first
        if (this.isExpress() != other.isExpress()) {
            return this.isExpress() ? -1 : 1;
        }
        // 2. Within same type (both express or both normal), shortest orderId first
        if (this.getOrderId().length() != other.getOrderId().length()) {
            return Integer.compare(this.getOrderId().length(), other.getOrderId().length());
        }
        return this.getOrderId().compareTo(other.getOrderId());
    }
}
