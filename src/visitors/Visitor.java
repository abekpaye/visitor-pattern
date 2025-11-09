package visitors;

import products.Clothing;
import products.Electronics;
import products.Grocery;

public interface Visitor {
    void visitElectronics(Electronics electronics);
    void visitClothing(Clothing clothing);
    void visitGrocery(Grocery grocery);
}