
import java.awt.*;
import java.util.*;
import java.util.regex.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class GrievancePortalApp {

    // Store grievances globally
    static ArrayList<Grievance> grievances = new ArrayList<>();
    static int grievanceCounter = 1001;

    // Store registered users
    static HashMap<String, UserAccount> registeredUsers = new HashMap<>();

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new WelcomePage());
    }
}

// User Account data model
class UserAccount {

    String username;
    String email;
    String password;

    public UserAccount(String username, String email, String password) {
        this.username = username;
        this.email = email;
        this.password = password;
    }
}

// Grievance data model
class Grievance {

    int id;
    String username;
    String category;
    String description;
    String status;
    String date;

    public Grievance(int id, String username, String category, String description, String status, String date) {
        this.id = id;
        this.username = username;
        this.category = category;
        this.description = description;
        this.status = status;
        this.date = date;
    }
}

class WelcomePage extends JFrame {

    public WelcomePage() {

        setTitle("Grievance Redressal Portal");
        setSize(500, 450);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // Header Panel
        JPanel headerPanel = new JPanel();
        headerPanel.setBackground(new Color(41, 128, 185));
        headerPanel.setPreferredSize(new Dimension(500, 80));
        JLabel title = new JLabel("🎯 Grievance Redressal Portal", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 26));
        title.setForeground(Color.WHITE);
        headerPanel.add(title);

        // Center Panel
        JPanel centerPanel = new JPanel();
        centerPanel.setLayout(new GridLayout(5, 1, 10, 15));
        centerPanel.setBorder(BorderFactory.createEmptyBorder(40, 60, 40, 60));
        centerPanel.setBackground(Color.WHITE);

        JLabel welcomeLabel = new JLabel("Welcome! Please select an option:", SwingConstants.CENTER);
        welcomeLabel.setFont(new Font("Arial", Font.PLAIN, 14));

        JButton loginBtn = new JButton("🔐 Login");
        JButton registerBtn = new JButton("📝 Create Account");
        JButton helpBtn = new JButton("❓ Help & Support");
        JButton exitBtn = new JButton("🚪 Exit");

        // Style buttons
        styleButton(loginBtn, new Color(52, 152, 219));
        styleButton(registerBtn, new Color(46, 204, 113));
        styleButton(helpBtn, new Color(241, 196, 15));
        styleButton(exitBtn, new Color(231, 76, 60));

        centerPanel.add(welcomeLabel);
        centerPanel.add(loginBtn);
        centerPanel.add(registerBtn);
        centerPanel.add(helpBtn);
        centerPanel.add(exitBtn);

        add(headerPanel, BorderLayout.NORTH);
        add(centerPanel, BorderLayout.CENTER);

        loginBtn.addActionListener(e -> {
            dispose();
            new LoginPage();
        });

        registerBtn.addActionListener(e -> {
            dispose();
            new RegisterPage();
        });

        helpBtn.addActionListener(e -> {
            new HelpSupportPage();
        });

        exitBtn.addActionListener(e -> System.exit(0));

        setVisible(true);
    }

    private void styleButton(JButton btn, Color color) {
        btn.setFont(new Font("Arial", Font.BOLD, 14));
        btn.setBackground(color);
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
    }
}

class LoginPage extends JFrame {

