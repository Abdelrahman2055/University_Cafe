import java.util.HashMap;
import java.util.Map;
import java.io.*;

public class AdminManager {
    private Map<String, Admin> admins = new HashMap<>();
    private static final String ADMINS_FILE = "admins.txt";
    
    public AdminManager() {
        loadAdminsFromFile();
        // Create default admin if no admins exist
        if (admins.isEmpty()) {
            registerAdmin("admin", "admin123", "System Administrator");
        }
    }
    
    public String registerAdmin(String username, String password, String fullName) {
        if (!admins.containsKey(username)) {
            Admin admin = new Admin(username, password, fullName);
            admins.put(username, admin);
            saveAdminsToFile();
            System.out.println("👨‍💼 Admin " + fullName + " registered successfully.");
            return username;
        } else {
            System.out.println("⚠️ Admin username already exists.");
            return null;
        }
    }
    
    public Admin login(String username, String password) {
        Admin admin = admins.get(username);
        if (admin != null && admin.getPassword().equals(password)) {
            System.out.println("🔑 Admin login successful for " + admin.getFullName());
            return admin;
        }
        System.out.println("❌ Admin login failed.");
        return null;
    }
    
    public Map<String, Admin> getAllAdmins() {
        return admins;
    }
    
    private void loadAdminsFromFile() {
        try (BufferedReader reader = new BufferedReader(new FileReader(ADMINS_FILE))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length == 3) {
                    String username = parts[0];
                    String password = parts[1];
                    String fullName = parts[2];
                    Admin admin = new Admin(username, password, fullName);
                    admins.put(username, admin);
                }
            }
        } catch (IOException e) {
            // File doesn't exist yet, which is fine for new installations
        }
    }
    
    private void saveAdminsToFile() {
        try (PrintWriter writer = new PrintWriter(new FileWriter(ADMINS_FILE))) {
            for (Admin admin : admins.values()) {
                writer.println(admin.getUsername() + "," + 
                             admin.getPassword() + "," + 
                             admin.getFullName());
            }
        } catch (IOException e) {
            System.err.println("Error saving admins to file: " + e.getMessage());
        }
    }
}
