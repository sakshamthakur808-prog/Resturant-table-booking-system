package com.restaurantbooking.ui;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.sql.SQLException;
import java.util.List;

import javax.swing.JButton;
import javax.swing.Icon;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTabbedPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;
import javax.swing.table.DefaultTableModel;

import com.restaurantbooking.controller.BookingController;

public class MainFrame extends JFrame {
    private static final long serialVersionUID = 1L;

    private final BookingController controller;

    private JTextField nameField;
    private JTextField phoneField;
    private JTextField dateField;
    private JTextField timeField;
    private JTextField peopleField;

    private JTextField reservationIdField;

    private JTextField tableIdField;
    private JTextField tableCapacityField;
    private JComboBox<String> tableStatusCombo;

    private DefaultTableModel reservationTableModel;

    // Color scheme
    private static final Color PRIMARY_COLOR = new Color(220, 20, 60);      // Crimson red
    private static final Color SECONDARY_COLOR = new Color(255, 165, 0);    // Orange
    private static final Color ACCENT_COLOR = new Color(34, 139, 34);       // Forest green
    private static final Color LIGHT_BG = Color.BLACK;                      // Black background
    private static final Color DARK_TEXT = Color.WHITE;                     // White text

    public MainFrame() {
        this.controller = new BookingController();
        initializeUi();
    }

    private void initializeUi() {
        setTitle("🍽️ Culture Cafe - Restaurant Table Booking System");
        setSize(1000, 750);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        getContentPane().setBackground(LIGHT_BG);

        // Create header panel with restaurant branding
        JPanel headerPanel = new JPanel();
        headerPanel.setBackground(PRIMARY_COLOR);
        headerPanel.setPreferredSize(new Dimension(1000, 80));
        
        JLabel headerLabel = new JLabel("🍽️ CULTURE CAFE");
        headerLabel.setFont(new Font("Arial", Font.BOLD, 32));
        headerLabel.setForeground(Color.WHITE);
        headerLabel.setHorizontalAlignment(JLabel.CENTER);
        
        JLabel subtitleLabel = new JLabel("Fine Dining Reservation System");
        subtitleLabel.setFont(new Font("Arial", Font.ITALIC, 14));
        subtitleLabel.setForeground(new Color(220, 220, 220));
        subtitleLabel.setHorizontalAlignment(JLabel.CENTER);
        
        headerPanel.setLayout(new java.awt.GridLayout(2, 1));
        headerPanel.add(headerLabel);
        headerPanel.add(subtitleLabel);

        JTabbedPane tabs = new JTabbedPane();
        tabs.setFont(new Font("Arial", Font.BOLD, 12));
        tabs.setBackground(LIGHT_BG);
        tabs.setForeground(DARK_TEXT);
        
        tabs.addTab(null, createBookingPanel());
        tabs.setTabComponentAt(0, createTabLabel("📅", "Book Table"));
        
        tabs.addTab(null, createCancelPanel());
        tabs.setTabComponentAt(1, createTabLabel("❌", "Cancel Booking"));
        
        tabs.addTab(null, createTableManagementPanel());
        tabs.setTabComponentAt(2, createTabLabel("🏪", "Table Management"));
        
        tabs.addTab(null, createViewReservationsPanel());
        tabs.setTabComponentAt(3, createTabLabel("📋", "View Reservations"));

        add(headerPanel, BorderLayout.NORTH);
        add(tabs, BorderLayout.CENTER);
    }

