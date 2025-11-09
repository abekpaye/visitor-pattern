package visitors;

import products.Clothing;
import products.Electronics;
import products.Grocery;

public class TaxVisitor implements Visitor {

    public static final float ELECTRONICS_TAX = 0.20f;
    public static final float CLOTHING_TAX = 0.08f;
    public static final float GROCERY_TAX = 0.02f;
    public static final String CURRENCY_SYMBOL = "$";
    public static final int DECIMAL_PRECISION = 2;

    @Override
    public void visitElectronics(Electronics electronics) {
        float tax = (float) (electronics.getPrice() * ELECTRONICS_TAX);
        printTax(electronics.getName(), tax);
    }

    @Override
    public void visitClothing(Clothing clothing) {
        float tax = (float) (clothing.getPrice() * CLOTHING_TAX);
        printTax(clothing.getName(), tax);
    }

    @Override
    public void visitGrocery(Grocery grocery) {
        float tax = (float) (grocery.getPrice() * GROCERY_TAX);
        printTax(grocery.getName(), tax);
    }

    private void printTax(String name, float tax) {
        System.out.printf("%s: tax = +%." + DECIMAL_PRECISION + "f%s%n", name, tax, CURRENCY_SYMBOL);
    }
}
