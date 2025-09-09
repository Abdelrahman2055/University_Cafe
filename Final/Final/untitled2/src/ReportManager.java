import java.util.List;

public class ReportManager {

    // Generates a sales report from a list of orders
    public String generateSalesReport(List<Order> orders) {
        double totalSales = 0.0;
        int totalOrders = orders.size();

        for (Order order : orders) {
            totalSales += order.getTotalAmount();
        }

        return "📊 Sales Report\n"
                + "Total Orders: " + totalOrders + "\n"
                + "Total Sales: " + totalSales + " EGP\n";
    }

    // Generates a loyalty points report from a list of students
    public String generateLoyaltyReport(List<Student> students) {
        int totalPoints = 0;

        for (Student student : students) {
            totalPoints += student.getLoyaltyPoints();
        }

        return "🎁 Loyalty Points Report\n"
                + "Total Students: " + students.size() + "\n"
                + "Total Points Accumulated: " + totalPoints + "\n";
    }
}
