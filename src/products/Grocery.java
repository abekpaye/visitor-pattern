package products;

import visitors.Visitor;

public class Grocery implements Product {
    private final String name;
    private final float price;
    private final int expiryDays;

    public Grocery(String name, float price, int expiryDays) {
        this.name = name;
        this.price = price;
        this.expiryDays = expiryDays;
    }

    public int getExpiryDays() {
        return expiryDays;
    }

    @Override
    public void accept(Visitor visitor) {
        visitor.visitGrocery(this);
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
