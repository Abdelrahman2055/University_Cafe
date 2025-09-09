import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.time.LocalDateTime;

public class Order {
    private String orderId;
    private Student student;
    private List<OrderItem> orderItems;
    private double totalAmount;
    private OrderStatus status;
    private LocalDateTime orderTime;
    private LocalDateTime estimatedReadyTime;
    private String specialInstructions;

    public Order(Student student) {
        this.orderId = UUID.randomUUID().toString();
        this.student = student;
        this.orderItems = new ArrayList<>();
        this.status = OrderStatus.PLACED;
        this.orderTime = LocalDateTime.now();
        this.specialInstructions = "";
    }

    public void addOrderItem(OrderItem orderItem) {
        orderItems.add(orderItem);
        recalculateTotal();
    }

    public void removeOrderItem(OrderItem orderItem) {
        if (orderItems.remove(orderItem)) {
            recalculateTotal();
        }
    }

    public void addItem(MenuItem item, int quantity) {
        OrderItem orderItem = new OrderItem(item, quantity);
        addOrderItem(orderItem);
    }

    public void addItem(MenuItem item, int quantity, List<String> customizations, String specialInstructions) {
        OrderItem orderItem = new OrderItem(item, quantity, customizations, specialInstructions);
        addOrderItem(orderItem);
    }

    private void recalculateTotal() {
        totalAmount = orderItems.stream()
                .mapToDouble(OrderItem::getTotalPrice)
                .sum();
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    public String getOrderId() {
        return orderId;
    }

    public Student getStudent() {
        return student;
    }

    public List<OrderItem> getOrderItems() {
        return orderItems;
    }

    // For backward compatibility
    public List<MenuItem> getItems() {
        List<MenuItem> items = new ArrayList<>();
        for (OrderItem orderItem : orderItems) {
            for (int i = 0; i < orderItem.getQuantity(); i++) {
                items.add(orderItem.getMenuItem());
            }
        }
        return items;
    }

    public OrderStatus getStatus() {
        return status;
    }

    public void setStatus(OrderStatus status) {
        this.status = status;
        if (status == OrderStatus.PREPARING) {
            calculateEstimatedReadyTime();
        }
    }

    public LocalDateTime getOrderTime() {
        return orderTime;
    }

    public LocalDateTime getEstimatedReadyTime() {
        return estimatedReadyTime;
    }

    public String getSpecialInstructions() {
        return specialInstructions;
    }

    public void setSpecialInstructions(String specialInstructions) {
        this.specialInstructions = specialInstructions;
    }

    private void calculateEstimatedReadyTime() {
        int totalPrepTime = orderItems.stream()
                .mapToInt(item -> item.getMenuItem().getPreparationTime() * item.getQuantity())
                .sum();
        this.estimatedReadyTime = orderTime.plusMinutes(totalPrepTime);
    }

    public int getEstimatedWaitTimeMinutes() {
        if (estimatedReadyTime == null) {
            return 0;
        }
        return (int) java.time.Duration.between(LocalDateTime.now(), estimatedReadyTime).toMinutes();
    }

    public String getOrderSummary() {
        StringBuilder summary = new StringBuilder();
        summary.append("Order ID: ").append(orderId).append("\n");
        summary.append("Student: ").append(student.getName()).append("\n");
        summary.append("Items:\n");
        
        for (OrderItem item : orderItems) {
            summary.append("  ").append(item.toString()).append("\n");
        }
        
        summary.append("Total: ").append(totalAmount).append(" EGP\n");
        summary.append("Status: ").append(status).append("\n");
        
        if (!specialInstructions.isEmpty()) {
            summary.append("Special Instructions: ").append(specialInstructions).append("\n");
        }
        
        return summary.toString();
    }
}
