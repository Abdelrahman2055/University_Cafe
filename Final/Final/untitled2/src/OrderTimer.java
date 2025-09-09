import javax.swing.*;
import java.awt.*;
import java.util.Timer;
import java.util.TimerTask;

public class OrderTimer {
    private Timer timer;
    private JDialog dialog;
    private JLabel countdownLabel;
    private int secondsRemaining;
    private String orderId;
    
    public OrderTimer(String orderId, int minutes) {
        this.orderId = orderId;
        this.secondsRemaining =  10;
        createCountdownDialog();
        startTimer();
    }
    
    private void createCountdownDialog() {
        dialog = new JDialog((Frame) null, "Order in Progress", false);
        dialog.setLayout(new BorderLayout());
        dialog.setSize(300, 150);
        dialog.setLocationRelativeTo(null);
        dialog.setDefaultCloseOperation(JDialog.DO_NOTHING_ON_CLOSE);
        
        countdownLabel = new JLabel("Order " + orderId + " will be ready in: " + formatTime(secondsRemaining));
        countdownLabel.setFont(new Font("Arial", Font.BOLD, 16));
        countdownLabel.setHorizontalAlignment(SwingConstants.CENTER);
        
        JButton cancelButton = new JButton("Cancel Order");
        cancelButton.addActionListener(e -> {
            stopTimer();
            dialog.dispose();
        });
        
        dialog.add(countdownLabel, BorderLayout.CENTER);
        dialog.add(cancelButton, BorderLayout.SOUTH);
        dialog.setVisible(true);
    }
    
    private void startTimer() {
        timer = new Timer();
        timer.scheduleAtFixedRate(new TimerTask() {
            @Override
            public void run() {
                secondsRemaining--;
                SwingUtilities.invokeLater(() -> {
                    countdownLabel.setText("Order " + orderId + " will be ready in: " + formatTime(secondsRemaining));
                });
                
                if (secondsRemaining <= 0) {
                    stopTimer();
                    SwingUtilities.invokeLater(() -> {
                        showOrderReadyAlert();
                        dialog.dispose();
                    });
                }
            }
        }, 10, 10);
    }
    
    private void stopTimer() {
        if (timer != null) {
            timer.cancel();
            timer = null;
        }
    }
    
    private void showOrderReadyAlert() {
        JOptionPane.showMessageDialog(null,
            "🎉 Order " + orderId + " is ready!\nPlease collect your order.",
            "Order Ready!",
            JOptionPane.INFORMATION_MESSAGE);
    }
    
    private String formatTime(int seconds) {
        int minutes = seconds / 60;
        int secs = seconds % 60;
        return String.format("%02d:%02d", minutes, secs);
    }
}
