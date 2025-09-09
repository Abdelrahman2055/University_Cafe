import java.util.*;
import java.io.*;

public class OrderHistory {
    private Map<String, List<Order>> studentOrderHistory;
    private static final String HISTORY_FILE = "order_history.txt";

    public OrderHistory() {
        studentOrderHistory = new HashMap<>();
        loadOrderHistory();
    }

    public void addOrder(String studentId, Order order) {
        studentOrderHistory.computeIfAbsent(studentId, k -> new ArrayList<>()).add(order);
        saveOrderHistory();
    }

    public List<Order> getStudentOrderHistory(String studentId) {
        return studentOrderHistory.getOrDefault(studentId, new ArrayList<>());
    }

    public List<Order> getRecentOrders(String studentId, int count) {
        List<Order> orders = getStudentOrderHistory(studentId);
        if (orders.size() <= count) {
            return new ArrayList<>(orders);
        }
        return orders.subList(orders.size() - count, orders.size());
    }

    public List<MenuItem> getFavoriteItems(String studentId) {
        Map<MenuItem, Integer> itemCount = new HashMap<>();
        List<Order> orders = getStudentOrderHistory(studentId);
        
        for (Order order : orders) {
            for (MenuItem item : order.getItems()) {
                itemCount.put(item, itemCount.getOrDefault(item, 0) + 1);
            }
        }
        
        // Sort by frequency and return top 5
        return itemCount.entrySet().stream()
                .sorted(Map.Entry.<MenuItem, Integer>comparingByValue().reversed())
                .limit(5)
                .map(Map.Entry::getKey)
                .collect(ArrayList::new, ArrayList::add, ArrayList::addAll);
    }

    public double getTotalSpent(String studentId) {
        return getStudentOrderHistory(studentId).stream()
                .mapToDouble(Order::getTotalAmount)
                .sum();
    }

    public int getOrderCount(String studentId) {
        return getStudentOrderHistory(studentId).size();
    }

    private void loadOrderHistory() {
        try (BufferedReader reader = new BufferedReader(new FileReader(HISTORY_FILE))) {
            String line;
            while ((line = reader.readLine()) != null) {
                // Format: studentId,orderId,orderDate,status,totalAmount
                String[] parts = line.split(",");
                if (parts.length >= 5) {
                    String studentId = parts[0];
                    String orderId = parts[1];
                    // Note: This is a simplified loading. In a real system, you'd need to reconstruct the full order
                    // For now, we'll just track that the order exists
                }
            }
        } catch (IOException e) {
            // File doesn't exist yet, which is fine
        }
    }

    private void saveOrderHistory() {
        try (PrintWriter writer = new PrintWriter(new FileWriter(HISTORY_FILE))) {
            for (Map.Entry<String, List<Order>> entry : studentOrderHistory.entrySet()) {
                String studentId = entry.getKey();
                for (Order order : entry.getValue()) {
                    writer.println(studentId + "," + order.getOrderId() + "," + 
                                 System.currentTimeMillis() + "," + 
                                 order.getStatus() + "," + order.getTotalAmount());
                }
            }
        } catch (IOException e) {
            System.err.println("Error saving order history: " + e.getMessage());
        }
    }
}
