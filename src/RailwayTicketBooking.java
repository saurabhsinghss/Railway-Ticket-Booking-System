import javax.swing.*;
import java.awt.*;
import java.sql.*;

import java.util.List;
import java.util.Map;
import java.util.HashMap;
import java.util.Arrays;
import java.util.ArrayList;
import java.util.Random;




public class RailwayTicketBooking extends JFrame {
    private JComboBox<String> sourceDropdown, destinationDropdown, trainDropdown, classDropdown, berthDropdown;
    private JTextField usernameField, passengerNameField, ageField, fareField,adminUsernameField,adminPasswordField,dateField,monthField;
    private JButton bookButton,viewTicketsButton,adminLoginButton,userLoginButton,viewBookingsButton;
    private JLabel movingTextLabel,logoLabel;

    private Map<String, List<String>> trainRoutes;

    private Timer timer;
    private int xPos = 500;

    private JPanel headerPanel;


    private final String DB_URL = "jdbc:mysql://DESKTOP-6P2B58O:3306/railwaydb";
    private final String DB_USER = "root";
    private final String DB_PASSWORD = "password1";

    public RailwayTicketBooking() {
        setTitle("Railway Ticket Booking System");
        setSize(600, 750);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // Create a panel for the header (logo and moving text)
        headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(Color.WHITE);

        // Set background panel
        setContentPane(new BackgroundPanel("src/images/logo.png"));

        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.setOpaque(false);

        // Logo at top left
        ImageIcon logoIcon = new ImageIcon("src/images/logo2.png");
        Image img = logoIcon.getImage().getScaledInstance(80, 50, Image.SCALE_SMOOTH);
        logoLabel = new JLabel(new ImageIcon(img));
        headerPanel.add(logoLabel, BorderLayout.WEST);


        // Moving Text Label
        movingTextLabel = new JLabel("Welcome to Railway Ticket Booking System");
        movingTextLabel.setFont(new Font("Arial", Font.BOLD, 16));
        movingTextLabel.setForeground(Color.RED);
        headerPanel.add(movingTextLabel, BorderLayout.CENTER);


        timer = new Timer(50, e -> moveText());
        timer.start();

        // Welcome Screen with User and Admin buttons
        JPanel welcomePanel = new JPanel(new GridLayout(2, 1, 10, 10));
        welcomePanel.setOpaque(false);

        userLoginButton = new JButton("User Login");
        adminLoginButton = new JButton("Admin Login");

        userLoginButton.setBackground(Color.CYAN);
        adminLoginButton.setBackground(Color.LIGHT_GRAY);

        welcomePanel.add(Box.createVerticalStrut(100));
        welcomePanel.add(userLoginButton);
        welcomePanel.add(Box.createVerticalStrut(50));
        welcomePanel.add(Box.createVerticalStrut(100));
        welcomePanel.add(adminLoginButton);


        add(headerPanel, BorderLayout.NORTH);
        add(welcomePanel, BorderLayout.SOUTH);

        userLoginButton.addActionListener(e -> showUserBookingInterface());
        adminLoginButton.addActionListener(e -> showAdminLoginInterface());

        initializeTrainRoutes();

        setVisible(true);
    }


