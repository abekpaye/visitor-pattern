package products;

import visitors.Visitor;

public interface Product {
    void accept(Visitor visitor);
    double getPrice();
    String getName();
}
