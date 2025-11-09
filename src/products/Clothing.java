package products;

import visitors.Visitor;

public class Clothing implements Product {
    private final String name;
    private final float price;
    private final String size;

    public Clothing(String name, float price, String size) {
        this.name = name;
        this.price = price;
        this.size = size;
    }

    public String getSize() {
        return size;
    }

    @Override
    public void accept(Visitor visitor) {
        visitor.visitClothing(this);
    }

    @Override
    public double getPrice() {
        return price;
    }

    @Override
    public String getName() {
        return name;
    }
}