    private void showUserBookingInterface() {

        getContentPane().removeAll();
        setLayout(new BorderLayout());

        // Wrapper panel to center-align content and create left-right space
        JPanel wrapperPanel = new JPanel(new BorderLayout());
        wrapperPanel.setOpaque(false);

        // Inner panel that holds form elements and is centered
        JPanel centerPanel = new JPanel();
        centerPanel.setLayout(new BoxLayout(centerPanel, BoxLayout.Y_AXIS));  // For vertical centering
        centerPanel.setOpaque(false);


        JPanel contentPanel = new JPanel();
        contentPanel.setOpaque(false);
        contentPanel.setPreferredSize(new Dimension(400, 450));  // Reduced size of the form panel// Make the panel transparent
        contentPanel.setLayout(new GridLayout(12, 2, 10, 10));

        JLabel usernameLabel = new JLabel("UserIRCTCId:");
        usernameField = new JTextField();
        JLabel passengerNameLabel = new JLabel("Passenger Name:");
        passengerNameField = new JTextField();
        JLabel ageLabel = new JLabel("Age:");
        ageField = new JTextField();
        JLabel sourceLabel = new JLabel("Source:");
        sourceDropdown = new JComboBox<>(new String[]{"Mumbai", "Delhi", "Chennai", "Bangalore", "Kolkata"});
        sourceDropdown.addActionListener(e -> updateTrainDropdown());
        JLabel destinationLabel = new JLabel("Destination:");
        destinationDropdown = new JComboBox<>(new String[]{"Mumbai", "Delhi", "Chennai", "Bangalore", "Kolkata"});
        destinationDropdown.addActionListener(e -> updateTrainDropdown());
        JLabel trainLabel = new JLabel("Train:");
        trainDropdown = new JComboBox<>(new String[]{"Superfast Express", "Rajdhani Express", "Shatabdi Express"});
        JLabel classLabel = new JLabel("Class:");
        classDropdown = new JComboBox<>(new String[]{"Sleeper", "3rd AC", "2nd AC", "1st AC"});
        JLabel berthLabel = new JLabel("Berth:");
        berthDropdown = new JComboBox<>(new String[]{"Upper", "Middle", "Lower", "Side Upper", "Side Lower"});
        JLabel fareLabel = new JLabel("Fare (₹):");
        fareField = new JTextField();
        fareField.setEditable(true);
        JLabel journeyDateLabel = new JLabel("Journey Date (YYYY-MM-DD):");
        dateField = new JTextField();
        bookButton = new JButton("Book Ticket");
        viewTicketsButton = new JButton("View Previous Tickets");


        contentPanel.add(usernameLabel); contentPanel.add(usernameField);
        contentPanel.add(passengerNameLabel); contentPanel.add(passengerNameField);
        contentPanel.add(ageLabel); contentPanel.add(ageField);
        contentPanel.add(sourceLabel); contentPanel.add(sourceDropdown);
        contentPanel.add(destinationLabel); contentPanel.add(destinationDropdown);
        contentPanel.add(trainLabel); contentPanel.add(trainDropdown);
        contentPanel.add(classLabel); contentPanel.add(classDropdown);
        contentPanel.add(berthLabel); contentPanel.add(berthDropdown);
        contentPanel.add(fareLabel); contentPanel.add(fareField);
        contentPanel.add(journeyDateLabel); contentPanel.add(dateField);
        contentPanel.add(new JLabel()); contentPanel.add(bookButton);
        contentPanel.add(new JLabel());contentPanel.add(viewTicketsButton);


        JButton backButton = new JButton("Back to Main Page");
        backButton.addActionListener(e -> {
            JFrame topFrame = (JFrame) SwingUtilities.getWindowAncestor(wrapperPanel);
            if (topFrame != null) {
                topFrame.dispose();  // Close the current window
            }
            new RailwayTicketBooking();  // Open the main page
        });

        // Adding back button at bottom and other UI components (like labels, fields)
        wrapperPanel.add(backButton, BorderLayout.SOUTH);
        wrapperPanel.setVisible(true);

        // Adding the form panel to the vertical center panel
        centerPanel.add(contentPanel);
        centerPanel.add(Box.createVerticalStrut(20));  // Spacer for better alignment

        // Center-align content in the middle of the frame and add horizontal space
        wrapperPanel.add(centerPanel, BorderLayout.CENTER);
        wrapperPanel.setBorder(BorderFactory.createEmptyBorder(50, 100, 50, 100));  // Adds space on all sides

        add(headerPanel, BorderLayout.NORTH);
        add(wrapperPanel, BorderLayout.CENTER);

        sourceDropdown.addActionListener(e -> updateFare());
        destinationDropdown.addActionListener(e -> updateFare());
        classDropdown.addActionListener(e -> updateFare());
        ageField.addActionListener(e -> updateFare());
        bookButton.addActionListener(e -> bookTicket());
        viewTicketsButton.addActionListener(e -> viewPreviousTickets());




       // setVisible(true);
        revalidate();
        repaint();


    }

