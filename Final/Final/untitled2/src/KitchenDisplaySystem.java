import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.*;
import java.util.List;
import java.util.Timer;

public class KitchenDisplaySystem extends JFrame {
    private DefaultTableModel orderTableModel;
    private JTable orderTable;
    private JLabel statusLabel;
    private OrderProcessor orderProcessor;
    private Timer updateTimer;

    public KitchenDisplaySystem(OrderProcessor orderProcessor) {
        this.orderProcessor = orderProcessor;
        setupGUI();
        startUpdateTimer();
    }

    private void setupGUI() {
        setTitle("Kitchen Display System");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(800, 600);
        setLocationRelativeTo(null);

        // Main panel
        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // Header
        JPanel headerPanel = new JPanel(new BorderLayout());
        JLabel titleLabel = new JLabel("Kitchen Orders", JLabel.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 20));
        statusLabel = new JLabel("Ready for orders");
        statusLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        
        headerPanel.add(titleLabel, BorderLayout.NORTH);
        headerPanel.add(statusLabel, BorderLayout.SOUTH);
        headerPanel.setBorder(BorderFactory.createEmptyBorder(0, 0, 10, 0));

        // Order table
        String[] columns = {"Order ID", "Items", "Customizations", "Status", "Time", "Actions"};
        orderTableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return column == 5; // Only action buttons are editable
            }
        };
        
        orderTable = new JTable(orderTableModel);
        orderTable.setRowHeight(60);
        orderTable.getColumnModel().getColumn(0).setPreferredWidth(100);
        orderTable.getColumnModel().getColumn(1).setPreferredWidth(200);
        orderTable.getColumnModel().getColumn(2).setPreferredWidth(150);
        orderTable.getColumnModel().getColumn(3).setPreferredWidth(100);
        orderTable.getColumnModel().getColumn(4).setPreferredWidth(100);
        orderTable.getColumnModel().getColumn(5).setPreferredWidth(150);

        JScrollPane scrollPane = new JScrollPane(orderTable);

        // Control panel
        JPanel controlPanel = new JPanel(new FlowLayout());
        JButton refreshBtn = new JButton("Refresh");
        JButton clearCompletedBtn = new JButton("Clear Completed");
        
        refreshBtn.addActionListener(e -> refreshOrders());
        clearCompletedBtn.addActionListener(e -> clearCompletedOrders());
        
        controlPanel.add(refreshBtn);
        controlPanel.add(clearCompletedBtn);

        mainPanel.add(headerPanel, BorderLayout.NORTH);
        mainPanel.add(scrollPane, BorderLayout.CENTER);
        mainPanel.add(controlPanel, BorderLayout.SOUTH);

        add(mainPanel);
    }

    public void addOrder(Order order) {
        // Orders are now managed by OrderProcessor, so we just update the display
        updateDisplay();
    }

    public void updateOrderStatus(String orderId, OrderStatus status) {
        orderProcessor.updateOrderStatus(orderId, status);
        updateDisplay();
    }

    private void updateDisplay() {
        orderTableModel.setRowCount(0);
        
        List<Order> allOrders = orderProcessor.getAllOrders();
        for (Order order : allOrders) {
            if (order.getStatus() != OrderStatus.READY) {
                String items = formatOrderItems(order);
                String customizations = formatCustomizations(order);
                String status = order.getStatus().toString();
                String time = getOrderTime(order);
                
                orderTableModel.addRow(new Object[]{
                    order.getOrderId(),
                    items,
                    customizations,
                    status,
                    time,
                    createActionButtons(order)
                });
            }
        }
        
        updateStatusLabel();
    }

    private String formatOrderItems(Order order) {
        StringBuilder sb = new StringBuilder();
        for (MenuItem item : order.getItems()) {
            sb.append("• ").append(item.getName()).append("\n");
        }
        return sb.toString().trim();
    }

    private String formatCustomizations(Order order) {
        // This would be enhanced to show actual customizations from OrderItem
        return "Standard";
    }

    private String getOrderTime(Order order) {
        // In a real system, you'd track actual order time
        return "10:30";
    }

    private JPanel createActionButtons(Order order) {
        JPanel buttonPanel = new JPanel(new FlowLayout());
        
        if (order.getStatus() == OrderStatus.PLACED) {
            JButton startBtn = new JButton("Start");
            startBtn.addActionListener(e -> {
                order.setStatus(OrderStatus.PREPARING);
                updateDisplay();
            });
            buttonPanel.add(startBtn);
        } else if (order.getStatus() == OrderStatus.PREPARING) {
            JButton readyBtn = new JButton("Ready");
            readyBtn.addActionListener(e -> {
                order.setStatus(OrderStatus.READY);
                updateDisplay();
            });
            buttonPanel.add(readyBtn);
        }
        
        return buttonPanel;
    }

    private void updateStatusLabel() {
        List<Order> allOrders = orderProcessor.getAllOrders();
        int totalOrders = allOrders.size();
        int preparingOrders = (int) allOrders.stream()
                .filter(o -> o.getStatus() == OrderStatus.PREPARING)
                .count();
        
        statusLabel.setText(String.format("Total Orders: %d | Preparing: %d", totalOrders, preparingOrders));
    }

    private void refreshOrders() {
        updateDisplay();
    }

    private void clearCompletedOrders() {
        // Orders are managed by OrderProcessor, so we just refresh the display
        updateDisplay();
    }

    private void startUpdateTimer() {
        updateTimer = new Timer();
        updateTimer.scheduleAtFixedRate(new java.util.TimerTask() {
            @Override
            public void run() {
                SwingUtilities.invokeLater(() -> updateDisplay());
            }
        }, 5000, 5000); // Update every 5 seconds
    }

    public void stopUpdateTimer() {
        if (updateTimer != null) {
            updateTimer.cancel();
        }
    }
}