    public LoginPage() {

        setTitle("Login - Grievance Portal");
        setSize(450, 450);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // Header
        JPanel headerPanel = new JPanel();
        headerPanel.setBackground(new Color(52, 152, 219));
        headerPanel.setPreferredSize(new Dimension(450, 60));
        JLabel headerLabel = new JLabel("🔐 Login", SwingConstants.CENTER);
        headerLabel.setFont(new Font("Arial", Font.BOLD, 24));
        headerLabel.setForeground(Color.WHITE);
        headerPanel.add(headerLabel);

        // Form Panel
        JPanel formPanel = new JPanel();
        formPanel.setLayout(new GridLayout(7, 1, 10, 10));
        formPanel.setBorder(BorderFactory.createEmptyBorder(30, 50, 30, 50));
        formPanel.setBackground(Color.WHITE);

        JLabel userLabel = new JLabel("Username:");
        userLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        JTextField user = new JTextField();
        user.setFont(new Font("Arial", Font.PLAIN, 14));

        JLabel passLabel = new JLabel("Password:");
        passLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        JPasswordField pass = new JPasswordField();
        pass.setFont(new Font("Arial", Font.PLAIN, 14));

        JLabel roleLabel = new JLabel("Login As:");
        roleLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        String[] roles = {"User", "Admin"};
        JComboBox<String> roleCombo = new JComboBox<>(roles);
        roleCombo.setFont(new Font("Arial", Font.PLAIN, 14));

        JButton loginBtn = new JButton("Login");
        loginBtn.setFont(new Font("Arial", Font.BOLD, 14));
        loginBtn.setBackground(new Color(46, 204, 113));
        loginBtn.setForeground(Color.WHITE);
        loginBtn.setFocusPainted(false);

        JButton backBtn = new JButton("Back");
        backBtn.setFont(new Font("Arial", Font.PLAIN, 12));
        backBtn.setBackground(new Color(149, 165, 166));
        backBtn.setForeground(Color.WHITE);
        backBtn.setFocusPainted(false);

        formPanel.add(userLabel);
        formPanel.add(user);
        formPanel.add(passLabel);
        formPanel.add(pass);
        formPanel.add(roleLabel);
        formPanel.add(roleCombo);
        formPanel.add(loginBtn);

        // Bottom Panel
        JPanel bottomPanel = new JPanel();
        bottomPanel.setBackground(Color.WHITE);
        bottomPanel.add(backBtn);

        add(headerPanel, BorderLayout.NORTH);
        add(formPanel, BorderLayout.CENTER);
        add(bottomPanel, BorderLayout.SOUTH);

        loginBtn.addActionListener(e -> {
            String username = user.getText().trim();
            String password = new String(pass.getPassword());
            String role = (String) roleCombo.getSelectedItem();

            // Input Validation
            if (username.isEmpty() || password.isEmpty()) {
                JOptionPane.showMessageDialog(this, "❌ Please fill all fields!", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            if (username.length() < 3) {
                JOptionPane.showMessageDialog(this, "❌ Username must be at least 3 characters!", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            // Admin credentials check
            if (role.equals("Admin")) {
                if (username.equals("admin") && password.equals("admin123")) {
                    JOptionPane.showMessageDialog(this,
                            "✅ Admin Login Successful!\n\n"
                            + "Welcome, Administrator!\n"
                            + "Role: System Admin\n"
                            + "Access Level: Full",
                            "Success", JOptionPane.INFORMATION_MESSAGE);
                    dispose();
                    new AdminDashboard();
                } else {
                    JOptionPane.showMessageDialog(this,
                            "❌ Invalid Admin Credentials!\n\n"
                            + "Please check your username and password.\n"
                            + "Contact system administrator if issue persists.",
                            "Login Failed", JOptionPane.ERROR_MESSAGE);
                }
            } else {
                // User login validation - Check if account exists
                if (!GrievancePortalApp.registeredUsers.containsKey(username)) {
                    JOptionPane.showMessageDialog(this,
                            "❌ Login Failed!\n\n"
                            + "Account not found for username: " + username + "\n\n"
                            + "Please create an account first.\n"
                            + "Click 'Create Account' to register.",
                            "Account Not Found", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                // Verify password
                UserAccount userAccount = GrievancePortalApp.registeredUsers.get(username);
                if (!userAccount.password.equals(password)) {
                    JOptionPane.showMessageDialog(this,
                            "❌ Login Failed!\n\n"
                            + "Incorrect password for user: " + username + "\n\n"
                            + "Please check your password and try again.",
                            "Invalid Credentials", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                // Successful login
                JOptionPane.showMessageDialog(this,
                        "✅ Login Successful!\n\n"
                        + "Welcome back, " + username + "!\n"
                        + "Email: " + userAccount.email + "\n"
                        + "Role: User\n"
                        + "Access Level: Standard",
                        "Success", JOptionPane.INFORMATION_MESSAGE);
                dispose();
                new Dashboard(username);
            }
        });

        backBtn.addActionListener(e -> {
            dispose();
            new WelcomePage();
        });

        setVisible(true);
    }
}

// -----------------------------------------------------
// REGISTER PAGE
// -----------------------------------------------------
class RegisterPage extends JFrame {

    public RegisterPage() {

        setTitle("Create Account");
        setSize(450, 550);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // Header
        JPanel headerPanel = new JPanel();
        headerPanel.setBackground(new Color(46, 204, 113));
        headerPanel.setPreferredSize(new Dimension(450, 60));
        JLabel headerLabel = new JLabel("📝 Create Account", SwingConstants.CENTER);
        headerLabel.setFont(new Font("Arial", Font.BOLD, 24));
        headerLabel.setForeground(Color.WHITE);
        headerPanel.add(headerLabel);

        // Form Panel
        JPanel formPanel = new JPanel();
        formPanel.setLayout(new GridLayout(9, 1, 10, 8));
        formPanel.setBorder(BorderFactory.createEmptyBorder(30, 50, 30, 50));
        formPanel.setBackground(Color.WHITE);

        JLabel userLabel = new JLabel("Username:");
        userLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        JTextField username = new JTextField();
        username.setFont(new Font("Arial", Font.PLAIN, 14));

        JLabel emailLabel = new JLabel("Email Address:");
        emailLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        JTextField email = new JTextField();
        email.setFont(new Font("Arial", Font.PLAIN, 14));

        JLabel passLabel = new JLabel("Password:");
        passLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        JPasswordField pass = new JPasswordField();
        pass.setFont(new Font("Arial", Font.PLAIN, 14));

        JLabel confirmLabel = new JLabel("Confirm Password:");
        confirmLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        JPasswordField confirmPass = new JPasswordField();
        confirmPass.setFont(new Font("Arial", Font.PLAIN, 14));

        JButton registerBtn = new JButton("Create Account");
        registerBtn.setFont(new Font("Arial", Font.BOLD, 14));
        registerBtn.setBackground(new Color(46, 204, 113));
        registerBtn.setForeground(Color.WHITE);
        registerBtn.setFocusPainted(false);

        formPanel.add(userLabel);
        formPanel.add(username);
        formPanel.add(emailLabel);
        formPanel.add(email);
        formPanel.add(passLabel);
        formPanel.add(pass);
        formPanel.add(confirmLabel);
        formPanel.add(confirmPass);
        formPanel.add(registerBtn);

        // Bottom Panel
        JPanel bottomPanel = new JPanel();
        bottomPanel.setBackground(Color.WHITE);
        JButton backBtn = new JButton("Back to Login");
        backBtn.setFont(new Font("Arial", Font.PLAIN, 12));
        backBtn.setBackground(new Color(149, 165, 166));
        backBtn.setForeground(Color.WHITE);
        backBtn.setFocusPainted(false);
        bottomPanel.add(backBtn);

        add(headerPanel, BorderLayout.NORTH);
        add(formPanel, BorderLayout.CENTER);
        add(bottomPanel, BorderLayout.SOUTH);

        registerBtn.addActionListener(e -> {
            String u = username.getText().trim();
            String em = email.getText().trim();
            String p = new String(pass.getPassword());
            String cp = new String(confirmPass.getPassword());

            // Advanced Validation
            if (u.isEmpty() || em.isEmpty() || p.isEmpty()) {
                JOptionPane.showMessageDialog(this, "❌ Please fill all fields!", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            if (u.length() < 3) {
                JOptionPane.showMessageDialog(this, "❌ Username must be at least 3 characters long!", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            // Check if username already exists
            if (GrievancePortalApp.registeredUsers.containsKey(u)) {
                JOptionPane.showMessageDialog(this,
                        "❌ Username Already Exists!\n\n"
                        + "The username '" + u + "' is already taken.\n"
                        + "Please choose a different username.",
                        "Registration Failed", JOptionPane.ERROR_MESSAGE);
                return;
            }

            // Validate Gmail format
            if (!em.toLowerCase().endsWith("@gmail.com")) {
                JOptionPane.showMessageDialog(this,
                        "❌ Invalid Gmail Address!\n\n"
                        + "Please enter a valid Gmail address.\n"
                        + "Email must end with @gmail.com\n\n"
                        + "Example: yourname@gmail.com",
                        "Email Validation Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            // Advanced Gmail validation
            String emailRegex = "^[a-zA-Z0-9][a-zA-Z0-9._-]*@gmail\\.com$";
            Pattern pattern = Pattern.compile(emailRegex);
            Matcher matcher = pattern.matcher(em);

            if (!matcher.matches()) {
                JOptionPane.showMessageDialog(this,
                        "❌ Invalid Email Format!\n\n"
                        + "Gmail address format is incorrect.\n\n"
                        + "Requirements:\n"
                        + "• Must start with a letter or number\n"
                        + "• Can contain letters, numbers, dots, underscores, or hyphens\n"
                        + "• Must end with @gmail.com\n\n"
                        + "Example: john.doe123@gmail.com",
                        "Email Validation Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            // Check if email is already registered
            for (UserAccount user : GrievancePortalApp.registeredUsers.values()) {
                if (user.email.equalsIgnoreCase(em)) {
                    JOptionPane.showMessageDialog(this,
                            "❌ Email Already Registered!\n\n"
                            + "This Gmail address is already associated with another account.\n"
                            + "Please use a different email or login with existing account.",
                            "Registration Failed", JOptionPane.ERROR_MESSAGE);
                    return;
                }
            }

            if (p.length() < 6) {
                JOptionPane.showMessageDialog(this, "❌ Password must be at least 6 characters long!", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            if (!p.equals(cp)) {
                JOptionPane.showMessageDialog(this, "❌ Passwords do not match!", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            // Generate OTP for verification
            String generatedOTP = String.format("%06d", new Random().nextInt(999999));

            // Show OTP to user (simulating email send)
            JOptionPane.showMessageDialog(this,
                    "📧 Verification Code Sent!\n\n"
                    + "A 6-digit verification code has been sent to:\n"
                    + em + "\n\n"
                    + "═══════════════════════\n"
                    + "Your OTP: " + generatedOTP + "\n"
                    + "═══════════════════════\n\n"
                    + "(In real application, this will be sent via email)",
                    "Email Verification", JOptionPane.INFORMATION_MESSAGE);

            // Ask user to enter OTP
            String enteredOTP = JOptionPane.showInputDialog(this,
                    """
                📱 Enter Verification Code

                Please enter the 6-digit code sent to:
                """ + em + """

                Verification Code:
                """,
                    "Account Verification",
                    JOptionPane.QUESTION_MESSAGE);

            // Verify OTP
            if (enteredOTP == null) {
                JOptionPane.showMessageDialog(this,
                        "❌ Verification Cancelled!\n\n"
                        + "Account registration cancelled.\n"
                        + "Please try again.",
                        "Registration Cancelled", JOptionPane.WARNING_MESSAGE);
                return;
            }

            if (!enteredOTP.equals(generatedOTP)) {
                JOptionPane.showMessageDialog(this,
                        "❌ Verification Failed!\n\n"
                        + "The verification code you entered is incorrect.\n\n"
                        + "Entered Code: " + enteredOTP + "\n"
                        + "Expected Code: " + generatedOTP + "\n\n"
                        + "Account not created. Please try registration again.",
                        "Verification Failed", JOptionPane.ERROR_MESSAGE);
                return;
            }

            // OTP verified successfully - Save user account
            UserAccount newUser = new UserAccount(u, em, p);
            GrievancePortalApp.registeredUsers.put(u, newUser);

            JOptionPane.showMessageDialog(this,
                    "✅ Account Verified & Created Successfully!\n\n"
                    + "━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━\n"
                    + "Username: " + u + "\n"
                    + "Gmail: " + em + "\n"
                    + "Status: ✓ Verified\n"
                    + "Total Registered Users: " + GrievancePortalApp.registeredUsers.size() + "\n"
                    + "━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━\n\n"
                    + "✓ Your email has been verified!\n"
                    + "✓ Your account is now active!\n\n"
                    + "You can now login with your credentials.",
                    "Registration Successful", JOptionPane.INFORMATION_MESSAGE);
            dispose();
            new LoginPage();
        });

        backBtn.addActionListener(e -> {
            dispose();
            new LoginPage();
        });

        setVisible(true);
    }
}

// -----------------------------------------------------
// DASHBOARD PAGE (USER)
// -----------------------------------------------------
class Dashboard extends JFrame {

    String currentUser;

    public Dashboard(String username) {
        this.currentUser = username;

        setTitle("User Dashboard - " + username);
        setSize(500, 450);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // Header
        JPanel headerPanel = new JPanel();
        headerPanel.setBackground(new Color(52, 152, 219));
        headerPanel.setPreferredSize(new Dimension(500, 70));
        JLabel headerLabel = new JLabel("👤 User Dashboard - " + username, SwingConstants.CENTER);
        headerLabel.setFont(new Font("Arial", Font.BOLD, 22));
        headerLabel.setForeground(Color.WHITE);
        headerPanel.add(headerLabel);

        // Menu Panel
        JPanel menuPanel = new JPanel();
        menuPanel.setLayout(new GridLayout(5, 1, 15, 15));
        menuPanel.setBorder(BorderFactory.createEmptyBorder(40, 60, 40, 60));
        menuPanel.setBackground(Color.WHITE);

        JButton submitGrievance = new JButton("📝 Submit New Grievance");
        JButton trackStatus = new JButton("📊 Track My Grievances");
        JButton helpBtn = new JButton("❓ Help & Support");
        JButton profileBtn = new JButton("👤 My Profile");
        JButton logout = new JButton("🚪 Logout");

        styleButton(submitGrievance, new Color(46, 204, 113));
        styleButton(trackStatus, new Color(52, 152, 219));
        styleButton(helpBtn, new Color(241, 196, 15));
        styleButton(profileBtn, new Color(155, 89, 182));
        styleButton(logout, new Color(231, 76, 60));

        menuPanel.add(submitGrievance);
        menuPanel.add(trackStatus);
        menuPanel.add(helpBtn);
        menuPanel.add(profileBtn);
        menuPanel.add(logout);

        add(headerPanel, BorderLayout.NORTH);
        add(menuPanel, BorderLayout.CENTER);

        submitGrievance.addActionListener(e -> {
            dispose();
            new SubmitGrievancePage(currentUser);
        });

        trackStatus.addActionListener(e -> {
            dispose();
            new TrackStatusPage(currentUser);
        });

        helpBtn.addActionListener(e -> {
            new HelpSupportPage();
        });

        profileBtn.addActionListener(e -> {
            JOptionPane.showMessageDialog(this,
                    "Profile Information:\n\nUsername: " + currentUser + "\nAccount Type: User\nStatus: Active",
                    "My Profile", JOptionPane.INFORMATION_MESSAGE);
        });

        logout.addActionListener(e -> {
            dispose();
            new WelcomePage();
        });

        setVisible(true);
    }

    private void styleButton(JButton btn, Color color) {
        btn.setFont(new Font("Arial", Font.BOLD, 14));
        btn.setBackground(color);
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setBorder(BorderFactory.createEmptyBorder(12, 20, 12, 20));
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
    }
}

// -----------------------------------------------------
// SUBMIT GRIEVANCE PAGE
// -----------------------------------------------------
class SubmitGrievancePage extends JFrame {

    String username;

    public SubmitGrievancePage(String user) {
        this.username = user;

        setTitle("Submit Grievance");
        setSize(550, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // Header
        JPanel headerPanel = new JPanel();
        headerPanel.setBackground(new Color(46, 204, 113));
        headerPanel.setPreferredSize(new Dimension(550, 60));
        JLabel headerLabel = new JLabel("📝 Submit New Grievance", SwingConstants.CENTER);
        headerLabel.setFont(new Font("Arial", Font.BOLD, 22));
        headerLabel.setForeground(Color.WHITE);
        headerPanel.add(headerLabel);

        // Form Panel
        JPanel formPanel = new JPanel();
        formPanel.setLayout(new BorderLayout(10, 10));
        formPanel.setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 30));
        formPanel.setBackground(Color.WHITE);

        JPanel inputPanel = new JPanel();
        inputPanel.setLayout(new GridLayout(5, 1, 10, 10));
        inputPanel.setBackground(Color.WHITE);

        JLabel categoryLabel = new JLabel("Select Category:");
        categoryLabel.setFont(new Font("Arial", Font.BOLD, 14));
        String[] categories = {"Infrastructure", "Academic", "Hostel", "Administrative", "Other"};
        JComboBox<String> categoryCombo = new JComboBox<>(categories);
        categoryCombo.setFont(new Font("Arial", Font.PLAIN, 14));

        JLabel descLabel = new JLabel("Describe your grievance:");
        descLabel.setFont(new Font("Arial", Font.BOLD, 14));
        JTextArea complaint = new JTextArea(8, 30);
        complaint.setFont(new Font("Arial", Font.PLAIN, 13));
        complaint.setLineWrap(true);
        complaint.setWrapStyleWord(true);
        JScrollPane scrollPane = new JScrollPane(complaint);

        inputPanel.add(categoryLabel);
        inputPanel.add(categoryCombo);
        inputPanel.add(descLabel);

        formPanel.add(inputPanel, BorderLayout.NORTH);
        formPanel.add(scrollPane, BorderLayout.CENTER);

        // Button Panel
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 10));
        buttonPanel.setBackground(Color.WHITE);

        JButton submitBtn = new JButton("✓ Submit Grievance");
        submitBtn.setFont(new Font("Arial", Font.BOLD, 14));
        submitBtn.setBackground(new Color(46, 204, 113));
        submitBtn.setForeground(Color.WHITE);
        submitBtn.setFocusPainted(false);
        submitBtn.setPreferredSize(new Dimension(180, 40));

        JButton backBtn = new JButton("← Back");
        backBtn.setFont(new Font("Arial", Font.PLAIN, 14));
        backBtn.setBackground(new Color(149, 165, 166));
        backBtn.setForeground(Color.WHITE);
        backBtn.setFocusPainted(false);
        backBtn.setPreferredSize(new Dimension(120, 40));

        buttonPanel.add(submitBtn);
        buttonPanel.add(backBtn);

        add(headerPanel, BorderLayout.NORTH);
        add(formPanel, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);

        submitBtn.addActionListener(e -> {
            String category = (String) categoryCombo.getSelectedItem();
            String description = complaint.getText().trim();

            if (description.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please describe your grievance!", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            // Create new grievance
            int id = GrievancePortalApp.grievanceCounter++;
            String date = java.time.LocalDate.now().toString();
            Grievance g = new Grievance(id, username, category, description, "Pending", date);
            GrievancePortalApp.grievances.add(g);

            JOptionPane.showMessageDialog(this,
                    "Grievance Submitted Successfully!\n\nGrievance ID: " + id + "\nCategory: " + category + "\nStatus: Pending",
                    "Success", JOptionPane.INFORMATION_MESSAGE);

            complaint.setText("");
            categoryCombo.setSelectedIndex(0);
        });

        backBtn.addActionListener(e -> {
            dispose();
            new Dashboard(username);
        });

        setVisible(true);
    }
}

// -----------------------------------------------------
// TRACK STATUS PAGE
// -----------------------------------------------------
class TrackStatusPage extends JFrame {

    String username;

    public TrackStatusPage(String user) {
        this.username = user;

        setTitle("Track My Grievances");
        setSize(700, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // Header
        JPanel headerPanel = new JPanel();
        headerPanel.setBackground(new Color(52, 152, 219));
        headerPanel.setPreferredSize(new Dimension(700, 60));
        JLabel headerLabel = new JLabel("📊 My Grievances", SwingConstants.CENTER);
        headerLabel.setFont(new Font("Arial", Font.BOLD, 22));
        headerLabel.setForeground(Color.WHITE);
        headerPanel.add(headerLabel);

        // Table Panel
        String[] columns = {"ID", "Category", "Description", "Status", "Date"};
        DefaultTableModel model = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        // Filter grievances for current user
        for (Grievance g : GrievancePortalApp.grievances) {
            if (g.username.equals(username)) {
                String desc = g.description.length() > 40 ? g.description.substring(0, 40) + "..." : g.description;
                model.addRow(new Object[]{g.id, g.category, desc, g.status, g.date});
            }
        }

        JTable table = new JTable(model);
        table.setFont(new Font("Arial", Font.PLAIN, 12));
        table.getTableHeader().setFont(new Font("Arial", Font.BOLD, 13));
        table.setRowHeight(25);
        JScrollPane scrollPane = new JScrollPane(table);

        // Button Panel
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 15));
        buttonPanel.setBackground(Color.WHITE);

        JButton refreshBtn = new JButton("🔄 Refresh");
        JButton backBtn = new JButton("← Back to Dashboard");

        refreshBtn.setFont(new Font("Arial", Font.BOLD, 13));
        refreshBtn.setBackground(new Color(52, 152, 219));
        refreshBtn.setForeground(Color.WHITE);
        refreshBtn.setFocusPainted(false);

        backBtn.setFont(new Font("Arial", Font.PLAIN, 13));
        backBtn.setBackground(new Color(149, 165, 166));
        backBtn.setForeground(Color.WHITE);
        backBtn.setFocusPainted(false);

        buttonPanel.add(refreshBtn);
        buttonPanel.add(backBtn);

        add(headerPanel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);

        refreshBtn.addActionListener(e -> {
            model.setRowCount(0);
            for (Grievance g : GrievancePortalApp.grievances) {
                if (g.username.equals(username)) {
                    String desc = g.description.length() > 40 ? g.description.substring(0, 40) + "..." : g.description;
                    model.addRow(new Object[]{g.id, g.category, desc, g.status, g.date});
                }
            }
            JOptionPane.showMessageDialog(this, "Refreshed!", "Info", JOptionPane.INFORMATION_MESSAGE);
        });

        backBtn.addActionListener(e -> {
            dispose();
            new Dashboard(username);
        });

        setVisible(true);
    }
}
// Admin Dashboard and Help & Support classes to be appended to the main file

// -----------------------------------------------------
// ADMIN DASHBOARD
// -----------------------------------------------------
class AdminDashboard extends JFrame {

    public AdminDashboard() {
        setTitle("Admin Dashboard");
        setSize(900, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // Header
        JPanel headerPanel = new JPanel();
        headerPanel.setBackground(new Color(231, 76, 60));
        headerPanel.setPreferredSize(new Dimension(900, 70));
        JLabel headerLabel = new JLabel("🔐 Admin Dashboard - Grievance Management", SwingConstants.CENTER);
        headerLabel.setFont(new Font("Arial", Font.BOLD, 24));
        headerLabel.setForeground(Color.WHITE);
        headerPanel.add(headerLabel);

        // Stats Panel
        JPanel statsPanel = new JPanel(new GridLayout(1, 4, 10, 10));
        statsPanel.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));
        statsPanel.setBackground(Color.WHITE);

        int total = GrievancePortalApp.grievances.size();
        int pending = 0, resolved = 0, inProgress = 0;
        for (Grievance g : GrievancePortalApp.grievances) {
            if (g.status.equals("Pending")) {
                pending++;
            } else if (g.status.equals("Resolved")) {
                resolved++;
            } else if (g.status.equals("In Progress")) {
                inProgress++;
            }
        }

        statsPanel.add(createStatCard("Total", total, new Color(52, 152, 219)));
        statsPanel.add(createStatCard("Pending", pending, new Color(241, 196, 15)));
        statsPanel.add(createStatCard("In Progress", inProgress, new Color(230, 126, 34)));
        statsPanel.add(createStatCard("Resolved", resolved, new Color(46, 204, 113)));

        // Table Panel
        String[] columns = {"ID", "User", "Category", "Description", "Status", "Date"};
        DefaultTableModel model = new DefaultTableModel(columns, 0);

        for (Grievance g : GrievancePortalApp.grievances) {
            String desc = g.description.length() > 35 ? g.description.substring(0, 35) + "..." : g.description;
            model.addRow(new Object[]{g.id, g.username, g.category, desc, g.status, g.date});
        }

        JTable table = new JTable(model);
        table.setFont(new Font("Arial", Font.PLAIN, 12));
        table.getTableHeader().setFont(new Font("Arial", Font.BOLD, 13));
        table.setRowHeight(28);
        JScrollPane scrollPane = new JScrollPane(table);

        // Button Panel
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 15));
        buttonPanel.setBackground(Color.WHITE);

        JButton updateBtn = new JButton("🔄 Update Status");
        JButton refreshBtn = new JButton("↻ Refresh");
        JButton viewBtn = new JButton("👁 View Details");
        JButton logoutBtn = new JButton("🚪 Logout");

        styleAdminButton(updateBtn, new Color(230, 126, 34));
        styleAdminButton(refreshBtn, new Color(52, 152, 219));
        styleAdminButton(viewBtn, new Color(155, 89, 182));
        styleAdminButton(logoutBtn, new Color(231, 76, 60));

        buttonPanel.add(updateBtn);
        buttonPanel.add(refreshBtn);
        buttonPanel.add(viewBtn);
        buttonPanel.add(logoutBtn);

        // Layout
        JPanel centerPanel = new JPanel(new BorderLayout(10, 10));
        centerPanel.setBackground(Color.WHITE);
        centerPanel.add(statsPanel, BorderLayout.NORTH);
        centerPanel.add(scrollPane, BorderLayout.CENTER);

        add(headerPanel, BorderLayout.NORTH);
        add(centerPanel, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);

        // Button Actions
        updateBtn.addActionListener(e -> {
            int selectedRow = table.getSelectedRow();
            if (selectedRow == -1) {
                JOptionPane.showMessageDialog(this, "Please select a grievance!", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            int id = (int) model.getValueAt(selectedRow, 0);
            String[] statuses = {"Pending", "In Progress", "Resolved", "Rejected"};
            String newStatus = (String) JOptionPane.showInputDialog(this, "Select new status:", "Update Status",
                    JOptionPane.QUESTION_MESSAGE, null, statuses, statuses[0]);

            if (newStatus != null) {
                for (Grievance g : GrievancePortalApp.grievances) {
                    if (g.id == id) {
                        g.status = newStatus;
                        model.setValueAt(newStatus, selectedRow, 4);
                        JOptionPane.showMessageDialog(this, "Status updated successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
                        break;
                    }
                }
            }
        });

        refreshBtn.addActionListener(e -> {
            model.setRowCount(0);
            for (Grievance g : GrievancePortalApp.grievances) {
                String desc = g.description.length() > 35 ? g.description.substring(0, 35) + "..." : g.description;
                model.addRow(new Object[]{g.id, g.username, g.category, desc, g.status, g.date});
            }
            JOptionPane.showMessageDialog(this, "Table refreshed!", "Info", JOptionPane.INFORMATION_MESSAGE);
        });

        viewBtn.addActionListener(e -> {
            int selectedRow = table.getSelectedRow();
            if (selectedRow == -1) {
                JOptionPane.showMessageDialog(this, "Please select a grievance!", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            int id = (int) model.getValueAt(selectedRow, 0);
            for (Grievance g : GrievancePortalApp.grievances) {
                if (g.id == id) {
                    JTextArea textArea = new JTextArea(10, 40);
                    textArea.setText("Grievance ID: " + g.id + "\n"
                            + "Submitted By: " + g.username + "\n"
                            + "Category: " + g.category + "\n"
                            + "Status: " + g.status + "\n"
                            + "Date: " + g.date + "\n\n"
                            + "Description:\n" + g.description);
                    textArea.setEditable(false);
                    textArea.setFont(new Font("Arial", Font.PLAIN, 13));
                    JScrollPane sp = new JScrollPane(textArea);
                    JOptionPane.showMessageDialog(this, sp, "Grievance Details", JOptionPane.INFORMATION_MESSAGE);
                    break;
                }
            }
        });

        logoutBtn.addActionListener(e -> {
            dispose();
            new WelcomePage();
        });

        setVisible(true);
    }

    private JPanel createStatCard(String label, int value, Color color) {
        JPanel card = new JPanel(new BorderLayout());
        card.setBackground(color);
        card.setBorder(BorderFactory.createLineBorder(Color.GRAY, 1));

        JLabel valueLabel = new JLabel(String.valueOf(value), SwingConstants.CENTER);
        valueLabel.setFont(new Font("Arial", Font.BOLD, 36));
        valueLabel.setForeground(Color.WHITE);

        JLabel textLabel = new JLabel(label, SwingConstants.CENTER);
        textLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        textLabel.setForeground(Color.WHITE);

        card.add(valueLabel, BorderLayout.CENTER);
        card.add(textLabel, BorderLayout.SOUTH);

        return card;
    }

    private void styleAdminButton(JButton btn, Color color) {
        btn.setFont(new Font("Arial", Font.BOLD, 13));
        btn.setBackground(color);
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setPreferredSize(new Dimension(140, 35));
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
    }
}

// -----------------------------------------------------
// HELP & SUPPORT PAGE
// -----------------------------------------------------
class HelpSupportPage extends JFrame {

    public HelpSupportPage() {
        setTitle("Help & Support");
        setSize(650, 600);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // Header
        JPanel headerPanel = new JPanel();
        headerPanel.setBackground(new Color(241, 196, 15));
        headerPanel.setPreferredSize(new Dimension(650, 70));
        JLabel headerLabel = new JLabel("❓ Help & Support Center", SwingConstants.CENTER);
        headerLabel.setFont(new Font("Arial", Font.BOLD, 24));
        headerLabel.setForeground(Color.WHITE);
        headerPanel.add(headerLabel);

        // Content Panel
        JPanel contentPanel = new JPanel();
        contentPanel.setLayout(new BoxLayout(contentPanel, BoxLayout.Y_AXIS));
        contentPanel.setBackground(Color.WHITE);
        contentPanel.setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 30));

        JTextArea helpText = new JTextArea();
        helpText.setEditable(false);
        helpText.setFont(new Font("Arial", Font.PLAIN, 13));
        helpText.setText(
                "━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━\n"
                + "                    GRIEVANCE PORTAL GUIDE\n"
                + "━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━\n\n"
                + "📝 HOW TO SUBMIT A GRIEVANCE:\n"
                + "   1. Login to your account\n"
                + "   2. Click on 'Submit New Grievance'\n"
                + "   3. Select appropriate category\n"
                + "   4. Describe your issue in detail\n"
                + "   5. Click 'Submit' to file your grievance\n"
                + "   6. Note down your Grievance ID for tracking\n\n"
                + "📊 HOW TO TRACK YOUR GRIEVANCE:\n"
                + "   1. Go to 'Track My Grievances' from dashboard\n"
                + "   2. View all your submitted grievances\n"
                + "   3. Check current status (Pending/In Progress/Resolved)\n"
                + "   4. Click 'Refresh' to get latest updates\n\n"
                + "🔐 ADMIN ACCESS:\n"
                + "   Username: admin\n"
                + "   Password: admin123\n"
                + "   \n"
                + "   Admin Features:\n"
                + "   • View all grievances\n"
                + "   • Update grievance status\n"
                + "   • View detailed statistics\n"
                + "   • Manage user complaints\n\n"
                + "📋 GRIEVANCE CATEGORIES:\n"
                + "   • Infrastructure - Building, facilities issues\n"
                + "   • Academic - Course, exam related problems\n"
                + "   • Hostel - Accommodation concerns\n"
                + "   • Administrative - Documentation, processes\n"
                + "   • Other - Any other issues\n\n"
                + "⏱ RESPONSE TIME:\n"
                + "   • Acknowledgment: Within 24 hours\n"
                + "   • Resolution: 3-7 working days\n"
                + "   • Urgent matters: Escalated immediately\n\n"
                + "📞 CONTACT SUPPORT:\n"
                + "   Email: support@grievanceportal.com\n"
                + "   Phone: +1-800-HELP-NOW\n"
                + "   Hours: Mon-Fri, 9 AM - 6 PM\n\n"
                + "❓ FREQUENTLY ASKED QUESTIONS:\n\n"
                + "Q: How long does it take to resolve a grievance?\n"
                + "A: Most grievances are resolved within 3-7 working days.\n\n"
                + "Q: Can I submit multiple grievances?\n"
                + "A: Yes, you can submit as many grievances as needed.\n\n"
                + "Q: How do I know my grievance is being addressed?\n"
                + "A: Track status regularly. You'll see updates like\n"
                + "   'Pending' → 'In Progress' → 'Resolved'\n\n"
                + "Q: What if I'm not satisfied with the resolution?\n"
                + "A: Contact support team for escalation and review.\n\n"
                + "━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━\n"
                + "           Thank you for using Grievance Portal!\n"
                + "━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━"
        );

        JScrollPane scrollPane = new JScrollPane(helpText);
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);

        // Button Panel
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 15));
        buttonPanel.setBackground(Color.WHITE);

        JButton contactBtn = new JButton("📧 Contact Support");
        JButton closeBtn = new JButton("✖ Close");

        contactBtn.setFont(new Font("Arial", Font.BOLD, 13));
        contactBtn.setBackground(new Color(52, 152, 219));
        contactBtn.setForeground(Color.WHITE);
        contactBtn.setFocusPainted(false);
        contactBtn.setPreferredSize(new Dimension(160, 35));

        closeBtn.setFont(new Font("Arial", Font.PLAIN, 13));
        closeBtn.setBackground(new Color(231, 76, 60));
        closeBtn.setForeground(Color.WHITE);
        closeBtn.setFocusPainted(false);
        closeBtn.setPreferredSize(new Dimension(100, 35));

        buttonPanel.add(contactBtn);
        buttonPanel.add(closeBtn);

        add(headerPanel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);

        contactBtn.addActionListener(e -> {
            JOptionPane.showMessageDialog(this,
                    "Contact Support:\n\n"
                    + "📧 Email: support@grievanceportal.com\n"
                    + "📞 Phone: +1-800-HELP-NOW\n"
                    + "⏰ Hours: Mon-Fri, 9 AM - 6 PM\n\n"
                    + "We're here to help!",
                    "Contact Information",
                    JOptionPane.INFORMATION_MESSAGE);
        });

        closeBtn.addActionListener(e -> dispose());

        setVisible(true);
    }
}
