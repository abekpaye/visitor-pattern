package products;

import visitors.Visitor;

public class Electronics implements Product {
    private final String name;
    private final float price;
    private final int warrantyYears;

    public Electronics(String name, float price, int warrantyYears) {
        this.name = name;
        this.price = price;
        this.warrantyYears = warrantyYears;
    }

    public int getWarrantyYears() {
        return warrantyYears;
    }

    @Override
    public void accept(Visitor visitor) {
        visitor.visitElectronics(this);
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
