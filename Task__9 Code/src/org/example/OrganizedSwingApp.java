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