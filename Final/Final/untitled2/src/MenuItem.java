import java.util.*;

public class MenuItem {
    private String name;
    private String description;
    private double price;
    private String category;
    private int popularity;
    private List<String> dietaryTags;
    private List<String> allergens;
    private List<String> customizationOptions;
    private boolean available;
    private int preparationTime; // in minutes

    public MenuItem(String name, String description, double price, String category) {
        this.name = name;
        this.description = description;
        this.price = price;
        this.category = category;
        this.popularity = 0;
        this.dietaryTags = new ArrayList<>();
        this.allergens = new ArrayList<>();
        this.customizationOptions = new ArrayList<>();
        this.available = true;
        this.preparationTime = 10; // default 10 minutes
    }

    // Enhanced constructor
    public MenuItem(String name, String description, double price, String category, 
                   List<String> dietaryTags, List<String> allergens, 
                   List<String> customizationOptions, int preparationTime) {
        this(name, description, price, category);
        this.dietaryTags = dietaryTags != null ? dietaryTags : new ArrayList<>();
        this.allergens = allergens != null ? allergens : new ArrayList<>();
        this.customizationOptions = customizationOptions != null ? customizationOptions : new ArrayList<>();
        this.preparationTime = preparationTime;
    }

    // Getters
    public String getName() { return name; }
    public String getDescription() { return description; }
    public double getPrice() { return price; }
    public String getCategory() { return category; }
    public int getPopularity() { return popularity; }
    public List<String> getDietaryTags() { return dietaryTags; }
    public List<String> getAllergens() { return allergens; }
    public List<String> getCustomizationOptions() { return customizationOptions; }
    public boolean isAvailable() { return available; }
    public int getPreparationTime() { return preparationTime; }

    // Setters
    public void setPrice(double price) { this.price = price; }
    public void setAvailable(boolean available) { this.available = available; }
    public void setPreparationTime(int preparationTime) { this.preparationTime = preparationTime; }
    
    public void incrementPopularity() { this.popularity++; }
    
    public void addDietaryTag(String tag) { 
        if (!dietaryTags.contains(tag)) dietaryTags.add(tag); 
    }
    
    public void addAllergen(String allergen) { 
        if (!allergens.contains(allergen)) allergens.add(allergen); 
    }
    
    public void addCustomizationOption(String option) { 
        if (!customizationOptions.contains(option)) customizationOptions.add(option); 
    }

    public boolean hasDietaryTag(String tag) {
        return dietaryTags.contains(tag);
    }

    public boolean hasAllergen(String allergen) {
        return allergens.contains(allergen);
    }

    @Override
    public String toString() {
        return name + " - " + price + " EGP [" + category + "]";
    }
}
