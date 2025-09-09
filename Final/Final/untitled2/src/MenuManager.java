import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class MenuManager {
    private List<MenuItem> menuItems = new ArrayList<>();

    public void addMenuItem(MenuItem item) {
        menuItems.add(item);
        System.out.println("🍽️ Added menu item: " + item.getName());
    }

    public void removeMenuItem(String itemName) {
        menuItems.removeIf(item -> item.getName().equalsIgnoreCase(itemName));
        System.out.println("🗑️ Removed menu item: " + itemName);
    }

    public void displayMenu() {
        System.out.println("📋 Menu:");
        for (MenuItem item : menuItems) {
            System.out.println(item.getName() + " - " + item.getPrice() + " EGP [" + item.getCategory() + "]");
        }
    }

    public List<MenuItem> getMenuItems() {
        return menuItems;
    }

    // Filter by category
    public List<MenuItem> getItemsByCategory(String category) {
        return menuItems.stream()
                .filter(item -> item.getCategory().equalsIgnoreCase(category))
                .collect(Collectors.toList());
    }

    // Search by name or description
    public List<MenuItem> searchItems(String searchTerm) {
        String term = searchTerm.toLowerCase();
        return menuItems.stream()
                .filter(item -> item.getName().toLowerCase().contains(term) ||
                               item.getDescription().toLowerCase().contains(term))
                .collect(Collectors.toList());
    }

    // Filter by dietary tags
    public List<MenuItem> getItemsByDietaryTag(String tag) {
        return menuItems.stream()
                .filter(item -> item.hasDietaryTag(tag))
                .collect(Collectors.toList());
    }

    // Filter by allergens (exclude items with specific allergens)
    public List<MenuItem> getItemsWithoutAllergen(String allergen) {
        return menuItems.stream()
                .filter(item -> !item.hasAllergen(allergen))
                .collect(Collectors.toList());
    }

    // Sort by price (low to high)
    public List<MenuItem> getItemsSortedByPrice() {
        return menuItems.stream()
                .sorted((a, b) -> Double.compare(a.getPrice(), b.getPrice()))
                .collect(Collectors.toList());
    }

    // Sort by popularity (high to low)
    public List<MenuItem> getItemsSortedByPopularity() {
        return menuItems.stream()
                .sorted((a, b) -> Integer.compare(b.getPopularity(), a.getPopularity()))
                .collect(Collectors.toList());
    }

    // Sort by name (alphabetical)
    public List<MenuItem> getItemsSortedByName() {
        return menuItems.stream()
                .sorted((a, b) -> a.getName().compareToIgnoreCase(b.getName()))
                .collect(Collectors.toList());
    }

    // Get available categories
    public List<String> getCategories() {
        return menuItems.stream()
                .map(MenuItem::getCategory)
                .distinct()
                .collect(Collectors.toList());
    }

    // Get available dietary tags
    public List<String> getDietaryTags() {
        return menuItems.stream()
                .flatMap(item -> item.getDietaryTags().stream())
                .distinct()
                .collect(Collectors.toList());
    }

    // Get available allergens
    public List<String> getAllergens() {
        return menuItems.stream()
                .flatMap(item -> item.getAllergens().stream())
                .distinct()
                .collect(Collectors.toList());
    }

    // Increment popularity when item is ordered
    public void incrementItemPopularity(String itemName) {
        menuItems.stream()
                .filter(item -> item.getName().equalsIgnoreCase(itemName))
                .findFirst()
                .ifPresent(MenuItem::incrementPopularity);
    }
}