    private JPanel createBookingPanel() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(LIGHT_BG);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel titleLabel = new JLabel("Book Your Table");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 18));
        titleLabel.setForeground(PRIMARY_COLOR);
        
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        panel.add(titleLabel, gbc);
        gbc.gridwidth = 1;

        nameField = createStyledTextField(20);
        phoneField = createStyledTextField(20);
        dateField = createStyledTextField(20);
        timeField = createStyledTextField(20);
        peopleField = createStyledTextField(20);

        dateField.setText("2026-04-04");
        timeField.setText("19:30");

        int row = 1;
        addStyledFormRow(panel, gbc, row++, "👤 Name:", nameField);
        addStyledFormRow(panel, gbc, row++, "📞 Phone:", phoneField);
        addStyledFormRow(panel, gbc, row++, "📅 Date (YYYY-MM-DD):", dateField);
        addStyledFormRow(panel, gbc, row++, "⏰ Time (HH:MM):", timeField);
        addStyledFormRow(panel, gbc, row++, "👥 Number of People:", peopleField);

        JButton bookButton = createStyledButton("Book Table", PRIMARY_COLOR);
        bookButton.addActionListener(e -> onBookTable());

        gbc.gridx = 1;
        gbc.gridy = row;
        gbc.insets = new Insets(20, 10, 10, 10);
        panel.add(bookButton, gbc);

        return panel;
    }

    private JPanel createCancelPanel() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(LIGHT_BG);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel titleLabel = new JLabel("Cancel Your Reservation");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 18));
        titleLabel.setForeground(PRIMARY_COLOR);
        
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        panel.add(titleLabel, gbc);
        gbc.gridwidth = 1;

        reservationIdField = createStyledTextField(20);
        addStyledFormRow(panel, gbc, 1, "🎫 Reservation ID:", reservationIdField);

        JButton cancelButton = createStyledButton("Cancel Booking", new Color(220, 20, 60));
        cancelButton.addActionListener(e -> onCancelBooking());

        gbc.gridx = 1;
        gbc.gridy = 2;
        gbc.insets = new Insets(20, 10, 10, 10);
        panel.add(cancelButton, gbc);

        return panel;
    }

    private JPanel createTableManagementPanel() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(LIGHT_BG);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel titleLabel = new JLabel("Manage Tables");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 18));
        titleLabel.setForeground(PRIMARY_COLOR);
        
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        panel.add(titleLabel, gbc);
        gbc.gridwidth = 1;

        tableIdField = createStyledTextField(20);
        tableCapacityField = createStyledTextField(20);
        tableStatusCombo = new JComboBox<>(new String[] { "AVAILABLE", "UNAVAILABLE" });
        tableStatusCombo.setFont(new Font("Arial", Font.PLAIN, 12));
        tableStatusCombo.setBackground(new Color(20, 20, 20));
        tableStatusCombo.setForeground(DARK_TEXT);

        addStyledFormRow(panel, gbc, 1, "🏪 Table ID:", tableIdField);
        addStyledFormRow(panel, gbc, 2, "👥 Capacity:", tableCapacityField);

        gbc.gridx = 0;
        gbc.gridy = 3;
        JLabel statusLabel = new JLabel("📊 Status:");
        statusLabel.setFont(new Font("Arial", Font.PLAIN, 12));
        statusLabel.setForeground(DARK_TEXT);
        panel.add(statusLabel, gbc);
        gbc.gridx = 1;
        panel.add(tableStatusCombo, gbc);

        JButton addTableButton = createStyledButton("Add Table", ACCENT_COLOR);
        addTableButton.addActionListener(e -> onAddTable());

        gbc.gridx = 1;
        gbc.gridy = 4;
        gbc.insets = new Insets(20, 10, 10, 10);
        panel.add(addTableButton, gbc);

        return panel;
    }

    private JPanel createViewReservationsPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(LIGHT_BG);

        reservationTableModel = new DefaultTableModel(
                new String[] { "Reservation ID", "Customer", "Phone", "Table ID", "Date", "Time", "Status" }, 0) {
            private static final long serialVersionUID = 1L;

            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        JTable reservationTable = new JTable(reservationTableModel);
        reservationTable.setPreferredScrollableViewportSize(new Dimension(950, 500));
        reservationTable.setFont(new Font("Arial", Font.PLAIN, 11));
        reservationTable.setRowHeight(25);
        reservationTable.setBackground(LIGHT_BG);
        reservationTable.setForeground(DARK_TEXT);
        reservationTable.setGridColor(Color.DARK_GRAY);
        reservationTable.getTableHeader().setFont(new Font("Arial", Font.BOLD, 12));
        reservationTable.getTableHeader().setBackground(PRIMARY_COLOR);
        reservationTable.getTableHeader().setForeground(Color.WHITE);

        JButton refreshButton = createStyledButton("📋 View Reservations", SECONDARY_COLOR);
        refreshButton.addActionListener(e -> loadReservations());

        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        topPanel.setBackground(LIGHT_BG);
        topPanel.add(refreshButton);

        panel.add(topPanel, BorderLayout.NORTH);
        panel.add(new JScrollPane(reservationTable), BorderLayout.CENTER);

        return panel;
    }

    private JButton createStyledButton(String text, Color bgColor) {
        JButton button = new JButton(text);
        button.setFont(new Font("Arial", Font.BOLD, 12));
        button.setBackground(bgColor);
        button.setForeground(Color.WHITE);
        button.setBorderPainted(false);
        button.setFocusPainted(false);
        button.setPreferredSize(new Dimension(140, 35));
        button.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        button.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                button.setBackground(new Color(Math.max(0, bgColor.getRed() - 30), 
                    Math.max(0, bgColor.getGreen() - 30), 
                    Math.max(0, bgColor.getBlue() - 30)));
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                button.setBackground(bgColor);
            }
        });
        return button;
    }

    private JLabel createTabLabel(String iconText, String title) {
        JLabel tabLabel = new JLabel(title);
        tabLabel.setFont(new Font("Arial", Font.BOLD, 12));
        tabLabel.setForeground(DARK_TEXT);
        tabLabel.setIcon(new TextIcon(iconText, new Font("Arial", Font.BOLD, 14), DARK_TEXT));
        tabLabel.setIconTextGap(6);
        return tabLabel;
    }

    private static class TextIcon implements Icon {
        private final String text;
        private final Font font;
        private final Color color;
        private final int width;
        private final int height;

        public TextIcon(String text, Font font, Color color) {
            this.text = text;
            this.font = font;
            this.color = color;
            java.awt.FontMetrics metrics = new javax.swing.JLabel().getFontMetrics(font);
            this.width = metrics.stringWidth(text);
            this.height = metrics.getHeight();
        }

        @Override
        public int getIconWidth() {
            return width;
        }

        @Override
        public int getIconHeight() {
            return height;
        }

        @Override
        public void paintIcon(java.awt.Component c, java.awt.Graphics g, int x, int y) {
            g.setColor(color);
            g.setFont(font);
            int textY = y + g.getFontMetrics().getAscent();
            g.drawString(text, x, textY);
        }
    }

    private JTextField createStyledTextField(int columns) {
        JTextField field = new JTextField(columns);
        field.setFont(new Font("Arial", Font.PLAIN, 12));
        field.setBackground(new Color(20, 20, 20));
        field.setForeground(DARK_TEXT);
        field.setBorder(javax.swing.BorderFactory.createLineBorder(Color.GRAY, 2));
        return field;
    }

    private void onBookTable() {
        String message = controller.bookTable(
                nameField.getText(),
                phoneField.getText(),
                dateField.getText(),
                timeField.getText(),
                peopleField.getText());

        JOptionPane.showMessageDialog(this, message);
        if (message.startsWith("Booking confirmed!")) {
            clearBookingForm();
            loadReservations();
        }
    }

    private void onCancelBooking() {
        String message = controller.cancelReservation(reservationIdField.getText());
        JOptionPane.showMessageDialog(this, message);
        if (message.contains("cancelled successfully")) {
            reservationIdField.setText("");
            loadReservations();
        }
    }

    private void onAddTable() {
        String selectedStatus = (String) tableStatusCombo.getSelectedItem();
        String message = controller.addTable(tableIdField.getText(), tableCapacityField.getText(), selectedStatus);
        JOptionPane.showMessageDialog(this, message);
        if (message.equals("Table added successfully.")) {
            tableIdField.setText("");
            tableCapacityField.setText("");
        }
    }

    private void loadReservations() {
        reservationTableModel.setRowCount(0);
        try {
            List<String> reservations = controller.getAllReservations();
            for (String reservation : reservations) {
                String[] parts = reservation.split("\\|");
                Object[] row = new Object[7];
                row[0] = parts[0].replace("ID:", "").trim();
                row[1] = parts[1].replace("Customer:", "").trim().replaceAll("\\(.+\\)$", "").trim();
                row[2] = parts[1].replaceAll("^.*\\((.+)\\)$", "$1").trim();
                row[3] = parts[2].replace("Table:", "").trim();
                row[4] = parts[3].replace("Date:", "").trim();
                row[5] = parts[4].replace("Time:", "").trim();
                row[6] = parts[5].replace("Status:", "").trim();
                reservationTableModel.addRow(row);
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Database error while loading reservations: " + e.getMessage());
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Unexpected error while loading reservations: " + e.getMessage());
        }
    }

    private void clearBookingForm() {
        nameField.setText("");
        phoneField.setText("");
        peopleField.setText("");
    }

    private void addStyledFormRow(JPanel panel, GridBagConstraints gbc, int row, String label, JTextField field) {
        gbc.gridx = 0;
        gbc.gridy = row;
        JLabel labelComp = new JLabel(label);
        labelComp.setFont(new Font("Arial", Font.PLAIN, 12));
        labelComp.setForeground(DARK_TEXT);
        panel.add(labelComp, gbc);

        gbc.gridx = 1;
        panel.add(field, gbc);
    }

    public static void launch() {
        SwingUtilities.invokeLater(() -> {
            MainFrame frame = new MainFrame();
            frame.setVisible(true);
        });
    }
}
