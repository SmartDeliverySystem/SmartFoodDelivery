package org.example;

import domain.Menu;
import domain.Restaurant;
import repository.MenuRepository;
import repository.RestaurantRepository;
import repository.UserRepository;
import service.AuthService;
import service.MenuService;
import service.RestaurantService;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.geom.RoundRectangle2D;
import java.util.List;

public class AppWindow extends JFrame {

    // Backend Services
    private final AuthService authService;
    private final RestaurantService restaurantService;
    private final MenuService menuService;

    // UI Components
    private JTextField emailField;
    private JPasswordField passwordField;
    private DefaultListModel<Restaurant> restaurantListModel;
    private DefaultListModel<Menu> menuListModel;
    private JPanel mainContentPanel;
    private CardLayout cardLayout;

    public AppWindow() {
        // 1. Layered Architecture Services Setup
        UserRepository userRepo = new UserRepository();
        RestaurantRepository restRepo = new RestaurantRepository();
        MenuRepository menuRepo = new MenuRepository();

        this.authService = new AuthService(userRepo);
        this.restaurantService = new RestaurantService(restRepo);
        this.menuService = new MenuService(menuRepo);

        // 2. Window Settings
        setTitle("Smart Food Delivery Management System - Dashboard");
        setSize(850, 580);
        setMinimumSize(new Dimension(800, 520));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        cardLayout = new CardLayout();
        mainContentPanel = new JPanel(cardLayout);

        // Screens
        mainContentPanel.add(createLoginPanel(), "LOGIN");
        mainContentPanel.add(createDashboardPanel(), "DASHBOARD");

        add(mainContentPanel);
    }

