import java.util.*;

public class OrderItem {
    private MenuItem menuItem;
    private int quantity;
    private List<String> customizations;
    private String specialInstructions;
    private double totalPrice;

    public OrderItem(MenuItem menuItem, int quantity) {
        this.menuItem = menuItem;
        this.quantity = quantity;
        this.customizations = new ArrayList<>();
        this.specialInstructions = "";
        this.totalPrice = menuItem.getPrice() * quantity;
    }

    public OrderItem(MenuItem menuItem, int quantity, List<String> customizations, String specialInstructions) {
        this(menuItem, quantity);
        this.customizations = customizations != null ? customizations : new ArrayList<>();
        this.specialInstructions = specialInstructions != null ? specialInstructions : "";
    }

    // Getters
    public MenuItem getMenuItem() { return menuItem; }
    public int getQuantity() { return quantity; }
    public List<String> getCustomizations() { return customizations; }
    public String getSpecialInstructions() { return specialInstructions; }
    public double getTotalPrice() { return totalPrice; }

    // Setters
    public void setQuantity(int quantity) { 
        this.quantity = quantity; 
        this.totalPrice = menuItem.getPrice() * quantity;
    }
    
    public void setCustomizations(List<String> customizations) { 
        this.customizations = customizations != null ? customizations : new ArrayList<>(); 
    }
    
    public void setSpecialInstructions(String specialInstructions) { 
        this.specialInstructions = specialInstructions != null ? specialInstructions : ""; 
    }

    public void addCustomization(String customization) {
        if (!customizations.contains(customization)) {
            customizations.add(customization);
        }
    }

    public void removeCustomization(String customization) {
        customizations.remove(customization);
    }

    public String getCustomizationSummary() {
        if (customizations.isEmpty() && specialInstructions.isEmpty()) {
            return "";
        }
        
        StringBuilder summary = new StringBuilder();
        if (!customizations.isEmpty()) {
            summary.append("Customizations: ").append(String.join(", ", customizations));
        }
        if (!specialInstructions.isEmpty()) {
            if (summary.length() > 0) summary.append(" | ");
            summary.append("Special: ").append(specialInstructions);
        }
        return summary.toString();
    }

    @Override
    public String toString() {
        String base = quantity + "x " + menuItem.getName() + " - " + totalPrice + " EGP";
        String customization = getCustomizationSummary();
        return customization.isEmpty() ? base : base + " (" + customization + ")";
    }
}
