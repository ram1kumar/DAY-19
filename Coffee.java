
package com.codegnan.oopexamples;

public class Coffee {
    
    String type;
    String size;
    boolean sugar;   

    Coffee(String type, String size, boolean sugar) {
        this.type = type;
        this.size = size;
        this.sugar = sugar;
    }
    
    void displayOrder() {
        System.out.println("Coffee Type: " + type);
        System.out.println("Size: " + size);
        System.out.println("Sugar: " + (sugar ? "Yes" : "No"));
    }}