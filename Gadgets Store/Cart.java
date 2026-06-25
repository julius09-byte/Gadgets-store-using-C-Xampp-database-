import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.List;

public class Cart {
    private final List<Product> items = new ArrayList<>();

    public void add(Product p) {
        items.add(p);
    }

    public void remove(Product p) {
        items.remove(p);
    }

    public List<Product> getItems() {
        return new ArrayList<>(items);
    }

    public void clear() {
        items.clear();
    }

    public double total() {
        return items.stream().mapToDouble(Product::getPrice).sum();
    }

    public String totalFormatted() {
        return NumberFormat.getCurrencyInstance().format(total());
    }
}