    // ==========================================
    // 🔑 1. LOGIN PANEL DESIGN
    // ==========================================
    private JPanel createLoginPanel() {
        JPanel outerPanel = new JPanel(new GridBagLayout());
        outerPanel.setBackground(new Color(241, 245, 249)); // Soft Modern Slate

        // White Floating Card
        RoundedPanel cardPanel = new RoundedPanel(20, Color.WHITE);
        cardPanel.setLayout(new BoxLayout(cardPanel, BoxLayout.Y_AXIS));
        cardPanel.setBorder(new EmptyBorder(35, 40, 35, 40));
        cardPanel.setPreferredSize(new Dimension(380, 420));

        // Header Title
        JLabel titleLabel = new JLabel("Smart Food Delivery");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 22));
        titleLabel.setForeground(new Color(30, 41, 59));
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel subtitleLabel = new JLabel("Sign in to your account");
        subtitleLabel.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        subtitleLabel.setForeground(new Color(100, 116, 139));
        subtitleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Input Fields
        JLabel emailLabel = createFieldLabel("Email Address");
        emailField = createStyledTextField("customer@delivery.com");

        JLabel passLabel = createFieldLabel("Password");
        passwordField = createStyledPasswordField();

        // Login Button
        JButton loginButton = createStyledButton("Sign In");
        loginButton.addActionListener(e -> handleLogin());

        // Assembly
        cardPanel.add(titleLabel);
        cardPanel.add(Box.createRigidArea(new Dimension(0, 4)));
        cardPanel.add(subtitleLabel);
        cardPanel.add(Box.createRigidArea(new Dimension(0, 25)));

        cardPanel.add(emailLabel);
        cardPanel.add(Box.createRigidArea(new Dimension(0, 6)));
        cardPanel.add(emailField);
        cardPanel.add(Box.createRigidArea(new Dimension(0, 15)));

        cardPanel.add(passLabel);
        cardPanel.add(Box.createRigidArea(new Dimension(0, 6)));
        cardPanel.add(passwordField);
        cardPanel.add(Box.createRigidArea(new Dimension(0, 25)));

        cardPanel.add(loginButton);

        outerPanel.add(cardPanel);
        return outerPanel;
    }

    // ==========================================
    // 📊 2. DASHBOARD PANEL DESIGN
    // ==========================================
    private JPanel createDashboardPanel() {
        JPanel dashboard = new JPanel(new BorderLayout(0, 0));
        dashboard.setBackground(new Color(248, 250, 252));

        // Top Header Navigation Bar
        JPanel topBar = new JPanel(new BorderLayout());
        topBar.setBackground(Color.WHITE);
        topBar.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(0, 0, 1, 0, new Color(226, 232, 240)),
                new EmptyBorder(15, 25, 15, 25)
        ));

        JLabel brandLabel = new JLabel("🍔 FoodDelivery System");
        brandLabel.setFont(new Font("Segoe UI", Font.BOLD, 18));
        brandLabel.setForeground(new Color(15, 23, 42));

        JButton logoutBtn = new JButton("Logout");
        logoutBtn.setFont(new Font("Segoe UI", Font.BOLD, 12));
        logoutBtn.setFocusPainted(false);
        logoutBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        logoutBtn.addActionListener(e -> cardLayout.show(mainContentPanel, "LOGIN"));

        topBar.add(brandLabel, BorderLayout.WEST);
        topBar.add(logoutBtn, BorderLayout.EAST);

        // Center Content (Split view for Restaurants & Menu)
        JPanel contentGrid = new JPanel(new GridLayout(1, 2, 20, 0));
        contentGrid.setBackground(new Color(248, 250, 252));
        contentGrid.setBorder(new EmptyBorder(20, 25, 20, 25));

        // Column 1: Restaurants List Card
        restaurantListModel = new DefaultListModel<>();
        JList<Restaurant> restaurantJList = new JList<>(restaurantListModel);
        restaurantJList.setCellRenderer(new RestaurantCellRenderer());
        restaurantJList.setBackground(new Color(248, 250, 252));
        JScrollPane restScroll = new JScrollPane(restaurantJList);
        restScroll.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(new Color(226, 232, 240)),
                " Open Restaurants (Sprint 1.2) ",
                0, 0,
                new Font("Segoe UI", Font.BOLD, 13),
                new Color(71, 85, 105)
        ));

        // Column 2: Menu Items List Card
        menuListModel = new DefaultListModel<>();
        JList<Menu> menuJList = new JList<>(menuListModel);
        menuJList.setCellRenderer(new MenuCellRenderer());
        menuJList.setBackground(new Color(248, 250, 252));
        JScrollPane menuScroll = new JScrollPane(menuJList);
        menuScroll.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(new Color(226, 232, 240)),
                " Available Menu Items (Sprint 1.3) ",
                0, 0,
                new Font("Segoe UI", Font.BOLD, 13),
                new Color(71, 85, 105)
        ));

        contentGrid.add(restScroll);
        contentGrid.add(menuScroll);

        dashboard.add(topBar, BorderLayout.NORTH);
        dashboard.add(contentGrid, BorderLayout.CENTER);

        return dashboard;
    }

    // ==========================================
    // ⚡ LOGIC & BACKEND INTEGRATION
    // ==========================================
    private void handleLogin() {
        String email = emailField.getText().trim();
        String password = new String(passwordField.getPassword());

        // Step 1: Execute Login via AuthService (US1.1)
        boolean loginSuccess = authService.login(email, password);

        if (loginSuccess) {
            // Step 2: Fetch Open Restaurants via RestaurantService (US1.2)
            restaurantListModel.clear();
            List<Restaurant> openRestaurants = restaurantService.getOpenRestaurants();
            for (Restaurant r : openRestaurants) {
                restaurantListModel.addElement(r);
            }

            // Step 3: Fetch Available Menu Items via MenuService (US1.3)
            menuListModel.clear();
            List<Menu> availableItems = menuService.getAvailableMenuItems();
            for (Menu item : availableItems) {
                menuListModel.addElement(item);
            }

            // Switch to Dashboard
            cardLayout.show(mainContentPanel, "DASHBOARD");
        } else {
            JOptionPane.showMessageDialog(
                    this,
                    "Invalid email or password. Please try again.",
                    "Authentication Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    // ==========================================
    // 🎨 UI HELPERS & CUSTOM COMPONENTS
    // ==========================================

    private JLabel createFieldLabel(String text) {
        JLabel label = new JLabel(text);
        label.setFont(new Font("Segoe UI", Font.BOLD, 12));
        label.setForeground(new Color(51, 65, 85));
        label.setAlignmentX(Component.CENTER_ALIGNMENT);
        return label;
    }

    private JTextField createStyledTextField(String placeholder) {
        JTextField tf = new JTextField(placeholder);
        tf.setMaximumSize(new Dimension(Integer.MAX_VALUE, 38));
        tf.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        tf.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(203, 213, 225), 1),
                new EmptyBorder(6, 10, 6, 10)
        ));
        return tf;
    }

    private JPasswordField createStyledPasswordField() {
        JPasswordField pf = new JPasswordField();
        pf.setMaximumSize(new Dimension(Integer.MAX_VALUE, 38));
        pf.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        pf.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(203, 213, 225), 1),
                new EmptyBorder(6, 10, 6, 10)
        ));
        return pf;
    }

    private JButton createStyledButton(String text) {
        JButton button = new JButton(text);
        button.setMaximumSize(new Dimension(Integer.MAX_VALUE, 40));
        button.setFont(new Font("Segoe UI", Font.BOLD, 14));
        button.setForeground(Color.WHITE);
        button.setBackground(new Color(37, 99, 235)); // Modern Blue
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));

        // Hover Effect
        button.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) {
                button.setBackground(new Color(29, 78, 216));
            }
            public void mouseExited(MouseEvent e) {
                button.setBackground(new Color(37, 99, 235));
            }
        });
        return button;
    }

    // Custom Panel for Rounded Corners
    static class RoundedPanel extends JPanel {
        private final int cornerRadius;
        private final Color backgroundColor;

        public RoundedPanel(int radius, Color bgColor) {
            this.cornerRadius = radius;
            this.backgroundColor = bgColor;
            setOpaque(false);
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2 = (Graphics2D) g;
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(backgroundColor);
            g2.fill(new RoundRectangle2D.Double(0, 0, getWidth(), getHeight(), cornerRadius, cornerRadius));
        }
    }

    // Custom Card Renderer for Restaurant Items
    static class RestaurantCellRenderer extends JPanel implements ListCellRenderer<Restaurant> {
        private final JLabel nameLabel = new JLabel();
        private final JLabel statusBadge = new JLabel(" OPEN ");

        public RestaurantCellRenderer() {
            setLayout(new BorderLayout());
            setBorder(new EmptyBorder(8, 12, 8, 12));
            setBackground(Color.WHITE);

            nameLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
            nameLabel.setForeground(new Color(30, 41, 59));

            statusBadge.setFont(new Font("Segoe UI", Font.BOLD, 11));
            statusBadge.setForeground(new Color(22, 101, 52));
            statusBadge.setOpaque(true);
            statusBadge.setBackground(new Color(220, 252, 231)); // Soft Green Pill
            statusBadge.setBorder(new EmptyBorder(3, 8, 3, 8));

            add(nameLabel, BorderLayout.WEST);
            add(statusBadge, BorderLayout.EAST);
        }

        @Override
        public Component getListCellRendererComponent(JList<? extends Restaurant> list, Restaurant value, int index, boolean isSelected, boolean cellHasFocus) {
            nameLabel.setText("🏢 " + value.getName());
            return this;
        }
    }

    // Custom Card Renderer for Menu Items
    static class MenuCellRenderer extends JPanel implements ListCellRenderer<Menu> {
        private final JLabel nameLabel = new JLabel();
        private final JLabel priceLabel = new JLabel();

        public MenuCellRenderer() {
            setLayout(new BorderLayout());
            setBorder(new EmptyBorder(8, 12, 8, 12));
            setBackground(Color.WHITE);

            nameLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
            nameLabel.setForeground(new Color(30, 41, 59));

            priceLabel.setFont(new Font("Segoe UI", Font.BOLD, 13));
            priceLabel.setForeground(new Color(37, 99, 235)); // Modern Blue Price

            add(nameLabel, BorderLayout.WEST);
            add(priceLabel, BorderLayout.EAST);
        }

        @Override
        public Component getListCellRendererComponent(JList<? extends Menu> list, Menu value, int index, boolean isSelected, boolean cellHasFocus) {
            nameLabel.setText("🍕 " + value.getName());
            priceLabel.setText(String.format("$%.2f", value.getPrice()));
            return this;
        }
    }

    // Main Launcher
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            AppWindow window = new AppWindow();
            window.setVisible(true);
        });
    }
}