import javax.swing.*;
import javax.swing.border.*;
import javax.swing.table.*;
import java.awt.*;
import java.util.List;

public class ViewRecord extends JPanel {

    private Dashboard dashboard;
    private JTable table;
    private DefaultTableModel tableModel;
    private JTextField searchField;
    private JLabel countLabel;

    public ViewRecord(Dashboard dashboard) {
        this.dashboard = dashboard;
        initUI();
        loadData();
    }

    private void initUI() {
        setBackground(new Color(15, 23, 42));
        setLayout(new BorderLayout());
        setBorder(BorderFactory.createEmptyBorder(28, 28, 28, 28));

        // Header
        JPanel header = new JPanel(new BorderLayout());
        header.setOpaque(false);
        header.setBorder(BorderFactory.createEmptyBorder(0, 0, 20, 0));

        JLabel title = new JLabel("📋  View Records");
        title.setFont(new Font("Segoe UI Emoji", Font.BOLD, 22));
        title.setForeground(new Color(248, 250, 252));

        JLabel sub = new JLabel("Browse and search all sales orders");
        sub.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        sub.setForeground(new Color(100, 116, 139));

        JPanel titleBox = new JPanel();
        titleBox.setOpaque(false);
        titleBox.setLayout(new BoxLayout(titleBox, BoxLayout.Y_AXIS));
        titleBox.add(title);
        titleBox.add(sub);

        // Search bar
        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 0));
        searchPanel.setOpaque(false);
        searchField = new JTextField(18);
        searchField.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        searchField.setForeground(new Color(248, 250, 252));
        searchField.setBackground(new Color(30, 41, 59));
        searchField.setCaretColor(new Color(99, 102, 241));
        searchField.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(71, 85, 105)),
                BorderFactory.createEmptyBorder(7, 12, 7, 12)));
        searchField.putClientProperty("JTextField.placeholderText", "Search...");

        JButton searchBtn = makeButton("Search", new Color(99, 102, 241));
        JButton refreshBtn = makeButton("↻ Refresh", new Color(30, 41, 59));

        searchPanel.add(new JLabel("🔍") {{ setFont(new Font("Segoe UI Emoji", Font.PLAIN, 16)); }});
        searchPanel.add(searchField);
        searchPanel.add(searchBtn);
        searchPanel.add(refreshBtn);

        header.add(titleBox, BorderLayout.WEST);
        header.add(searchPanel, BorderLayout.EAST);

        // Table
        String[] columns = {"Order ID", "Customer Name", "Product", "Quantity", "Total Price (₱)", "Delivery Status"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };

        table = new JTable(tableModel);
        table.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        table.setForeground(new Color(203, 213, 225));
        table.setBackground(new Color(22, 32, 50));
        table.setRowHeight(38);
        table.setShowGrid(false);
        table.setIntercellSpacing(new Dimension(0, 1));
        table.setSelectionBackground(new Color(49, 58, 91));
        table.setSelectionForeground(new Color(248, 250, 252));

        // Header style
        JTableHeader th = table.getTableHeader();
        th.setFont(new Font("Segoe UI", Font.BOLD, 12));
        th.setForeground(new Color(100, 116, 139));
        th.setBackground(new Color(15, 23, 42));
        th.setBorder(BorderFactory.createMatteBorder(0, 0, 2, 0, new Color(30, 41, 59)));
        th.setReorderingAllowed(false);

        // Custom renderer for status badges
        table.getColumnModel().getColumn(5).setCellRenderer(new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable t, Object val, boolean sel, boolean focus, int row, int col) {
                JLabel lbl = new JLabel(val != null ? val.toString() : "");
                lbl.setOpaque(true);
                lbl.setFont(new Font("Segoe UI", Font.BOLD, 11));
                lbl.setHorizontalAlignment(SwingConstants.CENTER);
                String status = val != null ? val.toString().toLowerCase() : "";
                if (status.equals("delivered")) {
                    lbl.setBackground(new Color(20, 83, 45));
                    lbl.setForeground(new Color(134, 239, 172));
                } else if (status.equals("pending")) {
                    lbl.setBackground(new Color(78, 52, 0));
                    lbl.setForeground(new Color(253, 224, 71));
                } else {
                    lbl.setBackground(new Color(12, 40, 80));
                    lbl.setForeground(new Color(147, 197, 253));
                }
                if (sel) {
                    lbl.setBackground(new Color(49, 58, 91));
                    lbl.setForeground(Color.WHITE);
                }
                return lbl;
            }
        });

        // Alternating row color
        table.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable t, Object val, boolean sel, boolean focus, int row, int col) {
                Component c = super.getTableCellRendererComponent(t, val, sel, focus, row, col);
                if (!sel) {
                    c.setBackground(row % 2 == 0 ? new Color(22, 32, 50) : new Color(18, 26, 42));
                    c.setForeground(new Color(203, 213, 225));
                }
                ((JLabel)c).setBorder(BorderFactory.createEmptyBorder(0, 12, 0, 12));
                return c;
            }
        });
        // Re-apply status renderer
        table.getColumnModel().getColumn(5).setCellRenderer(new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable t, Object val, boolean sel, boolean focus, int row, int col) {
                JLabel lbl = new JLabel(val != null ? val.toString() : "");
                lbl.setOpaque(true);
                lbl.setFont(new Font("Segoe UI", Font.BOLD, 11));
                lbl.setHorizontalAlignment(SwingConstants.CENTER);
                String status = val != null ? val.toString().toLowerCase() : "";
                if (status.equals("delivered")) { lbl.setBackground(new Color(20,83,45)); lbl.setForeground(new Color(134,239,172)); }
                else if (status.equals("pending")) { lbl.setBackground(new Color(78,52,0)); lbl.setForeground(new Color(253,224,71)); }
                else { lbl.setBackground(new Color(12,40,80)); lbl.setForeground(new Color(147,197,253)); }
                if (sel) { lbl.setBackground(new Color(49,58,91)); lbl.setForeground(Color.WHITE); }
                return lbl;
            }
        });

        JScrollPane scroll = new JScrollPane(table);
        scroll.setBackground(new Color(15, 23, 42));
        scroll.getViewport().setBackground(new Color(22, 32, 50));
        scroll.setBorder(BorderFactory.createLineBorder(new Color(30, 41, 59)));

        // Footer
        JPanel footer = new JPanel(new BorderLayout());
        footer.setOpaque(false);
        footer.setBorder(BorderFactory.createEmptyBorder(12, 0, 0, 0));
        countLabel = new JLabel();
        countLabel.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        countLabel.setForeground(new Color(100, 116, 139));
        footer.add(countLabel, BorderLayout.WEST);

        JPanel actionPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 0));
        actionPanel.setOpaque(false);
        JLabel actionHint = new JLabel("Select a record to edit or delete");
        actionHint.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        actionHint.setForeground(new Color(100, 116, 139));
        JButton editBtn = makeButton("✏ Edit", new Color(59, 130, 246));
        JButton deleteBtn = makeButton("🗑 Delete", new Color(185, 28, 28));
        actionPanel.add(actionHint);
        actionPanel.add(editBtn);
        actionPanel.add(deleteBtn);
        footer.add(actionPanel, BorderLayout.EAST);

        searchBtn.addActionListener(e -> {
            String q = searchField.getText().trim().toLowerCase();
            tableModel.setRowCount(0);
            int count = 0;
            for (String[] r : DatabaseConnection.getAllRecords()) {
                if (r[0].toLowerCase().contains(q) || r[1].toLowerCase().contains(q) ||
                    r[2].toLowerCase().contains(q) || r[5].toLowerCase().contains(q)) {
                    tableModel.addRow(r);
                    count++;
                }
            }
            countLabel.setText("Showing " + count + " result(s) for \"" + q + "\"");
            dashboard.setStatus("Search completed: " + count + " result(s)");
        });

        refreshBtn.addActionListener(e -> { loadData(); countLabel.setText(""); });
        editBtn.addActionListener(e -> editSelectedRecord());
        deleteBtn.addActionListener(e -> deleteSelectedRecord());

        add(header, BorderLayout.NORTH);
        add(scroll, BorderLayout.CENTER);
        add(footer, BorderLayout.SOUTH);

        // Set column widths
        int[] widths = {90, 160, 140, 80, 130, 130};
        for (int i = 0; i < widths.length; i++) {
            table.getColumnModel().getColumn(i).setPreferredWidth(widths[i]);
        }
    }

    private void loadData() {
        tableModel.setRowCount(0);
        List<String[]> records = DatabaseConnection.getAllRecords();
        for (String[] r : records) {
            tableModel.addRow(r);
        }
        dashboard.setStatus("Viewing " + records.size() + " records");
    }

    private void editSelectedRecord() {
        int row = table.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(this, "Please select a record to edit.", "No Selection", JOptionPane.WARNING_MESSAGE);
            return;
        }

        String orderId = String.valueOf(tableModel.getValueAt(row, 0));
        String[] rec = DatabaseConnection.findRecord(orderId);
        if (rec == null) {
            JOptionPane.showMessageDialog(this, "Selected record no longer exists.", "Not Found", JOptionPane.WARNING_MESSAGE);
            loadData();
            return;
        }

        JTextField customerField = new JTextField(rec.length > 1 ? rec[1] : "");
        JTextField productField = new JTextField(rec.length > 2 ? rec[2] : "");
        JTextField quantityField = new JTextField(rec.length > 3 ? rec[3] : "");
        JTextField priceField = new JTextField(rec.length > 4 ? rec[4] : "");
        JComboBox<String> statusCombo = new JComboBox<>(new String[]{"Pending", "In Transit", "Delivered"});
        if (rec.length > 5) {
            statusCombo.setSelectedItem(rec[5]);
        }

        JPanel form = new JPanel(new GridLayout(0, 2, 8, 8));
        form.add(new JLabel("Order ID:"));
        form.add(new JLabel(orderId));
        form.add(new JLabel("Customer Name:"));
        form.add(customerField);
        form.add(new JLabel("Product:"));
        form.add(productField);
        form.add(new JLabel("Quantity:"));
        form.add(quantityField);
        form.add(new JLabel("Total Price:"));
        form.add(priceField);
        form.add(new JLabel("Delivery Status:"));
        form.add(statusCombo);

        int option = JOptionPane.showConfirmDialog(
                this,
                form,
                "Edit Record - " + orderId,
                JOptionPane.OK_CANCEL_OPTION,
                JOptionPane.PLAIN_MESSAGE
        );

        if (option != JOptionPane.OK_OPTION) {
            return;
        }

        String customer = customerField.getText().trim();
        String product = productField.getText().trim();
        String quantity = quantityField.getText().trim();
        String price = priceField.getText().trim();
        String status = String.valueOf(statusCombo.getSelectedItem());

        if (customer.isEmpty() || product.isEmpty() || quantity.isEmpty() || price.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill in all fields.", "Validation Error", JOptionPane.WARNING_MESSAGE);
            return;
        }

        try {
            Integer.parseInt(quantity);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Quantity must be a number.", "Validation Error", JOptionPane.WARNING_MESSAGE);
            return;
        }

        double parsedPrice;
        try {
            parsedPrice = Double.parseDouble(price);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Total Price must be a valid number.", "Validation Error", JOptionPane.WARNING_MESSAGE);
            return;
        }

        String[] updated = {
                orderId,
                customer,
                product,
                quantity,
                String.format("%.2f", parsedPrice),
                status
        };

        if (DatabaseConnection.updateRecord(orderId, updated)) {
            loadData();
            countLabel.setText("");
            dashboard.setStatus("Record updated: " + orderId);
            JOptionPane.showMessageDialog(this, "Record updated successfully.", "Success", JOptionPane.INFORMATION_MESSAGE);
        } else {
            JOptionPane.showMessageDialog(this, "Failed to update record.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void deleteSelectedRecord() {
        int row = table.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(this, "Please select a record to delete.", "No Selection", JOptionPane.WARNING_MESSAGE);
            return;
        }

        String orderId = String.valueOf(tableModel.getValueAt(row, 0));
        int confirm = JOptionPane.showConfirmDialog(
                this,
                "Delete record " + orderId + "? This cannot be undone.",
                "Confirm Delete",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE
        );

        if (confirm != JOptionPane.YES_OPTION) {
            return;
        }

        if (DatabaseConnection.deleteRecord(orderId)) {
            loadData();
            countLabel.setText("");
            dashboard.setStatus("Record deleted: " + orderId);
            JOptionPane.showMessageDialog(this, "Record deleted successfully.", "Deleted", JOptionPane.INFORMATION_MESSAGE);
        } else {
            JOptionPane.showMessageDialog(this, "Failed to delete record.", "Error", JOptionPane.ERROR_MESSAGE);
        }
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
        btn.setFont(new Font("Segoe UI", Font.BOLD, 12));
        btn.setForeground(Color.WHITE);
        btn.setOpaque(false);
        btn.setContentAreaFilled(false);
        btn.setBorderPainted(false);
        btn.setFocusPainted(false);
        btn.setPreferredSize(new Dimension(90, 34));
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        return btn;
    }
}
