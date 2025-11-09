package visitors;

import products.Clothing;
import products.Electronics;
import products.Grocery;

public class DiscountVisitor implements Visitor {

    public static final float ELECTRONICS_DISCOUNT = 0.10f;
    public static final float CLOTHING_DISCOUNT = 0.15f;
    public static final float GROCERY_DISCOUNT = 0.05f;
    public static final String CURRENCY_SYMBOL = "$";
    public static final int DECIMAL_PRECISION = 2;

    @Override
    public void visitElectronics(Electronics electronics) {
        float discount = (float) (electronics.getPrice() * ELECTRONICS_DISCOUNT);
        printDiscount(electronics.getName(), discount);
    }

    @Override
    public void visitClothing(Clothing clothing) {
        float discount = (float) (clothing.getPrice() * CLOTHING_DISCOUNT);
        printDiscount(clothing.getName(), discount);
    }

    @Override
    public void visitGrocery(Grocery grocery) {
        float discount = (float) (grocery.getPrice() * GROCERY_DISCOUNT);
        printDiscount(grocery.getName(), discount);
    }

    private void printDiscount(String name, float discount) {
        System.out.printf("%s: discount = -%." + DECIMAL_PRECISION + "f%s%n", name, discount, CURRENCY_SYMBOL);
    }
}
