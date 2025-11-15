package org.example;

import javax.swing.*;
import java.awt.*;
import java.awt.geom.RoundRectangle2D;
import java.util.HashMap;
import java.util.Map;

public class OrganizedSwingApp {

    private JFrame mainFrame;
    private JPanel panelMain;
    private CardLayout cardLayout;

    private final Map<String, User> users = new HashMap<>();

    private JTextField txtFirstName, txtLastName, txtNationality, txtEmail, txtPhone, txtUsername;
    private JPasswordField txtPassword;
    private JButton btnCreateAccount, btnGoToLogin;

    private JTextField txtLoginUsername;
    private JPasswordField txtLoginPassword;
    private JButton btnLogin, btnGoToSignup;

    private JLabel lblWelcome;
    private JButton btnLogout;

    private final Color BG_BROWN = new Color(101, 67, 33);
    private final Color FG_LIGHT = new Color(255, 235, 205);
    private final Color BUTTON_NORMAL = new Color(222, 184, 135);
    private final Color BUTTON_HOVER = new Color(245, 222, 179);
    private final Font TITLE_FONT = new Font("Comic Sans MS", Font.BOLD, 20);
    private final Font NORMAL_FONT = new Font("Comic Sans MS", Font.PLAIN, 14);

    public OrganizedSwingApp() {
        prepareMainFrame();
    }

    private void prepareMainFrame() {
        JFrame.setDefaultLookAndFeelDecorated(true);
        mainFrame = new JFrame("Account Management App");
        mainFrame.setSize(900, 650);
        mainFrame.setLocationRelativeTo(null);
        mainFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        cardLayout = new CardLayout();
        panelMain = new JPanel(cardLayout);
        panelMain.setBackground(BG_BROWN);

        panelMain.add(prepareSignupPanel(), "signup");
        panelMain.add(prepareLoginPanel(), "login");
        panelMain.add(prepareDashboardPanel(), "dashboard");

        mainFrame.add(panelMain);
        mainFrame.setVisible(true);
        cardLayout.show(panelMain, "signup");
    }

    private JPanel prepareSignupPanel() {
        JPanel panel = new JPanel(null);
        panel.setBackground(BG_BROWN);

        JLabel lblPersonal = createTitle("PERSONAL INFORMATION", 50, 30);
        panel.add(lblPersonal);

        panel.add(createLabel("First Name:", 50, 80));
        txtFirstName = createTextField(200, 80);
        panel.add(txtFirstName);

        panel.add(createLabel("Last Name:", 50, 120));
        txtLastName = createTextField(200, 120);
        panel.add(txtLastName);

        panel.add(createLabel("Nationality:", 50, 160));
        txtNationality = createTextField(200, 160);
        panel.add(txtNationality);

        JLabel lblContact = createTitle("CONTACT INFORMATION", 50, 210);
        panel.add(lblContact);

        panel.add(createLabel("Email:", 50, 250));
        txtEmail = createTextField(200, 250);
        panel.add(txtEmail);

        panel.add(createLabel("Phone No:", 50, 290));
        txtPhone = createTextField(200, 290);
        panel.add(txtPhone);

        JLabel lblLogin = createTitle("LOGIN INFORMATION", 50, 340);
        panel.add(lblLogin);

        panel.add(createLabel("Username:", 50, 380));
        txtUsername = createTextField(200, 380);
        panel.add(txtUsername);

        panel.add(createLabel("Password:", 50, 420));
        txtPassword = new JPasswordField();
        txtPassword.setBounds(200, 420, 300, 30);
        txtPassword.setFont(NORMAL_FONT);
        panel.add(txtPassword);

        btnCreateAccount = createFancyButton("Create Account", 200, 480);
        btnGoToLogin = createFancyButton("Already have an account? Login", 200, 530);

        btnCreateAccount.addActionListener(e -> createAccount());
        btnGoToLogin.addActionListener(e -> cardLayout.show(panelMain, "login"));

        panel.add(btnCreateAccount);
        panel.add(btnGoToLogin);

        return panel;
    }

    private JPanel prepareLoginPanel() {
        JPanel panel = new JPanel(null);
        panel.setBackground(BG_BROWN);

        JLabel lblLoginTitle = createTitle("USER LOGIN", 50, 50);
        panel.add(lblLoginTitle);

        panel.add(createLabel("Username:", 50, 120));
        txtLoginUsername = createTextField(200, 120);
        panel.add(txtLoginUsername);

        panel.add(createLabel("Password:", 50, 160));
        txtLoginPassword = new JPasswordField();
        txtLoginPassword.setBounds(200, 160, 300, 30);
        txtLoginPassword.setFont(NORMAL_FONT);
        panel.add(txtLoginPassword);

        btnLogin = createFancyButton("Login", 200, 210);
        btnGoToSignup = createFancyButton("Create New Account", 200, 260);

        btnLogin.addActionListener(e -> loginUser());
        btnGoToSignup.addActionListener(e -> cardLayout.show(panelMain, "signup"));

        panel.add(btnLogin);
        panel.add(btnGoToSignup);

        return panel;
    }