    private void moveText() {
        if (xPos < -200) {
            xPos = getWidth();
        } else {
            xPos -= 5;
        }
        movingTextLabel.setLocation(xPos, movingTextLabel.getY());
    }

    private void showAdminLoginInterface() {
        getContentPane().removeAll();
        setLayout(new BorderLayout());

        // Wrapper panel to center-align content and add side spacing
        JPanel wrapperPanel = new JPanel(new BorderLayout());
        wrapperPanel.setOpaque(false);

        // Inner panel for form components with compact layout
        JPanel centerPanel = new JPanel();
        centerPanel.setLayout(new BoxLayout(centerPanel, BoxLayout.Y_AXIS));
        centerPanel.setOpaque(false);

        JPanel adminPanel = new JPanel(new GridLayout(4, 2, 10, 10));
        adminPanel.setOpaque(false);
        adminPanel.setPreferredSize(new Dimension(300, 150));  // Set fixed size for compact look

        JLabel adminUsernameLabel = new JLabel("Admin Username:");
        adminUsernameField = new JTextField();

        JLabel adminPasswordLabel = new JLabel("Admin Password:");
        adminPasswordField = new JPasswordField();

        JButton adminLoginSubmitButton = new JButton("Login");
        adminPanel.add(adminUsernameLabel); adminPanel.add(adminUsernameField);
        adminPanel.add(adminPasswordLabel); adminPanel.add(adminPasswordField);
        adminPanel.add(new JLabel()); adminPanel.add(adminLoginSubmitButton);


        // padding the form panel to the center panel
        centerPanel.add(Box.createVerticalStrut(150));
        centerPanel.add(adminPanel);
        centerPanel.add(Box.createVerticalStrut(200));  // Spacer to improve vertical alignment


        JButton backButton = new JButton("Back to Main Page");
        backButton.addActionListener(e -> {
            JFrame topFrame = (JFrame) SwingUtilities.getWindowAncestor(wrapperPanel);
            if (topFrame != null) {
                topFrame.dispose();  // Close the current window
            }
            new RailwayTicketBooking();  // Open the main page
        });

        // Adding back button at bottom and other UI components (like labels, fields)
        wrapperPanel.add(backButton, BorderLayout.SOUTH);
        wrapperPanel.setVisible(true);

        // Adding side padding using EmptyBorder
        wrapperPanel.add(centerPanel, BorderLayout.CENTER);
        wrapperPanel.setBorder(BorderFactory.createEmptyBorder(50, 100, 50, 100));

        adminLoginSubmitButton.addActionListener(e -> handleAdminLogin());


        add(headerPanel, BorderLayout.NORTH);
        add(wrapperPanel, BorderLayout.CENTER);


        revalidate();
        repaint();
    }

