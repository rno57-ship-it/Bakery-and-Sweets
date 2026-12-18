import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.text.SimpleDateFormat;
import java.util.*;
import java.util.List;
public class BakerySweetApp extends JFrame {
    private static final Color BG = new Color(247, 244, 238), DARK = new
            Color(33, 53, 45);
    private static final Color GREEN = new Color(22, 130, 82), ORANGE = new
            Color(218, 98, 25), CARD = Color.WHITE;
    static class Dish {
        String name, type; double price; int stock, style;
        Dish(String name, String type, double price, int stock, int style) {
            this.name = name; this.type = type; this.price = price;
            this.stock = stock; this.style = style;
        }
    }
    static class CartRow {
        Dish dish; int qty;
        CartRow(Dish dish, int qty) { this.dish = dish; this.qty = qty; }
        double total() { return dish.price * qty; }
    }
    static class DishArt extends JPanel {
        private final int style;
        DishArt(int style) { this.style = style; setPreferredSize(new
                Dimension(70, 70)); setOpaque(false); }
        @Override protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(new Color(255, 236, 209)); g2.fillRoundRect(2, 2, 66,
                    66, 14, 14);
            g2.setColor(ORANGE); g2.setStroke(new BasicStroke(2f));
            g2.drawRoundRect(2, 2, 66, 66, 14, 14);
            if (style == 0) {
                g2.setColor(new Color(204, 132, 48)); g2.fillRoundRect(11,
                        20, 48, 28, 24, 24);
                g2.setColor(new Color(255, 245, 215));
                for (int[] s : new int[][]{{20,26},{31,31},{42,25},{36,23}})
                    g2.fillOval(s[0], s[1], 6, 5);
            } else if (style == 1) {
                g2.setColor(new Color(225, 125, 32)); g2.fillOval(13, 18, 44,
                        32);
                g2.setColor(new Color(255, 240, 190)); g2.fillOval(24, 27,
                        22, 14);
            } else if (style == 2) {
                g2.setColor(new Color(110, 52, 32)); g2.fillRoundRect(15, 26,
                        40, 26, 8, 8);
                g2.setColor(new Color(235, 64, 110)); g2.fillRoundRect(13,
                        18, 44, 11, 7, 7);
                g2.setColor(new Color(220, 30, 50)); g2.fillOval(31, 11, 8,
                        8);
            } else if (style == 4) {
                g2.setColor(new Color(224, 152, 46));
                g2.fillRoundRect(13, 22, 44, 10, 7, 7); g2.fillRoundRect(13,
                        36, 44, 10, 7, 7);
                g2.setColor(GREEN); g2.fillOval(48, 25, 5, 5);
                g2.fillOval(48, 39, 5, 5);
            } else if (style == 5) {
                g2.setColor(new Color(235, 152, 38)); g2.fillRoundRect(12,
                        22, 46, 26, 12, 12);
                g2.setColor(new Color(255, 248, 225)); g2.fillRoundRect(16,
                        26, 38, 7, 5, 5);
            } else {
                g2.setColor(new Color(214, 138, 36)); g2.fillRoundRect(13,
                        20, 44, 30, 9, 9);
                g2.setColor(GREEN);
                for (int[] p : new int[][]{{22,30},{33,27},{41,36}})
                    g2.fillOval(p[0], p[1], 7, 7);
            }
            g2.dispose();
        }
    }
    static class HomePhotoArt extends JPanel {
        HomePhotoArt() { setPreferredSize(new Dimension(350, 145));
            setMaximumSize(new Dimension(350, 145)); setOpaque(false); }
        @Override protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_ON);
            int w = getWidth(), h = getHeight();
            g2.setPaint(new GradientPaint(0, 0, DARK, w, h, new Color(66, 38,
                    24)));
            g2.fillRoundRect(0, 0, w, h, 20, 20);
            g2.setColor(new Color(228, 152, 58)); g2.fillOval(26, 44, 76,
                    58);
            g2.setColor(new Color(255, 240, 205)); g2.fillOval(42, 58, 44,
                    26);
            g2.setColor(new Color(128, 64, 38)); g2.fillRoundRect(122, 54,
                    82, 48, 14, 14);
            g2.setColor(new Color(245, 92, 128)); g2.fillRoundRect(118, 42,
                    90, 16, 10, 10);
            g2.setColor(new Color(238, 164, 48)); g2.fillRoundRect(224, 46,
                    84, 52, 16, 16);
            g2.setColor(GREEN); g2.fillOval(246, 62, 10, 10);
            g2.fillOval(272, 58, 10, 10);
            g2.setColor(new Color(255, 222, 115)); g2.setFont(new
                    Font("SansSerif", Font.BOLD, 16));
            g2.drawString("Sweet & Oven • Bakery & Sweets", 18, 26);
            g2.dispose();
        }
    }
    private final List<Dish> menu = new ArrayList<>();
    private final List<CartRow> cart = new ArrayList<>();
    private String selectedType = "All";
    private final CardLayout cards = new CardLayout();
    private final JPanel screenHolder = new JPanel(cards);
    private JPanel menuItemsPanel, cartItemsPanel;
    private JLabel cartCountLbl, totalLbl, bookingSummaryLbl;
    private JTextField homeNameField, homePhoneField, nameField, phoneField;
    private JComboBox<String> typeBox;
    private JTextArea billArea;
    public BakerySweetApp() {
        setTitle("Bakery & Sweets - Mobile UI");
        setSize(420, 740);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        Collections.addAll(menu,
                new Dish("Fresh Bread & Samoon", "Bakery", 0.75, 40, 0),
                new Dish("Sesame Bread", "Bakery", 1.00, 35, 0),
                new Dish("Cheese Pies", "Bakery", 1.25, 30, 1),
                new Dish("Warm Butter Croissant", "Bakery", 1.50, 25, 1),
                new Dish("Znood Al-Sit", "Sweets", 3.50, 22, 4),
                new Dish("Kunafa", "Sweets", 3.25, 24, 5),
                new Dish("Baklava Box (6 pcs)", "Sweets", 4.50, 20, 3),
                new Dish("Kleicha Date Cookies", "Sweets", 3.00, 25, 3),
                new Dish("Chocolate Berry Cake", "Sweets", 2.75, 18, 2));
        buildWindow();
        cards.show(screenHolder, "HOME");
        refreshAll();
    }
    private void buildWindow() {
        JPanel root = new JPanel(new BorderLayout());
        root.setBackground(BG);
        JPanel top = new JPanel(new BorderLayout());
        top.setBackground(DARK); top.setBorder(new EmptyBorder(10, 14, 10,
                14));
        JLabel title = new JLabel("Bakery & Sweets");
        title.setFont(new Font("SansSerif", Font.BOLD, 17));
        title.setForeground(Color.WHITE);
        cartCountLbl = new JLabel("Cart (0)");
        cartCountLbl.setFont(new Font("SansSerif", Font.BOLD, 12));
        cartCountLbl.setForeground(DARK);
        cartCountLbl.setOpaque(true); cartCountLbl.setBackground(new
                Color(255, 222, 115));
        cartCountLbl.setBorder(new EmptyBorder(4, 10, 4, 10));
        top.add(title, BorderLayout.WEST); top.add(cartCountLbl,
                BorderLayout.EAST);
        root.add(top, BorderLayout.NORTH);
        screenHolder.setBackground(BG);
        screenHolder.add(buildHomeView(), "HOME");
        screenHolder.add(buildMenuView(), "MENU");
        screenHolder.add(buildCartView(), "CART");
        screenHolder.add(buildBillView(), "BILL");
        root.add(screenHolder, BorderLayout.CENTER);
        JPanel nav = new JPanel(new GridLayout(1, 4, 6, 0));
        nav.setBackground(CARD); nav.setBorder(new EmptyBorder(7, 8, 7, 8));
        JButton bHome = makeNavBtn("Home", new Color(55, 78, 69));
        JButton bMenu = makeNavBtn("Menu", DARK);
        JButton bCart = makeNavBtn("Cart", GREEN);
        JButton bBill = makeNavBtn("Booking", ORANGE);
        bHome.addActionListener(e -> cards.show(screenHolder, "HOME"));
        bMenu.addActionListener(e -> { refreshAll(); cards.show(screenHolder,
                "MENU"); });
        bCart.addActionListener(e -> { refreshAll(); cards.show(screenHolder,
                "CART"); });
        bBill.addActionListener(e -> { syncCustomerInfo();
            cards.show(screenHolder, "BILL"); });
        for (JButton b : new JButton[]{bHome, bMenu, bCart, bBill})
            nav.add(b);
        root.add(nav, BorderLayout.SOUTH);
        setContentPane(root);
    }
    private JButton makeNavBtn(String text, Color bg) {
        JButton btn = new JButton(text);
        btn.setFont(new Font("SansSerif", Font.BOLD, 12));
        btn.setBackground(bg);
        btn.setForeground(Color.WHITE); btn.setFocusPainted(false);
        return btn;
    }
    private JTextField makeSmallHomeField() {
        JTextField tf = new JTextField(15);
        tf.setFont(new Font("SansSerif", Font.PLAIN, 12));
        Dimension d = new Dimension(190, 26);
        tf.setPreferredSize(d); tf.setMaximumSize(d);
        tf.setAlignmentX(Component.LEFT_ALIGNMENT);
        return tf;
    }
    private JPanel buildHomeView() {
        JPanel view = new JPanel();
        view.setLayout(new BoxLayout(view, BoxLayout.Y_AXIS));
        view.setBackground(BG); view.setBorder(new EmptyBorder(16, 18, 16,
                18));
        HomePhotoArt banner = new HomePhotoArt();
        banner.setAlignmentX(Component.CENTER_ALIGNMENT);
        view.add(banner);
        view.add(Box.createVerticalStrut(14));
        JPanel card = new JPanel();
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBackground(CARD); card.setBorder(new EmptyBorder(12, 14, 12,
                14));
        card.setAlignmentX(Component.CENTER_ALIGNMENT);
        card.setMaximumSize(new Dimension(250, 145));
        homeNameField = makeSmallHomeField();
        homePhoneField = makeSmallHomeField();
        JLabel l1 = new JLabel("Name:"); l1.setFont(new Font("SansSerif",
                Font.BOLD, 12)); l1.setAlignmentX(Component.LEFT_ALIGNMENT);
        JLabel l2 = new JLabel("Phone Number:"); l2.setFont(new
                Font("SansSerif", Font.BOLD, 12));
        l2.setAlignmentX(Component.LEFT_ALIGNMENT);
        card.add(l1); card.add(Box.createVerticalStrut(3));
        card.add(homeNameField);
        card.add(Box.createVerticalStrut(8));
        card.add(l2); card.add(Box.createVerticalStrut(3));
        card.add(homePhoneField);
        view.add(card);
        view.add(Box.createVerticalStrut(14));
        JButton startBtn = new JButton("Start Ordering");
        startBtn.setFont(new Font("SansSerif", Font.BOLD, 13));
        startBtn.setBackground(GREEN);
        startBtn.setForeground(Color.WHITE); startBtn.setFocusPainted(false);
        startBtn.setAlignmentX(Component.CENTER_ALIGNMENT);
        startBtn.setMaximumSize(new Dimension(210, 36));
        startBtn.addActionListener(e -> {
            String n = homeNameField.getText().trim(), p =
                    homePhoneField.getText().trim();
            if (n.isEmpty() || p.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Enter name and phone."); return; }
            nameField.setText(n); phoneField.setText(p);
            syncCustomerInfo(); refreshAll(); cards.show(screenHolder,
                    "MENU");
        });
        view.add(startBtn);
        return view;
    }
    private JPanel buildMenuView() {
        JPanel view = new JPanel(new BorderLayout(8, 8));
        view.setBackground(BG); view.setBorder(new EmptyBorder(10, 10, 6,
                10));
        JPanel filters = new JPanel(new FlowLayout(FlowLayout.CENTER, 8, 2));
        filters.setOpaque(false);
        for (String cat : new String[]{"All", "Bakery", "Sweets"}) {
            JButton pill = new JButton(cat);
            pill.setFont(new Font("SansSerif", Font.BOLD, 12));
            pill.setBackground(ORANGE);
            pill.setForeground(Color.WHITE); pill.setFocusPainted(false);
            pill.addActionListener(e -> { selectedType = cat; refreshMenu();
            });
            filters.add(pill);
        }
        view.add(filters, BorderLayout.NORTH);
        menuItemsPanel = new JPanel();
        menuItemsPanel.setLayout(new BoxLayout(menuItemsPanel,
                BoxLayout.Y_AXIS));
        menuItemsPanel.setBackground(BG);
        JScrollPane sp = new JScrollPane(menuItemsPanel);
        sp.setBorder(null); sp.getVerticalScrollBar().setUnitIncrement(16);
        view.add(sp, BorderLayout.CENTER);
        return view;
    }
    private JPanel buildCartView() {
        JPanel view = new JPanel(new BorderLayout(8, 8));
        view.setBackground(BG); view.setBorder(new EmptyBorder(10, 10, 6,
                10));
        cartItemsPanel = new JPanel();
        cartItemsPanel.setLayout(new BoxLayout(cartItemsPanel,
                BoxLayout.Y_AXIS));
        cartItemsPanel.setBackground(BG);
        view.add(new JScrollPane(cartItemsPanel), BorderLayout.CENTER);
        JPanel foot = new JPanel(new BorderLayout(8, 8));
        foot.setBackground(CARD); foot.setBorder(new EmptyBorder(10, 12, 10,
                12));
        totalLbl = new JLabel("Total: $0.00"); totalLbl.setFont(new
                Font("SansSerif", Font.BOLD, 15));
        JButton checkoutBtn = new JButton("Continue to Booking");
        checkoutBtn.setFont(new Font("SansSerif", Font.BOLD, 12));
        checkoutBtn.setBackground(GREEN);
        checkoutBtn.setForeground(Color.WHITE);
        checkoutBtn.setFocusPainted(false);
        checkoutBtn.addActionListener(e -> { syncCustomerInfo();
            cards.show(screenHolder, "BILL"); });
        foot.add(totalLbl, BorderLayout.WEST); foot.add(checkoutBtn,
                BorderLayout.EAST);
        view.add(foot, BorderLayout.SOUTH);
        return view;
    }
    private JPanel buildBillView() {
        JPanel view = new JPanel(new BorderLayout(8, 8));
        view.setBackground(BG); view.setBorder(new EmptyBorder(10, 10, 6,
                10));
        nameField = new JTextField(); phoneField = new JTextField();
        typeBox = new JComboBox<>(new String[]{"Pickup / Counter",
                "Takeaway", "Special Order"});
        JPanel form = new JPanel(new GridLayout(3, 2, 6, 5));
        form.setBackground(CARD); form.setBorder(new EmptyBorder(8, 10, 8,
                10));
        form.add(new JLabel("Name:")); form.add(nameField);
        form.add(new JLabel("Phone:")); form.add(phoneField);
        form.add(new JLabel("Type:")); form.add(typeBox);
        bookingSummaryLbl = new JLabel("Booking Phone: -",
                SwingConstants.CENTER);
        bookingSummaryLbl.setFont(new Font("SansSerif", Font.BOLD, 12));
        bookingSummaryLbl.setForeground(DARK);
        JPanel topBox = new JPanel(new BorderLayout(0, 4));
        topBox.setOpaque(false); topBox.add(form, BorderLayout.CENTER);
        topBox.add(bookingSummaryLbl, BorderLayout.SOUTH);
        view.add(topBox, BorderLayout.NORTH);
        billArea = new JTextArea("Confirm your booking to generate receipt.");
                billArea.setEditable(false); billArea.setFont(new Font("Monospaced",
                Font.PLAIN, 12));
        billArea.setBorder(new EmptyBorder(10, 10, 10, 10));
        view.add(new JScrollPane(billArea), BorderLayout.CENTER);
        JButton payBtn = new JButton("Confirm Booking on Phone");
        payBtn.setFont(new Font("SansSerif", Font.BOLD, 13));
        payBtn.setBackground(ORANGE);
        payBtn.setForeground(Color.WHITE); payBtn.setFocusPainted(false);
        payBtn.setBorder(new EmptyBorder(10, 10, 10, 10));
        payBtn.addActionListener(e -> confirmBooking());
        view.add(payBtn, BorderLayout.SOUTH);
        return view;
    }
    private void syncCustomerInfo() {
        String n = nameField.getText().trim(), p =
                phoneField.getText().trim();
        bookingSummaryLbl.setText("Booking for: " + (n.isEmpty() ? "Guest" :
                n) + " | Phone: " + (p.isEmpty() ? "-" : p));
    }
    private double cartSum() {
        double s = 0;
        for (CartRow r : cart) s += r.total();
        return s;
    }
    private void refreshAll() {
        int count = 0;
        for (CartRow r : cart) count += r.qty;
        cartCountLbl.setText("Cart (" + count + ")");
        refreshMenu(); refreshCart();
    }
    private void refreshMenu() {
        menuItemsPanel.removeAll();
        for (Dish d : menu) {
            if (!selectedType.equals("All") &&
                    !d.type.equalsIgnoreCase(selectedType)) continue;
            JPanel card = new JPanel(new BorderLayout(10, 0));
            card.setBackground(CARD); card.setMaximumSize(new
                    Dimension(Integer.MAX_VALUE, 90));
            card.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(new Color(215, 205, 192)),
                    new EmptyBorder(7, 10, 7, 10)));
            card.add(new DishArt(d.style), BorderLayout.WEST);
            JPanel info = new JPanel(new GridLayout(3, 1));
            info.setOpaque(false);
            JLabel n = new JLabel(d.name); n.setFont(new Font("SansSerif",
                    Font.BOLD, 13));
            JLabel s = new JLabel(d.type + " • Stock: " + d.stock);
            s.setFont(new Font("SansSerif", Font.PLAIN, 11));
            JLabel p = new JLabel(String.format("$%.2f", d.price));
            p.setFont(new Font("SansSerif", Font.BOLD, 13)); p.setForeground(ORANGE);
            info.add(n); info.add(s); info.add(p);
            card.add(info, BorderLayout.CENTER);
            JButton add = new JButton("+ Add");
            add.setFont(new Font("SansSerif", Font.BOLD, 12));
            add.setBackground(d.stock > 0 ? GREEN : Color.GRAY);
            add.setForeground(Color.WHITE);
            add.setEnabled(d.stock > 0); add.setFocusPainted(false);
            add.addActionListener(e -> {
                d.stock--;
                for (CartRow r : cart) { if (r.dish == d) { r.qty++;
                    refreshAll(); return; } }
                cart.add(new CartRow(d, 1));
                refreshAll();
            });
            card.add(add, BorderLayout.EAST);
            menuItemsPanel.add(card);
            menuItemsPanel.add(Box.createVerticalStrut(7));
        }
        menuItemsPanel.revalidate(); menuItemsPanel.repaint();
    }
    private void refreshCart() {
        cartItemsPanel.removeAll();
        for (int i = 0; i < cart.size(); i++) {
            final int idx = i; CartRow r = cart.get(i);
            JPanel row = new JPanel(new BorderLayout(8, 0));
            row.setBackground(CARD); row.setMaximumSize(new
                    Dimension(Integer.MAX_VALUE, 56));
            row.setBorder(new EmptyBorder(7, 10, 7, 10));
            row.add(new JLabel(r.dish.name + " (x" + r.qty + ") - $" +
                    String.format("%.2f", r.total())), BorderLayout.CENTER);
            JPanel btns = new JPanel(new FlowLayout(FlowLayout.RIGHT, 4, 0));
            btns.setOpaque(false);
            JButton addQty = new JButton("+"); addQty.setBackground(GREEN);
            addQty.setForeground(Color.WHITE); addQty.setFocusPainted(false);
            addQty.addActionListener(e -> {
                if (r.dish.stock > 0) { r.dish.stock--; r.qty++;
                    refreshAll(); }
                else JOptionPane.showMessageDialog(this, "No more stock for this item.");
            });
            JButton del = new JButton("-"); del.setBackground(ORANGE);
            del.setForeground(Color.WHITE); del.setFocusPainted(false);
            del.addActionListener(e -> {
                r.dish.stock++;
                if (r.qty > 1) r.qty--; else cart.remove(idx);
                refreshAll();
            });
            btns.add(addQty); btns.add(del);
            row.add(btns, BorderLayout.EAST);
            cartItemsPanel.add(row);
            cartItemsPanel.add(Box.createVerticalStrut(6));
        }
        totalLbl.setText(String.format("Total: $%.2f", cartSum()));
        cartItemsPanel.revalidate(); cartItemsPanel.repaint();
    }
    private void confirmBooking() {
        String n = nameField.getText().trim(), p =
                phoneField.getText().trim();
        if (cart.isEmpty()) { JOptionPane.showMessageDialog(this, "Cart is empty."); return; }
            if (n.isEmpty() || p.isEmpty()) { JOptionPane.showMessageDialog(this,
                    "Enter name and phone."); return; }
            StringBuilder sb = new StringBuilder("=== BOOKING CONFIRMED ===\n");
            sb.append("Date    : ").append(new SimpleDateFormat("yyyy-MM-dd HH:mm").format(new Date())).append("\n");
            sb.append("Customer: ").append(n).append("\nPhone   : ").append(p).append("\n");
                    sb.append("Type    : ").append(typeBox.getSelectedItem()).append("\n----------------------------" +
                            "\n");
            for (CartRow r : cart) sb.append(String.format("%-18s x%d " +
                            " $%.2f\n",
                    r.dish.name, r.qty, r.total()));
            sb.append("----------------------------\nTOTAL:" +
                    " " + "$").append(String.format("%.2f", cartSum())).append("\nBooked on phone number!\n");
            billArea.setText(sb.toString());
            syncCustomerInfo(); cart.clear(); refreshAll();
            JOptionPane.showMessageDialog(this, "Booking confirmed on phone: " + p);
        }
        public static void main(String[] args) {
            SwingUtilities.invokeLater(() -> new BakerySweetApp().setVisible(true));
        }
    }