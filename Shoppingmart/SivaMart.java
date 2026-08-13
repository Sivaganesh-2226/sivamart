import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Comparator;

public class SivaMart {

    // ================= CLASSES =================

    static class User {
        String username, password, role;

        User(String u, String p, String r) {
            username = u;
            password = p;
            role = r;
        }
    }

    static class Product {
        int id, stock;
        String name, category;
        double price, rating;

        Product(int i, String n, String c, double p, int s, double r) {
            id = i;
            name = n;
            category = c;
            price = p;
            stock = s;
            rating = r;
        }
    }

    static class CartItem {
        Product product;
        int quantity;

        CartItem(Product p, int q) {
            product = p;
            quantity = q;
        }

        double total() {
            return product.price * quantity;
        }
    }

    // ================= DATA =================

    static List<User> users = new ArrayList<>();
    static List<Product> products = new ArrayList<>();
    static List<CartItem> cart = new ArrayList<>();
    static User currentUser;
    static int nextProductId = 7;

    // ================= COLORS =================

    static Color NAVY = new Color(82, 45, 125);
    static Color BLUE = new Color(0, 150, 136);
    static Color LIGHT = new Color(248, 244, 252);
    static Color GREEN = new Color(233, 122, 35);
    static Color RED = new Color(190, 55, 75);

    // ================= MAIN =================

    public static void main(String[] args) {
        loadData();
        SwingUtilities.invokeLater(() -> showLoginPage());
    }

    // ================= SAMPLE DATA =================

    static void loadData() {
        users.add(new User("buyer", "1234", "Buyer"));
        users.add(new User("seller", "1234", "Seller"));

        products.add(new Product(1, "Laptop", "Electronics", 55000, 10, 4.5));
        products.add(new Product(2, "Smartphone", "Electronics", 22000, 15, 4.4));
        products.add(new Product(3, "Headphones", "Electronics", 2500, 20, 4.2));
        products.add(new Product(4, "T-Shirt", "Fashion", 800, 30, 4.0));
        products.add(new Product(5, "Running Shoes", "Fashion", 1800, 25, 4.3));
        products.add(new Product(6, "Backpack", "Accessories", 1200, 18, 4.1));
    }

    // ================= LOGIN =================

    static void showLoginPage() {
        JFrame f = new JFrame("SivaMart - Login");
        f.setSize(450, 430);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setLocationRelativeTo(null);

        JPanel main = new JPanel(new BorderLayout());
        main.setBackground(LIGHT);
        main.setBorder(new EmptyBorder(12, 12, 12, 12));

        JPanel header = new JPanel();
        header.setBackground(NAVY);
        header.setLayout(new BoxLayout(header, BoxLayout.Y_AXIS));

        JLabel title = new JLabel("SivaMart");
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Arial", Font.BOLD, 30));
        title.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel sub = new JLabel("Online Shopping Platform");
        sub.setForeground(Color.WHITE);
        sub.setAlignmentX(Component.CENTER_ALIGNMENT);

        header.add(Box.createVerticalStrut(20));
        header.add(title);
        header.add(Box.createVerticalStrut(5));
        header.add(sub);
        header.add(Box.createVerticalStrut(20));

        main.add(header, BorderLayout.NORTH);

        JPanel form = new JPanel(new GridBagLayout());
        form.setBackground(Color.WHITE);
        GridBagConstraints g = new GridBagConstraints();
        g.insets = new Insets(8, 8, 8, 8);
        g.fill = GridBagConstraints.HORIZONTAL;

        JComboBox<String> role = new JComboBox<>(new String[]{"Buyer", "Seller"});
        JTextField user = new JTextField(18);
        JPasswordField pass = new JPasswordField(18);

        JButton login = new JButton("LOGIN");
        JButton clear = new JButton("CLEAR");
        JButton register = new JButton("REGISTER");

        style(login, BLUE);
        style(register, NAVY);

        addField(form, g, 0, "Account Type:", role);
        addField(form, g, 1, "Username:", user);
        addField(form, g, 2, "Password:", pass);

        g.gridx = 0;
        g.gridy = 3;
        form.add(login, g);

        g.gridx = 1;
        form.add(clear, g);

        g.gridx = 0;
        g.gridy = 4;
        g.gridwidth = 2;
        form.add(register, g);

        main.add(form, BorderLayout.CENTER);

        login.addActionListener(e -> {
            String u = user.getText();
            String p = new String(pass.getPassword());
            String r = role.getSelectedItem().toString();

            for (User x : users) {
                if (x.username.equals(u) && x.password.equals(p)
                        && x.role.equals(r)) {
                    currentUser = x;
                    f.dispose();

                    if (r.equals("Buyer"))
                        showShoppingPage();
                    else
                        showSellerDashboard();
                    return;
                }
            }

            JOptionPane.showMessageDialog(f,
                    "Invalid username, password or account type!",
                    "Login Error",
                    JOptionPane.ERROR_MESSAGE);
        });

        clear.addActionListener(e -> {
            user.setText("");
            pass.setText("");
        });

        register.addActionListener(e -> {
            f.dispose();
            showRegisterPage();
        });

        f.add(main);
        f.setVisible(true);
    }