    private void handleAdminLogin() {
        String adminUsername = adminUsernameField.getText().trim();
        String adminPassword = new String(((JPasswordField) adminPasswordField).getPassword());

        if (adminUsername.equals("admin") && adminPassword.equals("admin123")) {
            showAdminFunctionalityInterface();
        } else {
            JOptionPane.showMessageDialog(this, "Invalid Admin Credentials!", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void showAdminFunctionalityInterface() {
        getContentPane().removeAll();
        setLayout(new BorderLayout());

        // Wrapper panel for centering and applying layout constraints
        JPanel wrapperPanel = new JPanel();
        wrapperPanel.setLayout(new BoxLayout(wrapperPanel, BoxLayout.Y_AXIS));
        wrapperPanel.setOpaque(false);

        JPanel adminFunctionalityPanel = new JPanel();
        adminFunctionalityPanel.setLayout(new BoxLayout(adminFunctionalityPanel, BoxLayout.Y_AXIS));
        adminFunctionalityPanel.setOpaque(false);

        // Create sub-panels with left alignment and reduced input field size
        JPanel datePanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        JLabel dateLabel = new JLabel("View tickets on date (YYYY-MM-DD):");
        dateField = new JTextField(20);  // Reduced size
        dateField.setMaximumSize(new Dimension(20, 25));  // Set max width and height
        datePanel.add(dateLabel);
        datePanel.add(dateField);
        datePanel.setOpaque(false);

        JPanel dateButtonPanel = new JPanel();
        dateButtonPanel.setLayout(new BoxLayout(dateButtonPanel, BoxLayout.Y_AXIS));  // Vertical layout
        dateButtonPanel.setOpaque(false);

        JButton viewDateButton = new JButton("View Bookings");
        viewDateButton.setAlignmentX(Component.CENTER_ALIGNMENT);  // Center alignment

// Add padding and the button to the panel
        dateButtonPanel.add(Box.createVerticalStrut(2));  // Add 20px padding at the top
        dateButtonPanel.add(viewDateButton);
        dateButtonPanel.add(Box.createVerticalStrut(60));

        JPanel monthPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        JLabel monthLabel = new JLabel("View tickets in month (YYYY-MM):");
        monthField = new JTextField(20);
        monthField.setMaximumSize(new Dimension(200, 25));
        monthPanel.add(monthLabel);
        monthPanel.add(monthField);
        monthPanel.setOpaque(false);

        JPanel monthButtonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        viewBookingsButton = new JButton("View Monthly Bookings");
        monthButtonPanel.add(viewBookingsButton);
        monthButtonPanel.setOpaque(false);


        // Add everything to the main adminFunctionalityPanel
        adminFunctionalityPanel.add(datePanel);
        adminFunctionalityPanel.add(Box.createVerticalStrut(0));  // Reduced from 10 to 5 for tighter spacing
        adminFunctionalityPanel.add(dateButtonPanel);
        adminFunctionalityPanel.add(Box.createVerticalStrut(0));  // Add space between sections
        adminFunctionalityPanel.add(monthPanel);
        adminFunctionalityPanel.add(monthButtonPanel);



        JButton backButton = new JButton("Back to previous Page");
        backButton.addActionListener(e -> {
            showAdminLoginInterface();
            //  contentPanel.dispose();  // Close the User Frame
        });

        // Adding back button at bottom and other UI components (like labels, fields)



        // Add padding and alignment
        wrapperPanel.add(Box.createVerticalStrut(150));  // Top padding
        wrapperPanel.add(adminFunctionalityPanel);
        wrapperPanel.add(backButton, BorderLayout.SOUTH);
        wrapperPanel.setVisible(true);
        wrapperPanel.add(Box.createVerticalStrut(200));  // Bottom padding

        // Add header and wrapper to the main frame
        add(headerPanel, BorderLayout.NORTH);
        add(wrapperPanel, BorderLayout.CENTER);

        viewDateButton.addActionListener(e -> viewBookingsByDate());
        viewBookingsButton.addActionListener(e -> viewBookingsByMonth());



        revalidate();
        repaint();
    }

    private void viewBookingsByDate() {
        String date = dateField.getText().trim();

        if (date.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter a date!", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        try (Connection con = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD)) {
            String query = "SELECT COUNT(*) AS total FROM tickets WHERE travel_date = ?";
            PreparedStatement pst = con.prepareStatement(query);
            pst.setString(1, date);
            ResultSet rs = pst.executeQuery();

            if (rs.next()) {
                int total = rs.getInt("total");
                JOptionPane.showMessageDialog(this, "Total tickets booked on " + date + ": " + total);
            } else {
                JOptionPane.showMessageDialog(this, "No tickets found for this date.");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private void viewBookingsByMonth() {
        String month = monthField.getText().trim();

        if (month.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter a month!", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        try (Connection con = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD)) {
            String query = "SELECT COUNT(*) AS total FROM tickets WHERE DATE_FORMAT(travel_date, '%Y-%m') = ?";
            PreparedStatement pst = con.prepareStatement(query);
            pst.setString(1, month);
            ResultSet rs = pst.executeQuery();

            if (rs.next()) {
                int total = rs.getInt("total");
                JOptionPane.showMessageDialog(this, "Total tickets booked in " + month + ": " + total);
            } else {
                JOptionPane.showMessageDialog(this, "No tickets found for this month.");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }


    private void viewPreviousTickets() {
        String username = usernameField.getText().trim();
        if (username.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter your username!", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        try {
            Connection con = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
            String query = "SELECT passenger_name, age, train_name, class, berth, source, destination, travel_date, fare FROM tickets " +
                    "JOIN users ON tickets.user_id = users.id WHERE users.username = ? ORDER BY travel_date DESC";
            PreparedStatement pst = con.prepareStatement(query);
            pst.setString(1, username);
            ResultSet rs = pst.executeQuery();

            StringBuilder ticketHistory = new StringBuilder("Previous Bookings:\n\n");
            while (rs.next()) {
                ticketHistory.append("Passenger: ").append(rs.getString("passenger_name"))
                        .append(" | Age: ").append(rs.getInt("age"))
                        .append(" | Train: ").append(rs.getString("train_name"))
                        .append(" | Class: ").append(rs.getString("class"))
                        .append(" | Berth: ").append(rs.getString("berth"))
                        .append(" | From: ").append(rs.getString("source"))
                        .append(" | To: ").append(rs.getString("destination"))
                        .append(" | Date: ").append(rs.getDate("travel_date"))
                        .append(" | Fare: ₹").append(rs.getInt("fare"))
                        .append("\n--------------------------------------------------\n");
            }

            con.close();

            if (ticketHistory.toString().equals("Previous Bookings:\n\n")) {
                JOptionPane.showMessageDialog(this, "No previous bookings found!", "Info", JOptionPane.INFORMATION_MESSAGE);
            } else {
                JTextArea textArea = new JTextArea(ticketHistory.toString());
                textArea.setEditable(false);
                JScrollPane scrollPane = new JScrollPane(textArea);
                scrollPane.setPreferredSize(new Dimension(400, 300));
                JOptionPane.showMessageDialog(this, scrollPane, "Previous Tickets", JOptionPane.INFORMATION_MESSAGE);
            }

        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Database Error!", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }


    private void updateFare() {
        String source = (String) sourceDropdown.getSelectedItem();
        String destination = (String) destinationDropdown.getSelectedItem();
        String trainClass = (String) classDropdown.getSelectedItem();
        int age;
        try {
            age = Integer.parseInt(ageField.getText().trim());
        } catch (NumberFormatException e) {
            age = -1;
        }

        if (age >= 0 && age <= 5) {
            fareField.setText("0");
            fareField.setEditable(false);
            return;
        }

        if (source.equals(destination)) {
            fareField.setText("0");
            return;
        }

        try {
            Connection con = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
            String query = "SELECT fare FROM fares WHERE source = ? AND destination = ? AND class = ?";
            PreparedStatement pst = con.prepareStatement(query);
            pst.setString(1, source);
            pst.setString(2, destination);
            pst.setString(3, trainClass);
            ResultSet rs = pst.executeQuery();

            if (rs.next()) {
                fareField.setText(String.valueOf(rs.getInt("fare")));
            } else {
                fareField.setText("N/A");
            }

            con.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }


    private long generatePNR() {
        Random rand = new Random();
        return 1000000000L + (long) (rand.nextDouble() * 9000000000L);
    }

    private void bookTicket() {
        String source = (String) sourceDropdown.getSelectedItem();
        String destination = (String) destinationDropdown.getSelectedItem();

        // Check if source and destination are the same
        if (source.equals(destination)) {
            JOptionPane.showMessageDialog(this, "Source and destination cannot be the same!", "Booking Error", JOptionPane.ERROR_MESSAGE);
            return; // Stop further execution
        }


        String username = usernameField.getText().trim();
        String passengerName = passengerNameField.getText().trim();
        String ageText = ageField.getText().trim();
        String train = (String) trainDropdown.getSelectedItem();
        String trainClass = (String) classDropdown.getSelectedItem();
        String berth = (String) berthDropdown.getSelectedItem();
        String fare = fareField.getText();
        String journeyDate = dateField.getText().trim();

        long pnr = generatePNR(); // Generate PNR



        if (username.isEmpty() || passengerName.isEmpty() || ageText.isEmpty() || fare.equals("N/A")) {
            JOptionPane.showMessageDialog(this, "Invalid input!", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (train.equals("No trains available")) {
            JOptionPane.showMessageDialog(this, "No train available,can't book ticket!", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        int age;
        try {
            age = Integer.parseInt(ageText);
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Invalid Age!", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        try {
            Connection con = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
            String userQuery = "SELECT id FROM users WHERE username = ?";
            PreparedStatement userPst = con.prepareStatement(userQuery);
            userPst.setString(1, username);
            ResultSet userRs = userPst.executeQuery();

            if (!userRs.next()) {
                JOptionPane.showMessageDialog(this, "User not found!", "Error", JOptionPane.ERROR_MESSAGE);
                con.close();
                return;
            }

            int userId = userRs.getInt("id");
            String query = "INSERT INTO tickets (user_id, passenger_name, age, train_name, class, berth, source, destination, travel_date, fare,PNR) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?,?)";
            PreparedStatement pst = con.prepareStatement(query);
            pst.setInt(1, userId);
            pst.setString(2, passengerName);
            pst.setInt(3, age);
            pst.setString(4, train);
            pst.setString(5, trainClass);
            pst.setString(6, berth);
            pst.setString(7, source);
            pst.setString(8, destination);
            pst.setString(9, journeyDate);
            pst.setString(10, fare);
            pst.setLong(11, pnr);


            int rows = pst.executeUpdate();
            con.close();

            if (rows > 0) {
                JOptionPane.showMessageDialog(this, "Ticket Booked Successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
                new TicketDetails(passengerName, age, source, destination, train, trainClass, berth, fare,journeyDate,pnr);
            } else {
                JOptionPane.showMessageDialog(this, "Booking Failed!", "Error", JOptionPane.ERROR_MESSAGE);
            }
        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Database Error!", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void initializeTrainRoutes() {
        trainRoutes = new HashMap<>();

        trainRoutes.put("Mumbai-Delhi", Arrays.asList("Rajdhani Express", "Superfast Express"));
        trainRoutes.put("Mumbai-Chennai", Arrays.asList("Chennai Express", "Superfast Express"));
        trainRoutes.put("Delhi-Kolkata", Arrays.asList("Shatabdi Express", "Rajdhani Express"));
        trainRoutes.put("Bangalore-Kolkata", Arrays.asList("Duronto Express", "Superfast Express"));
        // Add more routes as needed
    }

    private void updateTrainDropdown() {
        String source = (String) sourceDropdown.getSelectedItem();
        String destination = (String) destinationDropdown.getSelectedItem();

        if (source != null && destination != null) {
            String routeKey = source + "-" + destination;
            List<String> availableTrains = trainRoutes.getOrDefault(routeKey, new ArrayList<>());

            trainDropdown.removeAllItems();  // Clear previous options
            for (String train : availableTrains) {
                trainDropdown.addItem(train);
            }

            if (availableTrains.isEmpty()) {
                trainDropdown.addItem("No trains available");
            }
        }
    }

    public static void main(String[] args) {

        new RailwayTicketBooking ();
    }

}

//  Custom JPanel to Paint Background Image
class BackgroundPanel extends JPanel {
    private Image backgroundImage;

    public BackgroundPanel(String imagePath) {
        backgroundImage = new ImageIcon(imagePath).getImage();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g.create();
        g2d.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, 0.2f)); // Adjust transparency
        g2d.drawImage(backgroundImage, 0, 0, getWidth(), getHeight(), this);
        g2d.dispose();
    }
}
