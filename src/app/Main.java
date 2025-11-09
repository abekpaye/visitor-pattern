package app;

import cart.ShoppingCart;
import products.Clothing;
import products.Electronics;
import products.Grocery;
import visitors.DiscountVisitor;
import visitors.TaxVisitor;

public class Main {
    public static void main(String[] args) {
        Electronics iPhone17 = new Electronics("Iphone 17", 1000f, 2);
        Clothing whiteTShirt = new Clothing("White t-shirt", 50f, "M");
        Grocery applePack1kg = new Grocery("Apple Pack (1kg)", 10f, 7);

        ShoppingCart cart = new ShoppingCart();
        cart.addItem(iPhone17);
        cart.addItem(whiteTShirt);
        cart.addItem(applePack1kg);

        System.out.println("--- Applying Discount Visitor ---");
        cart.applyVisitor(new DiscountVisitor());

        System.out.println("\n--- Applying Tax Visitor ---");
        cart.applyVisitor(new TaxVisitor());
    }
}
