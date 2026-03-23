import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;

public class AddRecord extends JPanel {

    private Dashboard dashboard;
    private JTextField orderIdField, customerField, productField, quantityField, priceField;
    private JComboBox<String> statusCombo;

    public AddRecord(Dashboard dashboard) {
        this.dashboard = dashboard;
        initUI();
    }

    private void initUI() {
        setBackground(new Color(15, 23, 42));
        setLayout(new BorderLayout());
        setBorder(BorderFactory.createEmptyBorder(28, 28, 28, 28));

        // Header
        JLabel title = new JLabel("➕  Add New Record");
        title.setFont(new Font("Segoe UI Emoji", Font.BOLD, 22));
        title.setForeground(new Color(248, 250, 252));

        JLabel sub = new JLabel("Fill in the form below to create a new sales order");
        sub.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        sub.setForeground(new Color(100, 116, 139));

        JPanel headerPanel = new JPanel();
        headerPanel.setOpaque(false);
        headerPanel.setLayout(new BoxLayout(headerPanel, BoxLayout.Y_AXIS));
        headerPanel.add(title);
        headerPanel.add(Box.createVerticalStrut(4));
        headerPanel.add(sub);
        headerPanel.add(Box.createVerticalStrut(24));

        // Form card
        JPanel card = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(new Color(22, 32, 50));
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 14, 14);
                g2.setColor(new Color(30, 41, 59));
                g2.setStroke(new BasicStroke(1f));
                g2.drawRoundRect(0, 0, getWidth()-1, getHeight()-1, 14, 14);
            }
        };
        card.setOpaque(false);
        card.setLayout(new GridBagLayout());
        card.setBorder(BorderFactory.createEmptyBorder(28, 32, 28, 32));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 0, 8, 16);
        gbc.anchor = GridBagConstraints.WEST;

        // Auto-generate Order ID
        String autoId = DatabaseConnection.generateOrderId();
        orderIdField   = makeField(autoId);
        orderIdField.setEditable(false);
        orderIdField.setForeground(new Color(100, 116, 139));
        customerField  = makeField("");
        productField   = makeField("");
        quantityField  = makeField("");
        priceField     = makeField("");
        statusCombo    = new JComboBox<>(new String[]{"Pending", "In Transit", "Delivered"});
        styleCombo(statusCombo);

        addFormRow(card, gbc, "Order ID *",       orderIdField, 0);
        addFormRow(card, gbc, "Customer Name *",  customerField, 1);
        addFormRow(card, gbc, "Product *",        productField, 2);
        addFormRow(card, gbc, "Quantity *",       quantityField, 3);
        addFormRow(card, gbc, "Total Price (₱) *", priceField, 4);
        addComboRow(card, gbc, "Delivery Status *", statusCombo, 5);

        // Buttons row
        JPanel btnRow = new JPanel(new FlowLayout(FlowLayout.RIGHT, 12, 0));
        btnRow.setOpaque(false);
        JButton clearBtn = makeButton("Clear", new Color(30, 41, 59));
        JButton saveBtn  = makeButton("Save Record", new Color(99, 102, 241));

        btnRow.add(clearBtn);
        btnRow.add(saveBtn);

        gbc.gridx = 0; gbc.gridy = 6;
        gbc.gridwidth = 2;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(20, 0, 0, 0);
        card.add(btnRow, gbc);

        clearBtn.addActionListener(e -> {
            customerField.setText("");
            productField.setText("");
            quantityField.setText("");
            priceField.setText("");
            statusCombo.setSelectedIndex(0);
            dashboard.setStatus("Form cleared");
        });

        saveBtn.addActionListener(e -> saveRecord());

        add(headerPanel, BorderLayout.NORTH);
        add(card, BorderLayout.CENTER);
    }

    private void addFormRow(JPanel panel, GridBagConstraints gbc, String labelText, JTextField field, int row) {
        gbc.gridwidth = 1;
        gbc.gridx = 0; gbc.gridy = row;
        gbc.fill = GridBagConstraints.NONE;
        gbc.weightx = 0;
        JLabel lbl = new JLabel(labelText);
        lbl.setFont(new Font("Segoe UI", Font.BOLD, 12));
        lbl.setForeground(new Color(148, 163, 184));
        lbl.setPreferredSize(new Dimension(160, 20));
        panel.add(lbl, gbc);

        gbc.gridx = 1; gbc.fill = GridBagConstraints.HORIZONTAL; gbc.weightx = 1;
        panel.add(field, gbc);
    }

    private void addComboRow(JPanel panel, GridBagConstraints gbc, String labelText, JComboBox<?> combo, int row) {
        gbc.gridwidth = 1;
        gbc.gridx = 0; gbc.gridy = row;
        gbc.fill = GridBagConstraints.NONE;
        gbc.weightx = 0;
        JLabel lbl = new JLabel(labelText);
        lbl.setFont(new Font("Segoe UI", Font.BOLD, 12));
        lbl.setForeground(new Color(148, 163, 184));
        lbl.setPreferredSize(new Dimension(160, 20));
        panel.add(lbl, gbc);

        gbc.gridx = 1; gbc.fill = GridBagConstraints.HORIZONTAL; gbc.weightx = 1;
        panel.add(combo, gbc);
    }

    private void saveRecord() {
        String orderId   = orderIdField.getText().trim();
        String customer  = customerField.getText().trim();
        String product   = productField.getText().trim();
        String quantity  = quantityField.getText().trim();
        String price     = priceField.getText().trim();
        String status    = (String) statusCombo.getSelectedItem();

        if (customer.isEmpty() || product.isEmpty() || quantity.isEmpty() || price.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill in all required fields.", "Validation Error", JOptionPane.WARNING_MESSAGE);
            return;
        }
        try { Integer.parseInt(quantity); } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Quantity must be a number.", "Validation Error", JOptionPane.WARNING_MESSAGE);
            return;
        }
        try { Double.parseDouble(price); } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Total Price must be a valid number.", "Validation Error", JOptionPane.WARNING_MESSAGE);
            return;
        }

        String[] record = {orderId, customer, product, quantity, String.format("%.2f", Double.parseDouble(price)), status};
        if (DatabaseConnection.addRecord(record)) {
            JOptionPane.showMessageDialog(this, "✅  Record saved successfully!\nOrder ID: " + orderId, "Success", JOptionPane.INFORMATION_MESSAGE);
            dashboard.setStatus("Record added: " + orderId);
            // Reset form with new auto ID
            orderIdField.setText(DatabaseConnection.generateOrderId());
            customerField.setText("");
            productField.setText("");
            quantityField.setText("");
            priceField.setText("");
            statusCombo.setSelectedIndex(0);
        } else {
            JOptionPane.showMessageDialog(this, "Failed to save record.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private JTextField makeField(String text) {
        JTextField tf = new JTextField(text);
        tf.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        tf.setForeground(new Color(248, 250, 252));
        tf.setBackground(new Color(30, 41, 59));
        tf.setCaretColor(new Color(99, 102, 241));
        tf.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(51, 65, 85)),
                BorderFactory.createEmptyBorder(9, 12, 9, 12)));
        tf.setPreferredSize(new Dimension(320, 40));
        return tf;
    }

    private void styleCombo(JComboBox<?> combo) {
        combo.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        combo.setForeground(new Color(248, 250, 252));
        combo.setBackground(new Color(30, 41, 59));
        combo.setPreferredSize(new Dimension(320, 40));
        combo.setBorder(BorderFactory.createLineBorder(new Color(51, 65, 85)));
    }

    private JButton makeButton(String text, Color bg) {
        JButton btn = new JButton(text) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(getModel().isRollover() ? bg.brighter() : bg);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 8, 8);
                super.paintComponent(g);
                g2.dispose();
            }
        };
        btn.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btn.setForeground(Color.WHITE);
        btn.setOpaque(false);
        btn.setContentAreaFilled(false);
        btn.setBorderPainted(false);
        btn.setFocusPainted(false);
        btn.setPreferredSize(new Dimension(text.length() > 6 ? 130 : 90, 40));
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        return btn;
    }
}