    private JPanel prepareDashboardPanel() {
        JPanel panel = new JPanel(null);
        panel.setBackground(BG_BROWN);

        lblWelcome = new JLabel("", SwingConstants.CENTER);
        lblWelcome.setFont(new Font("Comic Sans MS", Font.BOLD, 24));
        lblWelcome.setForeground(FG_LIGHT);
        lblWelcome.setBounds(50, 100, 700, 50);
        panel.add(lblWelcome);

        btnLogout = createFancyButton("Logout", 300, 200);
        btnLogout.addActionListener(e -> {
            txtLoginUsername.setText("");
            txtLoginPassword.setText("");
            cardLayout.show(panelMain, "login");
        });

        panel.add(btnLogout);
        return panel;
    }

    private JLabel createLabel(String text, int x, int y) {
        JLabel lbl = new JLabel(text);
        lbl.setBounds(x, y, 150, 30);
        lbl.setForeground(FG_LIGHT);
        lbl.setFont(NORMAL_FONT);
        return lbl;
    }

    private JLabel createTitle(String text, int x, int y) {
        JLabel lbl = new JLabel(text);
        lbl.setFont(TITLE_FONT);
        lbl.setForeground(FG_LIGHT);
        lbl.setBounds(x, y, 400, 30);
        return lbl;
    }

    private JTextField createTextField(int x, int y) {
        JTextField field = new JTextField();
        field.setBounds(x, y, 300, 30);
        field.setFont(NORMAL_FONT);
        return field;
    }

    private JButton createFancyButton(String text, int x, int y) {
        JButton button = new JButton(text) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(getModel().isRollover() ? BUTTON_HOVER : BUTTON_NORMAL);
                g2.fill(new RoundRectangle2D.Double(0, 0, getWidth(), getHeight(), 20, 20));
                g2.setColor(BG_BROWN);
                FontMetrics fm = g2.getFontMetrics();
                int textWidth = fm.stringWidth(getText());
                int textHeight = fm.getAscent();
                g2.drawString(getText(), (getWidth() - textWidth) / 2, (getHeight() + textHeight / 2) / 2);
                g2.dispose();
            }

            @Override
            protected void paintBorder(Graphics g) {
                // no border
            }
        };
        button.setBounds(x, y, 300, 40);
        button.setFont(new Font("Comic Sans MS", Font.BOLD, 15));
        button.setFocusPainted(false);
        button.setContentAreaFilled(false);
        return button;
    }

    private void createAccount() {
        String fname = txtFirstName.getText().trim();
        String lname = txtLastName.getText().trim();
        String nationality = txtNationality.getText().trim();
        String email = txtEmail.getText().trim();
        String phone = txtPhone.getText().trim();
        String username = txtUsername.getText().trim();
        String password = new String(txtPassword.getPassword());

        if (username.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(mainFrame, "Username and Password required.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (users.containsKey(username)) {
            JOptionPane.showMessageDialog(mainFrame, "Username already exists!", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        users.put(username, new User(fname, lname, nationality, email, phone, username, password));
        JOptionPane.showMessageDialog(mainFrame, "🎉 Account Created Successfully!");

        txtFirstName.setText("");
        txtLastName.setText("");
        txtNationality.setText("");
        txtEmail.setText("");
        txtPhone.setText("");
        txtUsername.setText("");
        txtPassword.setText("");

        cardLayout.show(panelMain, "login");
    }

    private void loginUser() {
        String username = txtLoginUsername.getText().trim();
        String password = new String(txtLoginPassword.getPassword());

        if (users.containsKey(username) && users.get(username).password.equals(password)) {
            User u = users.get(username);
            lblWelcome.setText("Welcome, " + u.firstName + " " + u.lastName + "!");
            cardLayout.show(panelMain, "dashboard");
        } else {
            JOptionPane.showMessageDialog(mainFrame, "Invalid username or password.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    static class User {
        String firstName, lastName, nationality, email, phone, username, password;

        public User(String firstName, String lastName, String nationality, String email, String phone, String username, String password) {
            this.firstName = firstName;
            this.lastName = lastName;
            this.nationality = nationality;
            this.email = email;
            this.phone = phone;
            this.username = username;
            this.password = password;
        }
    }
}