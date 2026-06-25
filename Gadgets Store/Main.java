import javax.swing.*;
import java.util.Arrays;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        // Sample products
        List<Product> products = Arrays.asList(
            new Product(1, "Smartphone X", "A high-end smartphone with a brilliant display and fast processor.", 899.99),
            new Product(2, "Wireless Earbuds", "Noise-cancelling earbuds with long battery life.", 129.99),
            new Product(3, "Smartwatch Pro", "Fitness tracking and notifications with a sleek design.", 249.50),
            new Product(4, "Portable Charger 20k", "High-capacity power bank for charging on the go.", 39.99),
            new Product(5, "Bluetooth Speaker", "Loud and clear sound with deep bass.", 79.00)
        );

        SwingUtilities.invokeLater(() -> {
            SplashScreen splash = new SplashScreen(450, 220);
            splash.startAndShow(() -> {
                StoreGUI gui = new StoreGUI(products);
                gui.setVisible(true);
            });
        });
    }
}