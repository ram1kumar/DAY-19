
package com.codegnan.oopexamples;


public class Main {
    public static void main(String[] args) {
        Coffee c1 = new Coffee("Coffee1", "Small", true);
        Coffee c2 = new Coffee("Coffee2", "Medium", false);
        Coffee c3 = new Coffee("Coffee3", "Large", true);

        c1.displayOrder();
        c2.displayOrder();
        c3.displayOrder();
    }
}