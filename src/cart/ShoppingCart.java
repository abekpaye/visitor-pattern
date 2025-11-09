package cart;

import products.Product;
import visitors.Visitor;
import java.util.ArrayList;
import java.util.List;

public class ShoppingCart {
    private final List<Product> items = new ArrayList<>();

    public void addItem(Product product) {
        items.add(product);
    }

    public void applyVisitor(Visitor visitor) {
        for (Product product : items) {
            product.accept(visitor);
        }
    }
}

