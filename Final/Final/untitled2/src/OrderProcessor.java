import java.util.ArrayList;
import java.util.List;

public class OrderProcessor {
    private List<Order> orders = new ArrayList<>();
    private LoyaltyProgram loyaltyProgram = new LoyaltyProgram();

    public Order placeOrder(Student student, List<MenuItem> items, PaymentHandler paymentHandler) {
        Order order = new Order(student);

        for (MenuItem item : items) {
            OrderItem orderItem = new OrderItem(item, 1);
            order.addOrderItem(orderItem);
        }

        double total = order.getTotalAmount();
        if (paymentHandler.processPayment(total)) {
            order.setStatus(OrderStatus.CONFIRMED);
            orders.add(order);


            loyaltyProgram.awardPoints(student, total);

            System.out.println("🛒 Order placed successfully. Order ID: " + order.getOrderId());
            return order;
        } else {
            System.out.println("❌ Payment failed. Order not placed.");
            return null;
        }
    }


    public void updateOrderStatus(String orderId, OrderStatus status) {
        for (Order order : orders) {
            if (order.getOrderId().equals(orderId)) {
                order.setStatus(status);
                System.out.println("📦 Order " + orderId + " updated to: " + status);
                return;
            }
        }
        System.out.println("⚠️ Order not found.");
    }


    public List<Order> getAllOrders() {
        return orders;
    }
}
