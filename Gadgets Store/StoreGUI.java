import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.text.NumberFormat;
import java.util.List;

public class StoreGUI extends JFrame {
    private final DefaultListModel<Product> productListModel = new DefaultListModel<>();
    private final JList<Product> productList = new JList<>(productListModel);
    private final JTextArea productDetails = new JTextArea();
    private final Cart cart = new Cart();
    private final DefaultListModel<String> cartListModel = new DefaultListModel<>();
    private final JList<String> cartList = new JList<>(cartListModel);
    private final JLabel totalLabel = new JLabel();

    public StoreGUI(List<Product> initialProducts) {
        super("Gadgets Store");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(800, 500);
        setLocationRelativeTo(null);

        // Populate products
        initialProducts.forEach(productListModel::addElement);

        // Left: products
        productList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        JScrollPane productScroll = new JScrollPane(productList);
        productScroll.setBorder(BorderFactory.createTitledBorder("Products"));

        productDetails.setEditable(false);
        productDetails.setLineWrap(true);
        productDetails.setWrapStyleWord(true);
        productDetails.setBorder(BorderFactory.createTitledBorder("Details"));

        JButton addToCartBtn = new JButton("Add to Cart");
        addToCartBtn.addActionListener(e -> addSelectedProductToCart());

        JPanel leftPanel = new JPanel(new BorderLayout(8,8));
        leftPanel.add(productScroll, BorderLayout.CENTER);

        JPanel detailsPanel = new JPanel(new BorderLayout());
        detailsPanel.add(new JScrollPane(productDetails), BorderLayout.CENTER);
        JPanel detailControls = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        detailControls.add(addToCartBtn);
        detailsPanel.add(detailControls, BorderLayout.SOUTH);
        leftPanel.add(detailsPanel, BorderLayout.SOUTH);

        // Right: cart
        cartList.setBorder(BorderFactory.createTitledBorder("Cart"));
        JScrollPane cartScroll = new JScrollPane(cartList);

        JButton removeBtn = new JButton("Remove Selected");
        removeBtn.addActionListener(e -> removeSelectedFromCart());

        JButton checkoutBtn = new JButton("Checkout");
        checkoutBtn.addActionListener(e -> checkout());

        totalLabel.setFont(new Font("SansSerif", Font.BOLD, 16));
        updateTotalLabel();

        JPanel rightButtons = new JPanel(new GridLayout(3, 1, 6, 6));
        rightButtons.add(removeBtn);
        rightButtons.add(checkoutBtn);
        rightButtons.add(totalLabel);

        JPanel rightPanel = new JPanel(new BorderLayout(8,8));
        rightPanel.add(cartScroll, BorderLayout.CENTER);
        rightPanel.add(rightButtons, BorderLayout.SOUTH);

        // Layout
        JSplitPane split = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, leftPanel, rightPanel);
        split.setResizeWeight(0.65);
        add(split, BorderLayout.CENTER);

        // Selection listener
        productList.addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                Product p = productList.getSelectedValue();
                if (p != null) showProductDetails(p);
            }
        });

        // Set default selection
        if (!productListModel.isEmpty()) {
            productList.setSelectedIndex(0);
            showProductDetails(productListModel.getElementAt(0));
        }
    }

    private void showProductDetails(Product p) {
        NumberFormat nf = NumberFormat.getCurrencyInstance();
        productDetails.setText(p.getName() + "\n\n" + p.getDescription() + "\n\nPrice: " + nf.format(p.getPrice()));
    }

    private void addSelectedProductToCart() {
        Product p = productList.getSelectedValue();
        if (p == null) {
            JOptionPane.showMessageDialog(this, "Select a product first.", "No Selection", JOptionPane.WARNING_MESSAGE);
            return;
        }
        cart.add(p);
        refreshCartList();
    }

    private void removeSelectedFromCart() {
        int idx = cartList.getSelectedIndex();
        if (idx >= 0) {
            // cartList displays strings, remove by finding the matching product in cart by index
            List<Product> items = cart.getItems();
            if (idx < items.size()) {
                cart.remove(items.get(idx));
                refreshCartList();
            }
        } else {
            JOptionPane.showMessageDialog(this, "Select an item in the cart to remove.", "No Selection", JOptionPane.WARNING_MESSAGE);
        }
    }

    private void checkout() {
        if (cart.getItems().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Your cart is empty.", "Checkout", JOptionPane.INFORMATION_MESSAGE);
            return;
        }
        StringBuilder receipt = new StringBuilder();
        receipt.append("Order summary:\n\n");
        cart.getItems().forEach(p -> receipt.append(String.format("%s — %s\n", p.getName(), NumberFormat.getCurrencyInstance().format(p.getPrice()))));
        receipt.append("\nTotal: ").append(cart.totalFormatted());
        JOptionPane.showMessageDialog(this, receipt.toString(), "Checkout", JOptionPane.INFORMATION_MESSAGE);
        cart.clear();
        refreshCartList();
    }

    private void refreshCartList() {
        cartListModel.clear();
        for (Product p : cart.getItems()) {
            cartListModel.addElement(String.format("%s — %s", p.getName(), NumberFormat.getCurrencyInstance().format(p.getPrice())));
        }
        updateTotalLabel();
    }

    private void updateTotalLabel() {
        totalLabel.setText("Total: " + cart.totalFormatted());
    }
}