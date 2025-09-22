class Order {
    String orderId;
    String orderDate;

// Constructor
    Order(String orderId, String orderDate) {
        this.orderId = orderId;
        this.orderDate = orderDate;
    }

 // Method to return status
    String getOrderStatus() {
        return "Order placed";
    }
}

// First-level subclass
class ShippedOrder extends Order {
    String trackingNumber;
// Constructor
    ShippedOrder(String orderId, String orderDate, String trackingNumber) {
        super(orderId, orderDate);  // Call Order constructor
        this.trackingNumber = trackingNumber;
    }
// Override method
    @Override
    String getOrderStatus() {
        return "Order shipped - Tracking Number: " + trackingNumber;
    }
}
// Second-level subclass
class DeliveredOrder extends ShippedOrder {
    String deliveryDate;
// Constructor
    DeliveredOrder(String orderId, String orderDate, String trackingNumber, String deliveryDate) {
        super(orderId, orderDate, trackingNumber);  // Call ShippedOrder constructor
        this.deliveryDate = deliveryDate;
    }
// Override method
    @Override
    String getOrderStatus() {
        return "Order delivered on " + deliveryDate;
    }
}
// Main class to test
public class OrderManagement {
public static void main(String[] args) {
// Create base Order
Order order = new Order("O1001", "2025-09-20");
System.out.println(order.getOrderStatus());
// Create ShippedOrder
ShippedOrder shippedOrder = new ShippedOrder("O1002", "2025-09-18", "TRK123456");
System.out.println(shippedOrder.getOrderStatus());
// Create DeliveredOrder
DeliveredOrder deliveredOrder = new DeliveredOrder("O1003", "2025-09-15", "TRK654321", "2025-09-20");
System.out.println(deliveredOrder.getOrderStatus());
    }
}