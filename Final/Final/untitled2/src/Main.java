import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class Main extends JFrame {
    private StudentManager studentManager;
    private AdminManager adminManager;
    private MenuManager menuManager;
    private OrderProcessor orderProcessor;
    private ReportManager reportManager;
    private OrderHistory orderHistory;
    private KitchenDisplaySystem kitchenDisplay;
    
    private Student currentStudent;
    private Admin currentAdmin;
    private List<OrderItem> currentOrder;
    
    // GUI Components
    private JPanel mainPanel;
    private CardLayout cardLayout;
    
    // Student Registration Components
    private JTextField studentNameField;
    private JPasswordField studentPasswordField;
    
    // Student Login Components
    private JTextField studentIdField;
    private JPasswordField studentLoginPasswordField;
    
    // Admin Registration Components
    private JTextField adminUsernameField, adminFullNameField;
    private JPasswordField adminPasswordField;
    
    // Admin Login Components
    private JTextField adminLoginUsernameField;
    private JPasswordField adminLoginPasswordField;
    
    // Menu Panel Components
    private JTable menuTable;
    private DefaultTableModel menuTableModel;
    private JTable orderTable;
    private DefaultTableModel orderTableModel;
    private JLabel totalLabel;
    
    // Enhanced Menu Components
    private JComboBox<String> categoryFilter;
    private JTextField searchField;
    private JComboBox<String> sortComboBox;
    private JComboBox<String> dietaryFilter;
    private JComboBox<String> allergenFilter;
    private JButton searchButton;
    private JButton clearFiltersButton;

    private JTable adminMenuTable;
    private DefaultTableModel adminMenuTableModel;
    private JTextField itemNameField, itemDescField, itemPriceField, itemCategoryField;
    
    public Main() {
        initializeManagers();
        setupGUI();
        preloadData();
    }
    
    private void initializeManagers() {
        studentManager = new StudentManager();
        adminManager = new AdminManager();
        menuManager = new MenuManager();
        orderProcessor = new OrderProcessor();
        reportManager = new ReportManager();
        orderHistory = new OrderHistory();
        kitchenDisplay = new KitchenDisplaySystem(orderProcessor);
        currentOrder = new ArrayList<>();
    }
    
    private void setupGUI() {
        setTitle("University Cafeteria System");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1000, 700);
        setLocationRelativeTo(null);

        mainPanel = new JPanel();
        cardLayout = new CardLayout();
        mainPanel.setLayout(cardLayout);
        

        createMainMenuPanel();
        createStudentRegistrationPanel();
        createStudentLoginPanel();
        createAdminRegistrationPanel();
        createAdminLoginPanel();
        createStudentPanel();
        createAdminPanel();
        
        add(mainPanel);

        cardLayout.show(mainPanel, "MAIN_MENU");
    }
    
    private void createMainMenuPanel() {
        JPanel mainMenuPanel = new JPanel(new BorderLayout());
        mainMenuPanel.setBorder(new EmptyBorder(100, 100, 100, 100));

        JLabel titleLabel = new JLabel("University Cafeteria System", JLabel.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 28));
        titleLabel.setBorder(new EmptyBorder(0, 0, 50, 0));

        JPanel buttonPanel = new JPanel(new GridLayout(4, 1, 20, 20));
        buttonPanel.setBorder(new EmptyBorder(50, 100, 50, 100));
        
        JButton studentRegBtn = new JButton("Student Registration");
        studentRegBtn.setFont(new Font("Arial", Font.BOLD, 16));
        studentRegBtn.addActionListener(e -> cardLayout.show(mainPanel, "STUDENT_REG"));
        
        JButton studentLoginBtn = new JButton("Student Login");
        studentLoginBtn.setFont(new Font("Arial", Font.BOLD, 16));
        studentLoginBtn.addActionListener(e -> cardLayout.show(mainPanel, "STUDENT_LOGIN"));
        
        JButton adminRegBtn = new JButton("Admin Registration");
        adminRegBtn.setFont(new Font("Arial", Font.BOLD, 16));
        adminRegBtn.addActionListener(e -> cardLayout.show(mainPanel, "ADMIN_REG"));
        
        JButton adminLoginBtn = new JButton("Admin Login");
        adminLoginBtn.setFont(new Font("Arial", Font.BOLD, 16));
        adminLoginBtn.addActionListener(e -> cardLayout.show(mainPanel, "ADMIN_LOGIN"));
        
        buttonPanel.add(studentRegBtn);
        buttonPanel.add(studentLoginBtn);
        buttonPanel.add(adminRegBtn);
        buttonPanel.add(adminLoginBtn);
        
        mainMenuPanel.add(titleLabel, BorderLayout.NORTH);
        mainMenuPanel.add(buttonPanel, BorderLayout.CENTER);
        
        mainPanel.add(mainMenuPanel, "MAIN_MENU");
    }
    
    private void createStudentRegistrationPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(new EmptyBorder(50, 50, 50, 50));
        

        JLabel titleLabel = new JLabel("Student Registration", JLabel.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titleLabel.setBorder(new EmptyBorder(0, 0, 30, 0));
        

        JPanel formPanel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        
        gbc.gridx = 0; gbc.gridy = 0;
        formPanel.add(new JLabel("Name:"), gbc);
        gbc.gridx = 1;
        studentNameField = new JTextField(20);
        formPanel.add(studentNameField, gbc);
        
        gbc.gridx = 0; gbc.gridy = 1;
        formPanel.add(new JLabel("Password:"), gbc);
        gbc.gridx = 1;
        studentPasswordField = new JPasswordField(20);
        formPanel.add(studentPasswordField, gbc);
        

        JPanel buttonPanel = new JPanel(new FlowLayout());
        JButton registerBtn = new JButton("Register");
        registerBtn.addActionListener(e -> registerStudent());
        JButton backBtn = new JButton("Back to Main Menu");
        backBtn.addActionListener(e -> cardLayout.show(mainPanel, "MAIN_MENU"));
        
        buttonPanel.add(registerBtn);
        buttonPanel.add(backBtn);
        
        panel.add(titleLabel, BorderLayout.NORTH);
        panel.add(formPanel, BorderLayout.CENTER);
        panel.add(buttonPanel, BorderLayout.SOUTH);
        
        mainPanel.add(panel, "STUDENT_REG");
    }
    
    private void createStudentLoginPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(new EmptyBorder(50, 50, 50, 50));
        
        
        JLabel titleLabel = new JLabel("Student Login", JLabel.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titleLabel.setBorder(new EmptyBorder(0, 0, 30, 0));
        
        // Form panel
        JPanel formPanel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        
        gbc.gridx = 0; gbc.gridy = 0;
        formPanel.add(new JLabel("Student ID:"), gbc);
        gbc.gridx = 1;
        studentIdField = new JTextField(20);
        formPanel.add(studentIdField, gbc);
        
        gbc.gridx = 0; gbc.gridy = 1;
        formPanel.add(new JLabel("Password:"), gbc);
        gbc.gridx = 1;
        studentLoginPasswordField = new JPasswordField(20);
        formPanel.add(studentLoginPasswordField, gbc);
        
        // Buttons
        JPanel buttonPanel = new JPanel(new FlowLayout());
        JButton loginBtn = new JButton("Login");
        loginBtn.addActionListener(e -> loginStudent());
        JButton backBtn = new JButton("Back to Main Menu");
        backBtn.addActionListener(e -> cardLayout.show(mainPanel, "MAIN_MENU"));
        
        buttonPanel.add(loginBtn);
        buttonPanel.add(backBtn);
        
        panel.add(titleLabel, BorderLayout.NORTH);
        panel.add(formPanel, BorderLayout.CENTER);
        panel.add(buttonPanel, BorderLayout.SOUTH);
        
        mainPanel.add(panel, "STUDENT_LOGIN");
    }
    
    private void createAdminRegistrationPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(new EmptyBorder(50, 50, 50, 50));
        
        // Title
        JLabel titleLabel = new JLabel("Admin Registration", JLabel.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titleLabel.setBorder(new EmptyBorder(0, 0, 30, 0));
        
        // Form panel
        JPanel formPanel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        
        gbc.gridx = 0; gbc.gridy = 0;
        formPanel.add(new JLabel("Username:"), gbc);
        gbc.gridx = 1;
        adminUsernameField = new JTextField(20);
        formPanel.add(adminUsernameField, gbc);
        
        gbc.gridx = 0; gbc.gridy = 1;
        formPanel.add(new JLabel("Full Name:"), gbc);
        gbc.gridx = 1;
        adminFullNameField = new JTextField(20);
        formPanel.add(adminFullNameField, gbc);
        
        gbc.gridx = 0; gbc.gridy = 2;
        formPanel.add(new JLabel("Password:"), gbc);
        gbc.gridx = 1;
        adminPasswordField = new JPasswordField(20);
        formPanel.add(adminPasswordField, gbc);
        
        // Buttons
        JPanel buttonPanel = new JPanel(new FlowLayout());
        JButton registerBtn = new JButton("Register");
        registerBtn.addActionListener(e -> registerAdmin());
        JButton backBtn = new JButton("Back to Main Menu");
        backBtn.addActionListener(e -> cardLayout.show(mainPanel, "MAIN_MENU"));
        
        buttonPanel.add(registerBtn);
        buttonPanel.add(backBtn);
        
        panel.add(titleLabel, BorderLayout.NORTH);
        panel.add(formPanel, BorderLayout.CENTER);
        panel.add(buttonPanel, BorderLayout.SOUTH);
        
        mainPanel.add(panel, "ADMIN_REG");
    }
    
    private void createAdminLoginPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(new EmptyBorder(50, 50, 50, 50));
        
        // Title
        JLabel titleLabel = new JLabel("Admin Login", JLabel.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titleLabel.setBorder(new EmptyBorder(0, 0, 30, 0));
        
        // Form panel
        JPanel formPanel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        
        gbc.gridx = 0; gbc.gridy = 0;
        formPanel.add(new JLabel("Username:"), gbc);
        gbc.gridx = 1;
        adminLoginUsernameField = new JTextField(20);
        formPanel.add(adminLoginUsernameField, gbc);
        
        gbc.gridx = 0; gbc.gridy = 1;
        formPanel.add(new JLabel("Password:"), gbc);
        gbc.gridx = 1;
        adminLoginPasswordField = new JPasswordField(20);
        formPanel.add(adminLoginPasswordField, gbc);
        
        // Buttons
        JPanel buttonPanel = new JPanel(new FlowLayout());
        JButton loginBtn = new JButton("Login");
        loginBtn.addActionListener(e -> loginAdmin());
        JButton backBtn = new JButton("Back to Main Menu");
        backBtn.addActionListener(e -> cardLayout.show(mainPanel, "MAIN_MENU"));
        
        buttonPanel.add(loginBtn);
        buttonPanel.add(backBtn);
        
        panel.add(titleLabel, BorderLayout.NORTH);
        panel.add(formPanel, BorderLayout.CENTER);
        panel.add(buttonPanel, BorderLayout.SOUTH);
        
        mainPanel.add(panel, "ADMIN_LOGIN");
    }
    
    private void createStudentPanel() {
        JPanel studentPanel = new JPanel(new BorderLayout());
        
        // Header
        JPanel headerPanel = new JPanel(new BorderLayout());
        JLabel welcomeLabel = new JLabel("Welcome, Student!");
        welcomeLabel.setFont(new Font("Arial", Font.BOLD, 18));
        JButton logoutBtn = new JButton("Logout");
        logoutBtn.addActionListener(e -> logout());
        headerPanel.add(welcomeLabel, BorderLayout.WEST);
        headerPanel.add(logoutBtn, BorderLayout.EAST);
        headerPanel.setBorder(new EmptyBorder(10, 10, 10, 10));
        
        // Main content
        JPanel contentPanel = new JPanel(new GridLayout(1, 2, 10, 10));
        contentPanel.setBorder(new EmptyBorder(10, 10, 10, 10));
        
        // Enhanced Menu Panel
        JPanel menuPanel = new JPanel(new BorderLayout());
        menuPanel.setBorder(BorderFactory.createTitledBorder("Menu"));
        
        // Filter Panel
        JPanel filterPanel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(2, 2, 2, 2);
        
        // Category Filter
        gbc.gridx = 0; gbc.gridy = 0;
        filterPanel.add(new JLabel("Category:"), gbc);
        gbc.gridx = 1;
        categoryFilter = new JComboBox<>();
        categoryFilter.addItem("All Categories");
        filterPanel.add(categoryFilter, gbc);
        
        // Search Field
        gbc.gridx = 0; gbc.gridy = 1;
        filterPanel.add(new JLabel("Search:"), gbc);
        gbc.gridx = 1;
        searchField = new JTextField(15);
        filterPanel.add(searchField, gbc);
        
        // Sort Options
        gbc.gridx = 0; gbc.gridy = 2;
        filterPanel.add(new JLabel("Sort by:"), gbc);
        gbc.gridx = 1;
        sortComboBox = new JComboBox<>(new String[]{"Name", "Price (Low to High)", "Price (High to Low)", "Popularity"});
        filterPanel.add(sortComboBox, gbc);
        
        // Dietary Filter
        gbc.gridx = 0; gbc.gridy = 3;
        filterPanel.add(new JLabel("Dietary:"), gbc);
        gbc.gridx = 1;
        dietaryFilter = new JComboBox<>();
        dietaryFilter.addItem("All");
        filterPanel.add(dietaryFilter, gbc);
        
        // Allergen Filter
        gbc.gridx = 0; gbc.gridy = 4;
        filterPanel.add(new JLabel("Exclude Allergen:"), gbc);
        gbc.gridx = 1;
        allergenFilter = new JComboBox<>();
        allergenFilter.addItem("None");
        filterPanel.add(allergenFilter, gbc);
        
        // Filter Buttons
        JPanel filterButtonPanel = new JPanel(new FlowLayout());
        searchButton = new JButton("Apply Filters");
        clearFiltersButton = new JButton("Clear Filters");
        
        searchButton.addActionListener(e -> applyFilters());
        clearFiltersButton.addActionListener(e -> clearFilters());
        
        filterButtonPanel.add(searchButton);
        filterButtonPanel.add(clearFiltersButton);
        
        JPanel filterContainer = new JPanel(new BorderLayout());
        filterContainer.add(filterPanel, BorderLayout.CENTER);
        filterContainer.add(filterButtonPanel, BorderLayout.SOUTH);
        filterContainer.setBorder(BorderFactory.createTitledBorder("Filters & Search"));
        
        // Menu Table
        String[] menuColumns = {"Name", "Description", "Price", "Category", "Dietary", "Allergens"};
        menuTableModel = new DefaultTableModel(menuColumns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        menuTable = new JTable(menuTableModel);
        menuTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        JScrollPane menuScrollPane = new JScrollPane(menuTable);
        
        JButton addToOrderBtn = new JButton("Add to Order");
        addToOrderBtn.addActionListener(e -> addToOrderWithCustomization());
        
        JPanel menuButtonPanel = new JPanel(new FlowLayout());
        menuButtonPanel.add(addToOrderBtn);
        
        menuPanel.add(filterContainer, BorderLayout.NORTH);
        menuPanel.add(menuScrollPane, BorderLayout.CENTER);
        menuPanel.add(menuButtonPanel, BorderLayout.SOUTH);
        
        // Enhanced Order Panel
        JPanel orderPanel = new JPanel(new BorderLayout());
        orderPanel.setBorder(BorderFactory.createTitledBorder("Current Order"));
        
        // Tabbed pane for order, history, and favorites
        JTabbedPane orderTabs = new JTabbedPane();
        
        // Current Order Tab
        JPanel currentOrderPanel = new JPanel(new BorderLayout());
        String[] orderColumns = {"Item", "Quantity", "Customizations", "Price"};
        orderTableModel = new DefaultTableModel(orderColumns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        orderTable = new JTable(orderTableModel);
        JScrollPane orderScrollPane = new JScrollPane(orderTable);
        
        totalLabel = new JLabel("Total: 0.0 EGP");
        totalLabel.setFont(new Font("Arial", Font.BOLD, 14));
        
        JPanel orderButtonPanel = new JPanel(new FlowLayout());
        JButton removeFromOrderBtn = new JButton("Remove Selected");
        removeFromOrderBtn.addActionListener(e -> removeFromOrder());
        JButton placeOrderBtn = new JButton("Place Order");
        placeOrderBtn.addActionListener(e -> placeOrder());
        JButton clearOrderBtn = new JButton("Clear Order");
        clearOrderBtn.addActionListener(e -> clearOrder());
        
        orderButtonPanel.add(removeFromOrderBtn);
        orderButtonPanel.add(placeOrderBtn);
        orderButtonPanel.add(clearOrderBtn);
        
        currentOrderPanel.add(orderScrollPane, BorderLayout.CENTER);
        currentOrderPanel.add(totalLabel, BorderLayout.NORTH);
        currentOrderPanel.add(orderButtonPanel, BorderLayout.SOUTH);
        
        // Order History Tab
        JPanel historyPanel = new JPanel(new BorderLayout());
        String[] historyColumns = {"Order ID", "Date", "Items", "Total", "Status"};
        DefaultTableModel historyTableModel = new DefaultTableModel(historyColumns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        JTable historyTable = new JTable(historyTableModel);
        JScrollPane historyScrollPane = new JScrollPane(historyTable);
        
        JButton refreshHistoryBtn = new JButton("Refresh History");
        refreshHistoryBtn.addActionListener(e -> refreshOrderHistory(historyTableModel));
        
        historyPanel.add(historyScrollPane, BorderLayout.CENTER);
        historyPanel.add(refreshHistoryBtn, BorderLayout.SOUTH);
        
        // Favorites Tab
        JPanel favoritesPanel = new JPanel(new BorderLayout());
        String[] favoritesColumns = {"Item", "Category", "Price", "Last Ordered"};
        DefaultTableModel favoritesTableModel = new DefaultTableModel(favoritesColumns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        JTable favoritesTable = new JTable(favoritesTableModel);
        JScrollPane favoritesScrollPane = new JScrollPane(favoritesTable);
        
        JButton refreshFavoritesBtn = new JButton("Refresh Favorites");
        refreshFavoritesBtn.addActionListener(e -> refreshFavorites(favoritesTableModel));
        JButton addFavoriteToOrderBtn = new JButton("Add to Order");
        addFavoriteToOrderBtn.addActionListener(e -> addFavoriteToOrder(favoritesTable));
        
        JPanel favoritesButtonPanel = new JPanel(new FlowLayout());
        favoritesButtonPanel.add(refreshFavoritesBtn);
        favoritesButtonPanel.add(addFavoriteToOrderBtn);
        
        favoritesPanel.add(favoritesScrollPane, BorderLayout.CENTER);
        favoritesPanel.add(favoritesButtonPanel, BorderLayout.SOUTH);
        
        orderTabs.addTab("Current Order", currentOrderPanel);
        orderTabs.addTab("Order History", historyPanel);
        orderTabs.addTab("Favorites", favoritesPanel);
        
        orderPanel.add(orderTabs, BorderLayout.CENTER);
        
        contentPanel.add(menuPanel);
        contentPanel.add(orderPanel);
        
        studentPanel.add(headerPanel, BorderLayout.NORTH);
        studentPanel.add(contentPanel, BorderLayout.CENTER);
        
        mainPanel.add(studentPanel, "STUDENT");
    }
    
    private void createAdminPanel() {
        JPanel adminPanel = new JPanel(new BorderLayout());
        
        // Header
        JPanel headerPanel = new JPanel(new BorderLayout());
        JLabel welcomeLabel = new JLabel("Admin Panel");
        welcomeLabel.setFont(new Font("Arial", Font.BOLD, 18));
        JButton logoutBtn = new JButton("Logout");
        logoutBtn.addActionListener(e -> logout());
        headerPanel.add(welcomeLabel, BorderLayout.WEST);
        headerPanel.add(logoutBtn, BorderLayout.EAST);
        headerPanel.setBorder(new EmptyBorder(10, 10, 10, 10));
        
        // Tabbed pane for different admin functions
        JTabbedPane tabbedPane = new JTabbedPane();
        
        // Menu Management Tab
        JPanel menuManagementPanel = new JPanel(new BorderLayout());
        
        // Menu table
        String[] menuColumns = {"Name", "Description", "Price", "Category"};
        adminMenuTableModel = new DefaultTableModel(menuColumns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        adminMenuTable = new JTable(adminMenuTableModel);
        JScrollPane adminMenuScrollPane = new JScrollPane(adminMenuTable);
        
        // Add/Edit form
        JPanel formPanel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        
        gbc.gridx = 0; gbc.gridy = 0;
        formPanel.add(new JLabel("Name:"), gbc);
        gbc.gridx = 1;
        itemNameField = new JTextField(15);
        formPanel.add(itemNameField, gbc);
        
        gbc.gridx = 0; gbc.gridy = 1;
        formPanel.add(new JLabel("Description:"), gbc);
        gbc.gridx = 1;
        itemDescField = new JTextField(15);
        formPanel.add(itemDescField, gbc);
        
        gbc.gridx = 0; gbc.gridy = 2;
        formPanel.add(new JLabel("Price:"), gbc);
        gbc.gridx = 1;
        itemPriceField = new JTextField(15);
        formPanel.add(itemPriceField, gbc);
        
        gbc.gridx = 0; gbc.gridy = 3;
        formPanel.add(new JLabel("Category:"), gbc);
        gbc.gridx = 1;
        itemCategoryField = new JTextField(15);
        formPanel.add(itemCategoryField, gbc);
        
        JPanel buttonPanel = new JPanel(new FlowLayout());
        JButton addItemBtn = new JButton("Add Item");
        addItemBtn.addActionListener(e -> addMenuItem());
        JButton editItemBtn = new JButton("Edit Selected");
        editItemBtn.addActionListener(e -> editMenuItem());
        JButton removeItemBtn = new JButton("Remove Selected");
        removeItemBtn.addActionListener(e -> removeMenuItem());
        
        buttonPanel.add(addItemBtn);
        buttonPanel.add(editItemBtn);
        buttonPanel.add(removeItemBtn);
        
        JPanel formContainer = new JPanel(new BorderLayout());
        formContainer.add(formPanel, BorderLayout.CENTER);
        formContainer.add(buttonPanel, BorderLayout.SOUTH);
        formContainer.setBorder(BorderFactory.createTitledBorder("Menu Item Management"));
        
        menuManagementPanel.add(adminMenuScrollPane, BorderLayout.CENTER);
        menuManagementPanel.add(formContainer, BorderLayout.SOUTH);
        
        // Reports Tab
        JPanel reportsPanel = new JPanel(new BorderLayout());
        JTextArea reportsArea = new JTextArea(20, 50);
        reportsArea.setEditable(false);
        JScrollPane reportsScrollPane = new JScrollPane(reportsArea);
        
        JButton generateReportsBtn = new JButton("Generate Reports");
        generateReportsBtn.addActionListener(e -> {
            String salesReport = reportManager.generateSalesReport(orderProcessor.getAllOrders());
            String loyaltyReport = reportManager.generateLoyaltyReport(
                new ArrayList<>(studentManager.getAllStudents().values()));
            reportsArea.setText(salesReport + "\n" + loyaltyReport);
        });
        
        reportsPanel.add(reportsScrollPane, BorderLayout.CENTER);
        reportsPanel.add(generateReportsBtn, BorderLayout.SOUTH);
        
        // Kitchen Management Tab
        JPanel kitchenPanel = new JPanel(new BorderLayout());
        JLabel kitchenLabel = new JLabel("Kitchen Display System", JLabel.CENTER);
        kitchenLabel.setFont(new Font("Arial", Font.BOLD, 16));
        
        JButton openKitchenBtn = new JButton("Open Kitchen Display");
        openKitchenBtn.setFont(new Font("Arial", Font.BOLD, 14));
        openKitchenBtn.addActionListener(e -> {
            kitchenDisplay.setVisible(true);
        });
        
        JPanel kitchenButtonPanel = new JPanel(new FlowLayout());
        kitchenButtonPanel.add(openKitchenBtn);
        
        kitchenPanel.add(kitchenLabel, BorderLayout.NORTH);
        kitchenPanel.add(kitchenButtonPanel, BorderLayout.CENTER);
        
        tabbedPane.addTab("Menu Management", menuManagementPanel);
        tabbedPane.addTab("Reports", reportsPanel);
        tabbedPane.addTab("Kitchen Management", kitchenPanel);
        
        adminPanel.add(headerPanel, BorderLayout.NORTH);
        adminPanel.add(tabbedPane, BorderLayout.CENTER);
        
        mainPanel.add(adminPanel, "ADMIN");
    }
    
    private void preloadData() {
        // Enhanced menu items with dietary tags, allergens, and customization options
        MenuItem burger = new MenuItem("Burger", "Beef burger with cheese", 50, "Main Course");
        burger.addDietaryTag("Halal");
        burger.addAllergen("Gluten");
        burger.addAllergen("Dairy");
        burger.addCustomizationOption("No onions");
        burger.addCustomizationOption("Extra cheese");
        burger.addCustomizationOption("Well done");
        burger.setPreparationTime(15);
        menuManager.addMenuItem(burger);
        
        MenuItem fries = new MenuItem("Fries", "Crispy fries", 20, "Snack");
        fries.addDietaryTag("Vegetarian");
        fries.addDietaryTag("Vegan");
        fries.addCustomizationOption("Extra crispy");
        fries.addCustomizationOption("With salt");
        fries.setPreparationTime(8);
        menuManager.addMenuItem(fries);
        
        MenuItem coffee = new MenuItem("Coffee", "Hot black coffee", 15, "Drink");
        coffee.addDietaryTag("Vegan");
        coffee.addCustomizationOption("Extra strong");
        coffee.addCustomizationOption("With sugar");
        coffee.addCustomizationOption("With milk");
        coffee.setPreparationTime(3);
        menuManager.addMenuItem(coffee);
        
        MenuItem pizza = new MenuItem("Pizza", "Margherita pizza", 60, "Main Course");
        pizza.addDietaryTag("Vegetarian");
        pizza.addAllergen("Gluten");
        pizza.addAllergen("Dairy");
        pizza.addCustomizationOption("Extra cheese");
        pizza.addCustomizationOption("No mushrooms");
        pizza.setPreparationTime(20);
        menuManager.addMenuItem(pizza);
        
        MenuItem salad = new MenuItem("Salad", "Fresh garden salad", 25, "Main Course");
        salad.addDietaryTag("Vegetarian");
        salad.addDietaryTag("Vegan");
        salad.addDietaryTag("Gluten-free");
        salad.addCustomizationOption("Extra dressing");
        salad.addCustomizationOption("No tomatoes");
        salad.setPreparationTime(5);
        menuManager.addMenuItem(salad);
        
        MenuItem juice = new MenuItem("Juice", "Fresh orange juice", 12, "Drink");
        juice.addDietaryTag("Vegan");
        juice.addDietaryTag("Gluten-free");
        juice.addCustomizationOption("No ice");
        juice.addCustomizationOption("Extra pulp");
        juice.setPreparationTime(2);
        menuManager.addMenuItem(juice);
        
        // Populate filter dropdowns
        populateFilterDropdowns();
        
        updateMenuDisplay();
        updateAdminMenuDisplay();
    }
    
    private void populateFilterDropdowns() {
        // Populate category filter
        for (String category : menuManager.getCategories()) {
            categoryFilter.addItem(category);
        }
        
        // Populate dietary filter
        for (String tag : menuManager.getDietaryTags()) {
            dietaryFilter.addItem(tag);
        }
        
        // Populate allergen filter
        for (String allergen : menuManager.getAllergens()) {
            allergenFilter.addItem(allergen);
        }
    }
    
    private void registerStudent() {
        String name = studentNameField.getText().trim();
        String password = new String(studentPasswordField.getPassword());
        
        if (name.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill in all fields.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        String generatedId = studentManager.registerStudent(name, password);
        JOptionPane.showMessageDialog(this, 
            "Registration successful!\nYour Student ID is: " + generatedId + 
            "\nPlease save this ID for future logins.", 
            "Registration Complete", JOptionPane.INFORMATION_MESSAGE);
        
        studentNameField.setText("");
        studentPasswordField.setText("");
    }
    
    private void loginStudent() {
        String id = studentIdField.getText().trim();
        String password = new String(studentLoginPasswordField.getPassword());
        
        currentStudent = studentManager.login(id, password);
        if (currentStudent != null) {
            currentOrder.clear();
            updateOrderDisplay();
            cardLayout.show(mainPanel, "STUDENT");
        }
    }
    
    private void registerAdmin() {
        String username = adminUsernameField.getText().trim();
        String fullName = adminFullNameField.getText().trim();
        String password = new String(adminPasswordField.getPassword());
        
        if (username.isEmpty() || fullName.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill in all fields.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        String result = adminManager.registerAdmin(username, password, fullName);
        if (result != null) {
            JOptionPane.showMessageDialog(this, 
                "Admin registration successful!\nUsername: " + username, 
                "Registration Complete", JOptionPane.INFORMATION_MESSAGE);
            adminUsernameField.setText("");
            adminFullNameField.setText("");
            adminPasswordField.setText("");
        } else {
            JOptionPane.showMessageDialog(this, "Username already exists.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void loginAdmin() {
        String username = adminLoginUsernameField.getText().trim();
        String password = new String(adminLoginPasswordField.getPassword());
        
        currentAdmin = adminManager.login(username, password);
        if (currentAdmin != null) {
            updateAdminMenuDisplay();
            cardLayout.show(mainPanel, "ADMIN");
        }
    }
    
    private void logout() {
        currentStudent = null;
        currentAdmin = null;
        currentOrder.clear();
        cardLayout.show(mainPanel, "MAIN_MENU");
    }
    
    private void updateMenuDisplay() {
        menuTableModel.setRowCount(0);
        for (MenuItem item : menuManager.getMenuItems()) {
            menuTableModel.addRow(new Object[]{
                item.getName(),
                item.getDescription(),
                item.getPrice() + " EGP",
                item.getCategory()
            });
        }
    }
    
    private void updateAdminMenuDisplay() {
        adminMenuTableModel.setRowCount(0);
        for (MenuItem item : menuManager.getMenuItems()) {
            adminMenuTableModel.addRow(new Object[]{
                item.getName(),
                item.getDescription(),
                item.getPrice() + " EGP",
                item.getCategory()
            });
        }
    }
    
    private void updateOrderDisplay() {
        orderTableModel.setRowCount(0);
        double total = 0;
        for (OrderItem orderItem : currentOrder) {
            String customizations = orderItem.getCustomizationSummary();
            orderTableModel.addRow(new Object[]{
                orderItem.getMenuItem().getName(),
                orderItem.getQuantity(),
                customizations.isEmpty() ? "None" : customizations,
                orderItem.getTotalPrice() + " EGP"
            });
            total += orderItem.getTotalPrice();
        }
        totalLabel.setText("Total: " + total + " EGP");
    }
    
    private void addToOrder() {
        int selectedRow = menuTable.getSelectedRow();
        if (selectedRow >= 0) {
            MenuItem item = menuManager.getMenuItems().get(selectedRow);
            OrderItem orderItem = new OrderItem(item, 1);
            currentOrder.add(orderItem);
            updateOrderDisplay();
        } else {
            JOptionPane.showMessageDialog(this, "Please select an item from the menu.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void removeFromOrder() {
        int selectedRow = orderTable.getSelectedRow();
        if (selectedRow >= 0) {
            currentOrder.remove(selectedRow);
            updateOrderDisplay();
        } else {
            JOptionPane.showMessageDialog(this, "Please select an item to remove.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void placeOrder() {
        if (currentOrder.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please add items to your order first.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        // Payment method selection
        String[] paymentOptions = {"Cash", "Card", "Loyalty Points"};
        int paymentChoice = JOptionPane.showOptionDialog(this,
            "Select payment method:",
            "Payment Method",
            JOptionPane.YES_NO_CANCEL_OPTION,
            JOptionPane.QUESTION_MESSAGE,
            null,
            paymentOptions,
            paymentOptions[0]);
        
        if (paymentChoice == JOptionPane.CLOSED_OPTION) return;
        
        PaymentHandler payment;
        if (paymentChoice == 0) { // Cash
            payment = new PaymentHandler(PaymentHandler.PaymentType.CASH);
        } else if (paymentChoice == 1) { // Card
            JPanel cardPanel = new JPanel(new GridLayout(3, 2, 5, 5));
            JTextField cardNumberField = new JTextField();
            JTextField cardNameField = new JTextField();
            JTextField expiryField = new JTextField();
            
            cardPanel.add(new JLabel("Card Number:"));
            cardPanel.add(cardNumberField);
            cardPanel.add(new JLabel("Card Holder:"));
            cardPanel.add(cardNameField);
            cardPanel.add(new JLabel("Expiry Date:"));
            cardPanel.add(expiryField);
            
            int result = JOptionPane.showConfirmDialog(this, cardPanel, "Card Details", JOptionPane.OK_CANCEL_OPTION);
            if (result == JOptionPane.OK_OPTION) {
                payment = new PaymentHandler(cardNumberField.getText(), cardNameField.getText(), expiryField.getText());
            } else {
                return;
            }
        } else { // Loyalty Points
            payment = new PaymentHandler(currentStudent);
        }
        
        // Convert OrderItems to MenuItems for backward compatibility
        List<MenuItem> menuItems = new ArrayList<>();
        for (OrderItem orderItem : currentOrder) {
            for (int i = 0; i < orderItem.getQuantity(); i++) {
                menuItems.add(orderItem.getMenuItem());
            }
        }
        Order order = orderProcessor.placeOrder(currentStudent, menuItems, payment);
        if (order != null) {
            // Add to order history
            orderHistory.addOrder(currentStudent.getStudentId(), order);
            
            // Add to kitchen display system
            kitchenDisplay.addOrder(order);
            
            // Update order status
            orderProcessor.updateOrderStatus(order.getOrderId(), OrderStatus.PREPARING);
            
            // Show order confirmation with estimated wait time
            int waitTime = order.getEstimatedWaitTimeMinutes();
            JOptionPane.showMessageDialog(this, 
                "Order placed successfully!\nOrder ID: " + order.getOrderId() + 
                "\nStatus: " + order.getStatus() + 
                "\nEstimated wait time: " + waitTime + " minutes", 
                "Order Confirmed", JOptionPane.INFORMATION_MESSAGE);
            
            // Start countdown timer based on actual preparation time
            new OrderTimer(order.getOrderId(), waitTime);
            
            // Increment popularity for ordered items
            for (OrderItem orderItem : currentOrder) {
                menuManager.incrementItemPopularity(orderItem.getMenuItem().getName());
            }
            
            currentOrder.clear();
            updateOrderDisplay();
        }
    }
    
    private void addMenuItem() {
        String name = itemNameField.getText().trim();
        String description = itemDescField.getText().trim();
        String priceText = itemPriceField.getText().trim();
        String category = itemCategoryField.getText().trim();
        
        if (name.isEmpty() || description.isEmpty() || priceText.isEmpty() || category.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill in all fields.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        try {
            double price = Double.parseDouble(priceText);
            menuManager.addMenuItem(new MenuItem(name, description, price, category));
            updateAdminMenuDisplay();
            updateMenuDisplay();
            
            // Clear fields
            itemNameField.setText("");
            itemDescField.setText("");
            itemPriceField.setText("");
            itemCategoryField.setText("");
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Please enter a valid price.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void editMenuItem() {
        int selectedRow = adminMenuTable.getSelectedRow();
        if (selectedRow < 0) {
            JOptionPane.showMessageDialog(this, "Please select an item to edit.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        MenuItem oldItem = menuManager.getMenuItems().get(selectedRow);
        itemNameField.setText(oldItem.getName());
        itemDescField.setText(oldItem.getDescription());
        itemPriceField.setText(String.valueOf(oldItem.getPrice()));
        itemCategoryField.setText(oldItem.getCategory());
        
        // Remove old item and add new one
        menuManager.removeMenuItem(oldItem.getName());
        addMenuItem();
    }
    
    private void removeMenuItem() {
        int selectedRow = adminMenuTable.getSelectedRow();
        if (selectedRow >= 0) {
            MenuItem item = menuManager.getMenuItems().get(selectedRow);
            int confirm = JOptionPane.showConfirmDialog(this, 
                "Are you sure you want to remove " + item.getName() + "?", 
                "Confirm Removal", JOptionPane.YES_NO_OPTION);
            
            if (confirm == JOptionPane.YES_OPTION) {
                menuManager.removeMenuItem(item.getName());
                updateAdminMenuDisplay();
                updateMenuDisplay();
            }
        } else {
            JOptionPane.showMessageDialog(this, "Please select an item to remove.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    // Enhanced filtering and search methods
    private void applyFilters() {
        List<MenuItem> filteredItems = new ArrayList<>(menuManager.getMenuItems());
        
        // Category filter
        String selectedCategory = (String) categoryFilter.getSelectedItem();
        if (selectedCategory != null && !selectedCategory.equals("All Categories")) {
            filteredItems = filteredItems.stream()
                    .filter(item -> item.getCategory().equals(selectedCategory))
                    .collect(Collectors.toList());
        }
        
        // Search filter
        String searchTerm = searchField.getText().trim();
        if (!searchTerm.isEmpty()) {
            filteredItems = filteredItems.stream()
                    .filter(item -> item.getName().toLowerCase().contains(searchTerm.toLowerCase()) ||
                                   item.getDescription().toLowerCase().contains(searchTerm.toLowerCase()))
                    .collect(Collectors.toList());
        }
        
        // Dietary filter
        String selectedDietary = (String) dietaryFilter.getSelectedItem();
        if (selectedDietary != null && !selectedDietary.equals("All")) {
            filteredItems = filteredItems.stream()
                    .filter(item -> item.hasDietaryTag(selectedDietary))
                    .collect(Collectors.toList());
        }
        
        // Allergen filter
        String selectedAllergen = (String) allergenFilter.getSelectedItem();
        if (selectedAllergen != null && !selectedAllergen.equals("None")) {
            filteredItems = filteredItems.stream()
                    .filter(item -> !item.hasAllergen(selectedAllergen))
                    .collect(Collectors.toList());
        }
        
        // Sort
        String sortBy = (String) sortComboBox.getSelectedItem();
        if (sortBy != null) {
            switch (sortBy) {
                case "Name":
                    filteredItems = filteredItems.stream()
                            .sorted((a, b) -> a.getName().compareToIgnoreCase(b.getName()))
                            .collect(Collectors.toList());
                    break;
                case "Price (Low to High)":
                    filteredItems = filteredItems.stream()
                            .sorted((a, b) -> Double.compare(a.getPrice(), b.getPrice()))
                            .collect(Collectors.toList());
                    break;
                case "Price (High to Low)":
                    filteredItems = filteredItems.stream()
                            .sorted((a, b) -> Double.compare(b.getPrice(), a.getPrice()))
                            .collect(Collectors.toList());
                    break;
                case "Popularity":
                    filteredItems = filteredItems.stream()
                            .sorted((a, b) -> Integer.compare(b.getPopularity(), a.getPopularity()))
                            .collect(Collectors.toList());
                    break;
            }
        }
        
        updateMenuDisplay(filteredItems);
    }
    
    private void clearFilters() {
        categoryFilter.setSelectedItem("All Categories");
        searchField.setText("");
        sortComboBox.setSelectedItem("Name");
        dietaryFilter.setSelectedItem("All");
        allergenFilter.setSelectedItem("None");
        updateMenuDisplay();
    }
    
    private void addToOrderWithCustomization() {
        int selectedRow = menuTable.getSelectedRow();
        if (selectedRow >= 0) {
            MenuItem item = menuManager.getMenuItems().get(selectedRow);
            
            // Create customization dialog
            JDialog dialog = new JDialog(this, "Customize Order", true);
            dialog.setLayout(new BorderLayout());
            dialog.setSize(400, 300);
            dialog.setLocationRelativeTo(this);
            
            JPanel mainPanel = new JPanel(new BorderLayout());
            mainPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
            
            // Item info
            JLabel itemLabel = new JLabel("Item: " + item.getName() + " - " + item.getPrice() + " EGP");
            itemLabel.setFont(new Font("Arial", Font.BOLD, 14));
            
            // Quantity
            JPanel quantityPanel = new JPanel(new FlowLayout());
            quantityPanel.add(new JLabel("Quantity:"));
            JSpinner quantitySpinner = new JSpinner(new SpinnerNumberModel(1, 1, 10, 1));
            quantityPanel.add(quantitySpinner);
            
            // Customizations
            JPanel customPanel = new JPanel(new BorderLayout());
            customPanel.setBorder(BorderFactory.createTitledBorder("Customizations"));
            
            JCheckBox[] customizationBoxes = new JCheckBox[item.getCustomizationOptions().size()];
            for (int i = 0; i < item.getCustomizationOptions().size(); i++) {
                customizationBoxes[i] = new JCheckBox(item.getCustomizationOptions().get(i));
                customPanel.add(customizationBoxes[i], BorderLayout.NORTH);
            }
            
            // Special instructions
            JPanel specialPanel = new JPanel(new BorderLayout());
            specialPanel.setBorder(BorderFactory.createTitledBorder("Special Instructions"));
            JTextArea specialInstructions = new JTextArea(3, 20);
            specialInstructions.setLineWrap(true);
            specialPanel.add(new JScrollPane(specialInstructions), BorderLayout.CENTER);
            
            // Buttons
            JPanel buttonPanel = new JPanel(new FlowLayout());
            JButton addBtn = new JButton("Add to Order");
            JButton cancelBtn = new JButton("Cancel");
            
            addBtn.addActionListener(e -> {
                int quantity = (Integer) quantitySpinner.getValue();
                List<String> customizations = new ArrayList<>();
                for (JCheckBox box : customizationBoxes) {
                    if (box.isSelected()) {
                        customizations.add(box.getText());
                    }
                }
                String special = specialInstructions.getText().trim();
                
                OrderItem orderItem = new OrderItem(item, quantity, customizations, special);
                currentOrder.add(orderItem);
                updateOrderDisplay();
                dialog.dispose();
            });
            
            cancelBtn.addActionListener(e -> dialog.dispose());
            
            buttonPanel.add(addBtn);
            buttonPanel.add(cancelBtn);
            
            mainPanel.add(itemLabel, BorderLayout.NORTH);
            mainPanel.add(quantityPanel, BorderLayout.CENTER);
            mainPanel.add(customPanel, BorderLayout.CENTER);
            mainPanel.add(specialPanel, BorderLayout.CENTER);
            mainPanel.add(buttonPanel, BorderLayout.SOUTH);
            
            dialog.add(mainPanel);
            dialog.setVisible(true);
        } else {
            JOptionPane.showMessageDialog(this, "Please select an item from the menu.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void clearOrder() {
        currentOrder.clear();
        updateOrderDisplay();
    }
    
    private void refreshOrderHistory(DefaultTableModel historyTableModel) {
        if (currentStudent != null) {
            historyTableModel.setRowCount(0);
            List<Order> orders = orderHistory.getStudentOrderHistory(currentStudent.getStudentId());
            
            for (Order order : orders) {
                historyTableModel.addRow(new Object[]{
                    order.getOrderId(),
                    order.getOrderTime().toString(),
                    order.getItems().size() + " items",
                    order.getTotalAmount() + " EGP",
                    order.getStatus()
                });
            }
        }
    }
    
    private void refreshFavorites(DefaultTableModel favoritesTableModel) {
        if (currentStudent != null) {
            favoritesTableModel.setRowCount(0);
            List<MenuItem> favorites = orderHistory.getFavoriteItems(currentStudent.getStudentId());
            
            for (MenuItem item : favorites) {
                favoritesTableModel.addRow(new Object[]{
                    item.getName(),
                    item.getCategory(),
                    item.getPrice() + " EGP",
                    "Recently"
                });
            }
        }
    }
    
    private void addFavoriteToOrder(JTable favoritesTable) {
        int selectedRow = favoritesTable.getSelectedRow();
        if (selectedRow >= 0) {
            // This would need to be implemented based on how favorites are stored
            JOptionPane.showMessageDialog(this, "Adding favorite to order...", "Info", JOptionPane.INFORMATION_MESSAGE);
        } else {
            JOptionPane.showMessageDialog(this, "Please select a favorite item.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void updateMenuDisplay(List<MenuItem> items) {
        menuTableModel.setRowCount(0);
        for (MenuItem item : items) {
            String dietaryTags = String.join(", ", item.getDietaryTags());
            String allergens = String.join(", ", item.getAllergens());
            
            menuTableModel.addRow(new Object[]{
                item.getName(),
                item.getDescription(),
                item.getPrice() + " EGP",
                item.getCategory(),
                dietaryTags.isEmpty() ? "None" : dietaryTags,
                allergens.isEmpty() ? "None" : allergens
            });
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new Main().setVisible(true);
        });
    }
}