    // ================= REGISTER =================

    static void showRegisterPage() {
        JFrame f = new JFrame("SivaMart - Registration");
        f.setSize(450, 400);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setLocationRelativeTo(null);

        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(LIGHT);
        panel.setBorder(new EmptyBorder(20, 25, 20, 25));

        GridBagConstraints g = new GridBagConstraints();
        g.insets = new Insets(10, 10, 10, 10);
        g.fill = GridBagConstraints.HORIZONTAL;

        JLabel title = new JLabel("CREATE ACCOUNT");
        title.setFont(new Font("Arial", Font.BOLD, 26));
        title.setForeground(NAVY);

        JTextField user = new JTextField(18);
        JPasswordField pass = new JPasswordField(18);
        JPasswordField confirm = new JPasswordField(18);
        JComboBox<String> role = new JComboBox<>(new String[]{"Buyer", "Seller"});

        JButton create = new JButton("CREATE ACCOUNT");
        JButton back = new JButton("BACK TO LOGIN");

        style(create, BLUE);
        style(back, NAVY);

        g.gridx = 0;
        g.gridy = 0;
        g.gridwidth = 2;
        panel.add(title, g);

        addField(panel, g, 1, "Username:", user);
        addField(panel, g, 2, "Password:", pass);
        addField(panel, g, 3, "Confirm Password:", confirm);
        addField(panel, g, 4, "Account Type:", role);

        g.gridx = 0;
        g.gridy = 5;
        g.gridwidth = 2;
        panel.add(create, g);

        g.gridy = 6;
        panel.add(back, g);

        create.addActionListener(e -> {
            String name = user.getText();
            String p = new String(pass.getPassword());
            String c = new String(confirm.getPassword());
            String r = role.getSelectedItem().toString();

            if (name.isEmpty() || p.isEmpty()) {
                JOptionPane.showMessageDialog(f, "Please fill all fields!");
                return;
            }

            if (!p.equals(c)) {
                JOptionPane.showMessageDialog(f, "Passwords do not match!");
                return;
            }

            for (User x : users) {
                if (x.username.equals(name)) {
                    JOptionPane.showMessageDialog(f, "Username already exists!");
                    return;
                }
            }

            users.add(new User(name, p, r));
            JOptionPane.showMessageDialog(f, "Account created successfully!");
            f.dispose();
            showLoginPage();
        });

        back.addActionListener(e -> {
            f.dispose();
            showLoginPage();
        });

        f.add(panel);
        f.setVisible(true);
    }

    // ================= SHOPPING =================

