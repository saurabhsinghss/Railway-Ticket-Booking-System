import javax.swing.*;
import java.awt.*;

class TicketDetails extends JFrame {
    public TicketDetails(String name, int age, String source, String destination, String train, String trainClass, String berth, String fare,String journeyDate,long pnr) {
        setTitle("Ticket Details");
        setSize(400, 400);
        setLayout(new BorderLayout()); // Use BorderLayout for better organization

        // Load Indian Railways Logo
        ImageIcon logoIcon = new ImageIcon("src/images/logo1.jpg"); // Ensure logo.png is in the project directory
        Image scaledImage = logoIcon.getImage().getScaledInstance(120, 80, Image.SCALE_SMOOTH); // Resize logo
        logoIcon = new ImageIcon(scaledImage);
        JLabel logoLabel = new JLabel(logoIcon);

        // Top Panel for Logo
        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        topPanel.setBackground(Color.WHITE);
        topPanel.add(logoLabel);

        // Panel for Ticket Information
        JPanel detailsPanel = new JPanel();
        detailsPanel.setLayout(new GridLayout(9, 1, 5, 5)); // Adds spacing
        detailsPanel.setBackground(Color.WHITE); // White background for clear visibility

        // Adding Ticket Information
        detailsPanel.add(new JLabel("Passenger Name: " + name));
        detailsPanel.add(new JLabel("Age: " + age));
        detailsPanel.add(new JLabel("Source: " + source));
        detailsPanel.add(new JLabel("Destination: " + destination));
        detailsPanel.add(new JLabel("PNR: " + pnr)); // Add PNR
        detailsPanel.add(new JLabel("Train: " + train));
        detailsPanel.add(new JLabel("Class: " + trainClass));
        detailsPanel.add(new JLabel("Berth: " + berth));
        detailsPanel.add(new JLabel("Fare: ₹" + fare));
        detailsPanel.add(new JLabel("Journey Date: " + journeyDate));

        // Adding slogan "Shubh Yatra"
        JLabel sloganLabel = new JLabel("🚆 Shubh Yatra 🚆", SwingConstants.CENTER);
        sloganLabel.setFont(new Font("Serif", Font.BOLD, 16));
        sloganLabel.setForeground(Color.ORANGE);
        detailsPanel.add(sloganLabel);

        // Add components to Frame
        add(topPanel, BorderLayout.NORTH); // Logo at top
        add(detailsPanel, BorderLayout.CENTER); // Ticket details in center

        setVisible(true);
    }
}
