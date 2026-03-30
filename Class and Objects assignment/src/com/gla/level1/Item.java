package com.gla.level1;

import org.w3c.dom.ls.LSOutput;

public class Item {
    private int code;
    private String name;
    private double price;

    public Item(int code, String name, double price) {
        this.code = code;
        this.name = name;
        this.price = price;
    }

    public void displayItemDetails() {
        System.out.println("Item code " + code);
        System.out.println("Item name" + name);
        System.out.println("Item price" + price);
    }

    public double calculateTotalCost(int quantity) {
        return price * quantity;
    }

    public static void main(String[] args) {
        Item myItem = new Item(500, "Dyson", 500000);
        myItem.displayItemDetails();
        int quantity = 3;
        double total = myItem.calculateTotalCost(quantity);
        System.out.println("Total cost for" + quantity + "units " + total);

    }
}