    static void showShoppingPage() {
        JFrame f = new JFrame("SivaMart - Shopping");
        f.setSize(1100, 750);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setLocationRelativeTo(null);

        JPanel main = new JPanel(new BorderLayout());

        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(NAVY);
        header.setBorder(new EmptyBorder(15, 20, 15, 20));

        JLabel logo = new JLabel("SivaMart");
        logo.setForeground(Color.WHITE);
        logo.setFont(new Font("Arial", Font.BOLD, 28));

        JPanel right = new JPanel(new FlowLayout());
        right.setOpaque(false);

        JLabel welcome = new JLabel("Welcome, " + currentUser.username);
        welcome.setForeground(Color.WHITE);

        JButton cartBtn = new JButton("🛒 CART");
        JButton logout = new JButton("LOGOUT");

        right.add(welcome);
        right.add(cartBtn);
        right.add(logout);

        header.add(logo, BorderLayout.WEST);
        header.add(right, BorderLayout.EAST);
        main.add(header, BorderLayout.NORTH);

        JPanel filter = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));
        filter.setBackground(Color.WHITE);

        JTextField search = new JTextField(20);
        JButton searchBtn = new JButton("SEARCH");

        JComboBox<String> category = new JComboBox<>(
                new String[]{"All Categories", "Electronics", "Fashion", "Accessories"});

        JComboBox<String> price = new JComboBox<>(
                new String[]{"All Prices", "Below ₹1000", "₹1000 - ₹5000", "Above ₹5000"});

        JComboBox<String> sort = new JComboBox<>(
                new String[]{"Default", "Price: Low to High",
                        "Price: High to Low", "Name: A-Z"});

        filter.add(new JLabel("Search:"));
        filter.add(search);
        filter.add(searchBtn);
        filter.add(new JLabel("Category:"));
        filter.add(category);
        filter.add(new JLabel("Price:"));
        filter.add(price);
        filter.add(new JLabel("Sort:"));
        filter.add(sort);

        JPanel productPanel = new JPanel(new GridLayout(0, 3, 15, 15));
        productPanel.setBackground(LIGHT);
        productPanel.setBorder(new EmptyBorder(20, 20, 20, 20));

        JScrollPane scroll = new JScrollPane(productPanel);

        JPanel content = new JPanel(new BorderLayout());
        content.add(filter, BorderLayout.NORTH);
        content.add(scroll, BorderLayout.CENTER);

        main.add(content, BorderLayout.CENTER);

        Runnable refresh = () -> {
            productPanel.removeAll();

            String s = search.getText().toLowerCase();
            String c = category.getSelectedItem().toString();
            String pr = price.getSelectedItem().toString();
            String so = sort.getSelectedItem().toString();

            List<Product> list = new ArrayList<>();

            for (Product p : products) {
                boolean a = p.name.toLowerCase().contains(s);
                boolean b = c.equals("All Categories") || p.category.equals(c);
                boolean d = true;

                if (pr.equals("Below ₹1000"))
                    d = p.price < 1000;
                else if (pr.equals("₹1000 - ₹5000"))
                    d = p.price >= 1000 && p.price <= 5000;
                else if (pr.equals("Above ₹5000"))
                    d = p.price > 5000;

                if (a && b && d)
                    list.add(p);
            }

            if (so.equals("Price: Low to High"))
                list.sort(Comparator.comparingDouble((Product p) -> p.price));
            else if (so.equals("Price: High to Low"))
                list.sort(Comparator.comparingDouble((Product p) -> -p.price));
            else if (so.equals("Name: A-Z"))
                list.sort(Comparator.comparing((Product p) -> p.name));

            for (Product p : list)
                productPanel.add(createProductCard(p, f));

            productPanel.revalidate();
            productPanel.repaint();
        };

        searchBtn.addActionListener(e -> refresh.run());
        category.addActionListener(e -> refresh.run());
        price.addActionListener(e -> refresh.run());
        sort.addActionListener(e -> refresh.run());

        cartBtn.addActionListener(e -> showCartPage(f));

        logout.addActionListener(e -> {
            f.dispose();
            cart.clear();
            currentUser = null;
            showLoginPage();
        });

        refresh.run();

        f.add(main);
        f.setVisible(true);
    }

    // ================= PRODUCT CARD =================

    static JPanel createProductCard(Product p, JFrame parent) {
        JPanel card = new JPanel();
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(215, 200, 225)),
                new EmptyBorder(15, 15, 15, 15)));

        JLabel image = new JLabel("🛍️");
        image.setFont(new Font("Arial", Font.PLAIN, 50));

        JLabel name = new JLabel(p.name);
        name.setFont(new Font("Arial", Font.BOLD, 18));

        JLabel category = new JLabel(p.category);

        JLabel price = new JLabel("₹" + String.format("%.2f", p.price));
        price.setFont(new Font("Arial", Font.BOLD, 20));

        JLabel rating = new JLabel("⭐ " + p.rating + " | Stock: " + p.stock);

        JButton add = new JButton("ADD TO CART");
        style(add, GREEN);

        image.setAlignmentX(Component.CENTER_ALIGNMENT);
        name.setAlignmentX(Component.CENTER_ALIGNMENT);
        category.setAlignmentX(Component.CENTER_ALIGNMENT);
        price.setAlignmentX(Component.CENTER_ALIGNMENT);
        rating.setAlignmentX(Component.CENTER_ALIGNMENT);
        add.setAlignmentX(Component.CENTER_ALIGNMENT);

        add.addActionListener(e -> {
            if (p.stock <= 0) {
                JOptionPane.showMessageDialog(parent, "Product is out of stock!");
                return;
            }

            for (CartItem item : cart) {
                if (item.product.id == p.id) {
                    item.quantity++;
                    JOptionPane.showMessageDialog(parent, p.name + " added to cart!");
                    return;
                }
            }

            cart.add(new CartItem(p, 1));
            JOptionPane.showMessageDialog(parent, p.name + " added to cart!");
        });

        card.add(image);
        card.add(Box.createVerticalStrut(5));
        card.add(name);
        card.add(Box.createVerticalStrut(5));
        card.add(category);
        card.add(Box.createVerticalStrut(5));
        card.add(price);
        card.add(Box.createVerticalStrut(5));
        card.add(rating);
        card.add(Box.createVerticalStrut(10));
        card.add(add);

        return card;
    }

    // ================= CART =================

    static void showCartPage(JFrame parent) {
        JFrame f = new JFrame("SivaMart - Cart");
        f.setSize(700, 500);
        f.setLocationRelativeTo(parent);

        JPanel main = new JPanel(new BorderLayout());

        JLabel title = new JLabel("YOUR SHOPPING CART");
        title.setFont(new Font("Arial", Font.BOLD, 24));
        title.setBorder(new EmptyBorder(15, 15, 15, 15));

        main.add(title, BorderLayout.NORTH);

        JPanel items = new JPanel();
        items.setLayout(new BoxLayout(items, BoxLayout.Y_AXIS));

        double total = 0;

        for (CartItem item : cart) {
            JPanel row = new JPanel(new FlowLayout(FlowLayout.LEFT));

            JLabel name = new JLabel(
                    item.product.name + "   ₹" + item.product.price
                            + "   Quantity: " + item.quantity);

            JButton remove = new JButton("REMOVE");
            remove.setForeground(RED);

            remove.addActionListener(e -> {
                cart.remove(item);
                f.dispose();
                showCartPage(parent);
            });

            row.add(name);
            row.add(remove);
            items.add(row);

            total += item.total();
        }

        main.add(new JScrollPane(items), BorderLayout.CENTER);

        JPanel bottom = new JPanel(new FlowLayout(FlowLayout.RIGHT));

        JLabel totalLabel = new JLabel("TOTAL: ₹" + String.format("%.2f", total));
        totalLabel.setFont(new Font("Arial", Font.BOLD, 18));

        JButton checkout = new JButton("CHECKOUT");
        style(checkout, GREEN);

        checkout.addActionListener(e -> {
            if (cart.isEmpty()) {
                JOptionPane.showMessageDialog(f, "Your cart is empty!");
                return;
            }

            JOptionPane.showMessageDialog(f,
                    "Order placed successfully!\nThank you for shopping with SivaMart.");

            cart.clear();
            f.dispose();
        });

        bottom.add(totalLabel);
        bottom.add(checkout);
        main.add(bottom, BorderLayout.SOUTH);

        f.add(main);
        f.setVisible(true);
    }

    // ================= SELLER DASHBOARD =================

    static void showSellerDashboard() {
        JFrame f = new JFrame("SivaMart - Seller Dashboard");
        f.setSize(900, 600);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setLocationRelativeTo(null);

        JPanel main = new JPanel(new BorderLayout());

        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(NAVY);

        JLabel title = new JLabel("  SivaMart SELLER DASHBOARD");
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Arial", Font.BOLD, 24));

        JButton logout = new JButton("LOGOUT");

        header.add(title, BorderLayout.WEST);
        header.add(logout, BorderLayout.EAST);
        main.add(header, BorderLayout.NORTH);

        JPanel controls = new JPanel();

        JButton add = new JButton("ADD PRODUCT");
        JButton update = new JButton("UPDATE PRODUCT");
        JButton delete = new JButton("DELETE PRODUCT");

        style(add, BLUE);
        style(update, NAVY);
        style(delete, RED);

        controls.add(add);
        controls.add(update);
        controls.add(delete);

        main.add(controls, BorderLayout.SOUTH);

        String[] columns = {"ID", "Name", "Category", "Price", "Stock", "Rating"};
        Object[][] data = new Object[products.size()][6];

        for (int i = 0; i < products.size(); i++) {
            Product p = products.get(i);
            data[i] = new Object[]{p.id, p.name, p.category,
                    p.price, p.stock, p.rating};
        }

        JTable table = new JTable(data, columns);
        main.add(new JScrollPane(table), BorderLayout.CENTER);

        add.addActionListener(e -> addProductDialog(f));

        update.addActionListener(e -> {
            int row = table.getSelectedRow();

            if (row == -1) {
                JOptionPane.showMessageDialog(f, "Select a product first!");
                return;
            }

            Product p = products.get(row);

            String value = JOptionPane.showInputDialog(
                    f, "Enter new price:", p.price);

            if (value != null) {
                try {
                    p.price = Double.parseDouble(value);
                    f.dispose();
                    showSellerDashboard();
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(f, "Invalid price!");
                }
            }
        });

        delete.addActionListener(e -> {
            int row = table.getSelectedRow();

            if (row == -1) {
                JOptionPane.showMessageDialog(f, "Select a product first!");
                return;
            }

            products.remove(row);
            f.dispose();
            showSellerDashboard();
        });

        logout.addActionListener(e -> {
            f.dispose();
            currentUser = null;
            showLoginPage();
        });

        f.add(main);
        f.setVisible(true);
    }

    // ================= ADD PRODUCT =================

    static void addProductDialog(JFrame parent) {
        JTextField name = new JTextField();
        JTextField category = new JTextField();
        JTextField price = new JTextField();
        JTextField stock = new JTextField();
        JTextField rating = new JTextField();

        JPanel panel = new JPanel(new GridLayout(5, 2, 5, 5));

        panel.add(new JLabel("Product Name:"));
        panel.add(name);
        panel.add(new JLabel("Category:"));
        panel.add(category);
        panel.add(new JLabel("Price:"));
        panel.add(price);
        panel.add(new JLabel("Stock:"));
        panel.add(stock);
        panel.add(new JLabel("Rating:"));
        panel.add(rating);

        int result = JOptionPane.showConfirmDialog(
                parent, panel, "Add Product",
                JOptionPane.OK_CANCEL_OPTION);

        if (result == JOptionPane.OK_OPTION) {
            try {
                products.add(new Product(
                        nextProductId++,
                        name.getText(),
                        category.getText(),
                        Double.parseDouble(price.getText()),
                        Integer.parseInt(stock.getText()),
                        Double.parseDouble(rating.getText())));

                parent.dispose();
                showSellerDashboard();

            } catch (Exception e) {
                JOptionPane.showMessageDialog(
                        parent,
                        "Please enter valid product details!");
            }
        }
    }

    // ================= HELPER METHODS =================

    static void style(JButton b, Color c) {
        b.setBackground(c);
        b.setForeground(Color.WHITE);
        b.setFocusPainted(false);
    }

    static void addField(JPanel panel, GridBagConstraints g,
                         int row, String label, Component field) {
        g.gridy = row;
        g.gridx = 0;
        g.gridwidth = 1;
        panel.add(new JLabel(label), g);

        g.gridx = 1;
        panel.add(field, g);
    }
}
