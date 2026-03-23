import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.awt.event.*;
import java.util.List;

public class Dashboard extends JFrame {

    private JPanel contentArea;
    private JLabel statusLabel;

    public Dashboard() {
        initUI();
    }

    private void initUI() {
        setTitle("Sales & Delivery System — Dashboard");
        setSize(960, 640);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setMinimumSize(new Dimension(800, 520));

        // Root
        JPanel root = new JPanel(new BorderLayout());
        root.setBackground(new Color(15, 23, 42));

        // --- SIDEBAR ---
        JPanel sidebar = new JPanel();
        sidebar.setPreferredSize(new Dimension(220, 0));
        sidebar.setBackground(new Color(15, 23, 42));
        sidebar.setLayout(new BoxLayout(sidebar, BoxLayout.Y_AXIS));
        sidebar.setBorder(BorderFactory.createMatteBorder(0, 0, 0, 1, new Color(30, 41, 59)));

        JLabel logoIcon = new JLabel("📦", SwingConstants.CENTER);
        logoIcon.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 32));
        logoIcon.setAlignmentX(Component.CENTER_ALIGNMENT);
        logoIcon.setBorder(BorderFactory.createEmptyBorder(28, 0, 4, 0));

        JLabel logoText = new JLabel("SalesTrack", SwingConstants.CENTER);
        logoText.setFont(new Font("Segoe UI", Font.BOLD, 18));
        logoText.setForeground(new Color(99, 102, 241));
        logoText.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel logoSub = new JLabel("Delivery System", SwingConstants.CENTER);
        logoSub.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        logoSub.setForeground(new Color(100, 116, 139));
        logoSub.setAlignmentX(Component.CENTER_ALIGNMENT);

        sidebar.add(logoIcon);
        sidebar.add(logoText);
        sidebar.add(logoSub);
        sidebar.add(Box.createVerticalStrut(24));


        String[][] navItems = {
            {"🏠", "Dashboard", "home"},
            {"➕", "Add Record", "add"},
            {"🔍", "View Records", "view"},
        };

        for (String[] item : navItems) {
            sidebar.add(makeNavButton(item[0], item[1], item[2]));
        }

        sidebar.add(Box.createVerticalGlue());


        JButton logoutBtn = makeNavButton("🚪", "Logout", "logout");
        sidebar.add(logoutBtn);
        sidebar.add(Box.createVerticalStrut(16));

        // --- CONTENT ---
        contentArea = new JPanel(new BorderLayout());
        contentArea.setBackground(new Color(15, 23, 42));

        // --- STATUS BAR ---
        JPanel statusBar = new JPanel(new FlowLayout(FlowLayout.LEFT, 16, 6));
        statusBar.setBackground(new Color(15, 23, 42));
        statusBar.setBorder(BorderFactory.createMatteBorder(1, 0, 0, 0, new Color(30, 41, 59)));
        statusLabel = new JLabel("Ready");
        statusLabel.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        statusLabel.setForeground(new Color(100, 116, 139));
        statusBar.add(statusLabel);

        root.add(sidebar, BorderLayout.WEST);
        root.add(contentArea, BorderLayout.CENTER);
        root.add(statusBar, BorderLayout.SOUTH);

        setContentPane(root);
        showHome();
    }

    private JLabel makeDividerLabel(String text) {
        JLabel lbl = new JLabel("  " + text);
        lbl.setFont(new Font("Segoe UI", Font.BOLD, 10));
        lbl.setForeground(new Color(71, 85, 105));
        lbl.setMaximumSize(new Dimension(220, 28));
        lbl.setBorder(BorderFactory.createEmptyBorder(8, 12, 4, 12));
        return lbl;
    }

    private JButton makeNavButton(String icon, String label, String action) {
        JButton btn = new JButton(icon + "  " + label) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                if (getModel().isRollover() || getModel().isPressed()) {
                    g2.setColor(new Color(30, 41, 59));
                    g2.fillRoundRect(8, 2, getWidth() - 16, getHeight() - 4, 8, 8);
                }
                super.paintComponent(g);
                g2.dispose();
            }
        };
        btn.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 13));
        btn.setForeground(new Color(203, 213, 225));
        btn.setOpaque(false);
        btn.setContentAreaFilled(false);
        btn.setBorderPainted(false);
        btn.setFocusPainted(false);
        btn.setHorizontalAlignment(SwingConstants.LEFT);
        btn.setMaximumSize(new Dimension(220, 42));
        btn.setAlignmentX(Component.CENTER_ALIGNMENT);
        btn.setBorder(BorderFactory.createEmptyBorder(6, 20, 6, 12));
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

        btn.addActionListener(e -> {
            switch (action) {
                case "home":   showHome(); break;
                case "add":    showPanel(new AddRecord(this)); break;
                case "view":   showPanel(new ViewRecord(this)); break;
                case "logout": logout(); break;
            }
        });
        return btn;
    }

    public void showPanel(JPanel panel) {
        contentArea.removeAll();
        contentArea.add(panel, BorderLayout.CENTER);
        contentArea.revalidate();
        contentArea.repaint();
    }

    public void setStatus(String msg) {
        statusLabel.setText(msg);
    }

    private void showHome() {
        JPanel home = new JPanel(new BorderLayout());
        home.setBackground(new Color(15, 23, 42));
        home.setBorder(BorderFactory.createEmptyBorder(32, 32, 32, 32));

        // Header
        JLabel hdr = new JLabel("Dashboard Overview");
        hdr.setFont(new Font("Segoe UI", Font.BOLD, 26));
        hdr.setForeground(new Color(248, 250, 252));

        JLabel subHdr = new JLabel("Sales & Delivery Management System");
        subHdr.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        subHdr.setForeground(new Color(100, 116, 139));

        JPanel headerPanel = new JPanel();
        headerPanel.setOpaque(false);
        headerPanel.setLayout(new BoxLayout(headerPanel, BoxLayout.Y_AXIS));
        headerPanel.add(hdr);
        headerPanel.add(Box.createVerticalStrut(4));
        headerPanel.add(subHdr);
        headerPanel.add(Box.createVerticalStrut(28));

        // Stats row
        List<String[]> records = DatabaseConnection.getAllRecords();
        long delivered = records.stream().filter(r -> r.length > 5 && r[5].equalsIgnoreCase("Delivered")).count();
        long pending   = records.stream().filter(r -> r.length > 5 && r[5].equalsIgnoreCase("Pending")).count();
        long transit   = records.stream().filter(r -> r.length > 5 && r[5].toLowerCase().contains("transit")).count();
        double total   = records.stream().mapToDouble(r -> { try { return Double.parseDouble(r[4]); } catch (Exception e) { return 0; } }).sum();

        JPanel statsRow = new JPanel(new GridLayout(1, 4, 16, 0));
        statsRow.setOpaque(false);
        statsRow.add(makeStatCard("📋", "Total Orders",   String.valueOf(records.size()), new Color(99, 102, 241)));
        statsRow.add(makeStatCard("✅", "Delivered",       String.valueOf(delivered),      new Color(34, 197, 94)));
        statsRow.add(makeStatCard("⏳", "Pending",         String.valueOf(pending),         new Color(234, 179, 8)));
        statsRow.add(makeStatCard("🚚", "In Transit",      String.valueOf(transit),         new Color(59, 130, 246)));

        // Revenue card
        JPanel revenueCard = makeRevenueCard(total);

        // Analytics visualizations
        JPanel analyticsRow1 = new JPanel(new GridLayout(1, 2, 16, 0));
        analyticsRow1.setOpaque(false);
        analyticsRow1.setBorder(BorderFactory.createEmptyBorder(16, 0, 0, 0));
        analyticsRow1.add(makeStatusDistributionChart(records, delivered, pending, transit));
        analyticsRow1.add(makeAvgOrderChart(records, total));

        JPanel analyticsRow2 = new JPanel(new GridLayout(1, 1, 16, 0));
        analyticsRow2.setOpaque(false);
        analyticsRow2.setBorder(BorderFactory.createEmptyBorder(16, 0, 0, 0));
        analyticsRow2.add(makeTopProductsChart(records));

        JPanel recentTransactionsPanel = makeRecentTransactionsPanel(records);
        recentTransactionsPanel.setBorder(BorderFactory.createEmptyBorder(16, 0, 0, 0));

        JPanel centerPanel = new JPanel();
        centerPanel.setOpaque(false);
        centerPanel.setLayout(new BoxLayout(centerPanel, BoxLayout.Y_AXIS));
        centerPanel.add(statsRow);
        centerPanel.add(Box.createVerticalStrut(16));
        centerPanel.add(revenueCard);
        centerPanel.add(analyticsRow1);
        centerPanel.add(analyticsRow2);
        centerPanel.add(recentTransactionsPanel);

        JScrollPane homeScroll = new JScrollPane(centerPanel);
        homeScroll.setBorder(null);
        homeScroll.setOpaque(false);
        homeScroll.getViewport().setOpaque(false);
        homeScroll.getVerticalScrollBar().setUnitIncrement(14);
        homeScroll.setHorizontalScrollBarPolicy(ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);

        home.add(headerPanel, BorderLayout.NORTH);
        home.add(homeScroll, BorderLayout.CENTER);

        showPanel(home);
        setStatus("Dashboard loaded — " + records.size() + " total orders");
    }

    private JPanel makeStatCard(String icon, String label, String value, Color accent) {
        JPanel card = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(new Color(30, 41, 59));
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 14, 14);
                g2.setColor(new Color(accent.getRed(), accent.getGreen(), accent.getBlue(), 60));
                g2.setStroke(new BasicStroke(1.5f));
                g2.drawRoundRect(0, 0, getWidth()-1, getHeight()-1, 14, 14);
                // accent top bar
                g2.setColor(accent);
                g2.fillRoundRect(0, 0, getWidth(), 4, 4, 4);
            }
        };
        card.setOpaque(false);
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JLabel ic = new JLabel(icon);
        ic.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 26));
        JLabel val = new JLabel(value);
        val.setFont(new Font("Segoe UI", Font.BOLD, 30));
        val.setForeground(new Color(248, 250, 252));
        JLabel lbl = new JLabel(label);
        lbl.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        lbl.setForeground(new Color(100, 116, 139));

        card.add(ic);
        card.add(Box.createVerticalStrut(8));
        card.add(val);
        card.add(lbl);
        return card;
    }

    private JPanel makeRevenueCard(double total) {
        JPanel card = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                GradientPaint gp = new GradientPaint(0, 0, new Color(99,102,241,40), getWidth(), 0, new Color(59,130,246,40));
                g2.setPaint(gp);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 14, 14);
                g2.setColor(new Color(99,102,241,80));
                g2.setStroke(new BasicStroke(1f));
                g2.drawRoundRect(0, 0, getWidth()-1, getHeight()-1, 14, 14);
            }
        };
        card.setOpaque(false);
        card.setLayout(new FlowLayout(FlowLayout.LEFT, 24, 14));

        JLabel ic = new JLabel("💰");
        ic.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 28));
        JLabel lbl = new JLabel("Total Revenue:");
        lbl.setFont(new Font("Segoe UI", Font.BOLD, 14));
        lbl.setForeground(new Color(148, 163, 184));
        JLabel val = new JLabel(String.format("₱ %,.2f", total));
        val.setFont(new Font("Segoe UI", Font.BOLD, 28));
        val.setForeground(new Color(99, 102, 241));

        card.add(ic); card.add(lbl); card.add(val);
        return card;
    }

    private JPanel makeStatusDistributionChart(List<String[]> records, long delivered, long pending, long transit) {
        JPanel card = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(new Color(30, 41, 59));
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 14, 14);
                g2.setColor(new Color(71, 85, 105));
                g2.setStroke(new BasicStroke(1f));
                g2.drawRoundRect(0, 0, getWidth()-1, getHeight()-1, 14, 14);
            }
        };
        card.setOpaque(false);
        card.setLayout(new BorderLayout());
        card.setBorder(BorderFactory.createEmptyBorder(16, 16, 16, 16));

        JLabel title = new JLabel("📊 Order Status Distribution");
        title.setFont(new Font("Segoe UI", Font.BOLD, 13));
        title.setForeground(new Color(203, 213, 225));

        JPanel chartArea = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

                int barHeight = 16;
                int barY = 10;
                int maxWidth = getWidth() - 120;
                long total = records.size();
                if (total == 0) total = 1;

                int delW = (int) ((delivered / (double) total) * maxWidth);
                int pendW = (int) ((pending / (double) total) * maxWidth);
                int trW = (int) ((transit / (double) total) * maxWidth);

                g2.setColor(new Color(34, 197, 94));
                g2.fillRoundRect(10, barY, delW, barHeight, 4, 4);
                g2.setColor(new Color(234, 179, 8));
                g2.fillRoundRect(10 + delW, barY, pendW, barHeight, 4, 4);
                g2.setColor(new Color(59, 130, 246));
                g2.fillRoundRect(10 + delW + pendW, barY, trW, barHeight, 4, 4);

                g2.setColor(new Color(203, 213, 225));
                g2.setFont(new Font("Segoe UI", Font.BOLD, 11));
                g2.drawString("✅ " + delivered, 10, barY + 40);
                g2.drawString("⏳ " + pending, 10 + delW, barY + 40);
                g2.drawString("🚚 " + transit, 10 + delW + pendW, barY + 40);
            }
        };
        chartArea.setOpaque(false);
        chartArea.setPreferredSize(new Dimension(0, 70));

        card.add(title, BorderLayout.NORTH);
        card.add(chartArea, BorderLayout.CENTER);
        return card;
    }

    private JPanel makeAvgOrderChart(List<String[]> records, double total) {
        JPanel card = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(new Color(30, 41, 59));
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 14, 14);
                g2.setColor(new Color(71, 85, 105));
                g2.setStroke(new BasicStroke(1f));
                g2.drawRoundRect(0, 0, getWidth()-1, getHeight()-1, 14, 14);
            }
        };
        card.setOpaque(false);
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBorder(BorderFactory.createEmptyBorder(16, 16, 16, 16));

        JLabel title = new JLabel("💹 Average Order Value");
        title.setFont(new Font("Segoe UI", Font.BOLD, 13));
        title.setForeground(new Color(203, 213, 225));
        title.setAlignmentX(Component.LEFT_ALIGNMENT);

        double avgOrder = records.size() > 0 ? total / records.size() : 0;
        JLabel value = new JLabel(String.format("₱ %,.2f", avgOrder));
        value.setFont(new Font("Segoe UI", Font.BOLD, 24));
        value.setForeground(new Color(99, 102, 241));
        value.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel percent = new JLabel("per transaction");
        percent.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        percent.setForeground(new Color(100, 116, 139));
        percent.setAlignmentX(Component.LEFT_ALIGNMENT);

        card.add(title);
        card.add(Box.createVerticalStrut(8));
        card.add(value);
        card.add(percent);
        return card;
    }

    private JPanel makeTopProductsChart(List<String[]> records) {
        JPanel card = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(new Color(30, 41, 59));
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 14, 14);
                g2.setColor(new Color(71, 85, 105));
                g2.setStroke(new BasicStroke(1f));
                g2.drawRoundRect(0, 0, getWidth()-1, getHeight()-1, 14, 14);
            }
        };
        card.setOpaque(false);
        card.setLayout(new BorderLayout());
        card.setBorder(BorderFactory.createEmptyBorder(16, 16, 16, 16));

        JLabel title = new JLabel("🏆 Top Products");
        title.setFont(new Font("Segoe UI", Font.BOLD, 13));
        title.setForeground(new Color(203, 213, 225));

        java.util.Map<String, Integer> productCount = new java.util.HashMap<>();
        for (String[] r : records) {
            if (r.length > 2) {
                String product = r[2];
                productCount.put(product, productCount.getOrDefault(product, 0) + 1);
            }
        }

        JPanel listPanel = new JPanel();
        listPanel.setOpaque(false);
        listPanel.setLayout(new BoxLayout(listPanel, BoxLayout.Y_AXIS));

        productCount.entrySet().stream()
                .sorted((a, b) -> b.getValue().compareTo(a.getValue()))
                .limit(3)
                .forEach(entry -> {
                    JLabel item = new JLabel("• " + entry.getKey() + " (" + entry.getValue() + ")");
                    item.setFont(new Font("Segoe UI", Font.PLAIN, 11));
                    item.setForeground(new Color(203, 213, 225));
                    listPanel.add(item);
                });

        if (listPanel.getComponentCount() == 0) {
            JLabel empty = new JLabel("No data");
            empty.setFont(new Font("Segoe UI", Font.PLAIN, 11));
            empty.setForeground(new Color(100, 116, 139));
            listPanel.add(empty);
        }

        card.add(title, BorderLayout.NORTH);
        card.add(listPanel, BorderLayout.CENTER);
        return card;
    }

    private JPanel makeRecentTransactionsPanel(List<String[]> records) {
        JPanel card = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(new Color(30, 41, 59));
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 14, 14);
                g2.setColor(new Color(71, 85, 105));
                g2.setStroke(new BasicStroke(1f));
                g2.drawRoundRect(0, 0, getWidth()-1, getHeight()-1, 14, 14);
            }
        };
        card.setOpaque(false);
        card.setLayout(new BorderLayout());
        card.setPreferredSize(new Dimension(0, 300));
        card.setMaximumSize(new Dimension(Integer.MAX_VALUE, 300));
        card.setBorder(BorderFactory.createEmptyBorder(16, 16, 16, 16));

        JLabel title = new JLabel("🕘 Recent Transactions History");
        title.setFont(new Font("Segoe UI", Font.BOLD, 15));
        title.setForeground(new Color(203, 213, 225));

        JPanel list = new JPanel();
        list.setOpaque(false);
        list.setLayout(new BoxLayout(list, BoxLayout.Y_AXIS));

        int added = 0;
        for (int i = records.size() - 1; i >= 0 && added < 8; i--) {
            String[] r = records.get(i);
            if (r.length < 6) {
                continue;
            }

            JPanel row = new JPanel(new BorderLayout());
            row.setOpaque(false);
            row.setBorder(BorderFactory.createEmptyBorder(6, 0, 6, 0));

            JLabel left = new JLabel(String.format("%s  |  %s  |  %s x%s", r[0], r[1], r[2], r[3]));
            left.setFont(new Font("Segoe UI", Font.PLAIN, 13));
            left.setForeground(new Color(226, 232, 240));

            JLabel right = new JLabel(String.format("%s   (₱ %s)", r[5], r[4]));
            right.setFont(new Font("Segoe UI", Font.BOLD, 12));
            right.setForeground(new Color(148, 163, 184));

            row.add(left, BorderLayout.WEST);
            row.add(right, BorderLayout.EAST);
            list.add(row);

            if (added < 4) {
                JSeparator sep = new JSeparator();
                sep.setForeground(new Color(51, 65, 85));
                sep.setBackground(new Color(51, 65, 85));
                list.add(sep);
            }
            added++;
        }

        if (added == 0) {
            JLabel empty = new JLabel("No transactions yet.");
            empty.setFont(new Font("Segoe UI", Font.PLAIN, 12));
            empty.setForeground(new Color(100, 116, 139));
            list.add(empty);
        }

        card.add(title, BorderLayout.NORTH);
        card.add(list, BorderLayout.CENTER);
        return card;
    }

    private JButton makeQuickAction(String label, String action) {
        JButton btn = new JButton(label) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                if (getModel().isRollover()) g2.setColor(new Color(51, 65, 85));
                else g2.setColor(new Color(30, 41, 59));
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 10, 10);
                g2.setColor(new Color(71, 85, 105));
                g2.setStroke(new BasicStroke(1f));
                g2.drawRoundRect(0, 0, getWidth()-1, getHeight()-1, 10, 10);
                super.paintComponent(g);
                g2.dispose();
            }
        };
        btn.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 13));
        btn.setForeground(new Color(203, 213, 225));
        btn.setOpaque(false);
        btn.setContentAreaFilled(false);
        btn.setBorderPainted(false);
        btn.setFocusPainted(false);
        btn.setPreferredSize(new Dimension(0, 48));
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btn.addActionListener(e -> {
            switch (action) {
                case "add":    showPanel(new AddRecord(this)); break;
                case "view":   showPanel(new ViewRecord(this)); break;
            }
        });
        return btn;
    }

    private void logout() {
        int confirm = JOptionPane.showConfirmDialog(this,
                "Are you sure you want to logout?", "Logout", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            dispose();
            new Login().setVisible(true);
        }
    }
}