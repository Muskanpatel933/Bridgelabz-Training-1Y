package com.gla.level3;

public class Product {
    private String name;
    private double price;

    private static int totalProducts = 0;

    public Product(String name, double price) {
        this.name = name;
        this.price = price;
        totalProducts++;
    }

    public void DisplayProductDetails() {
        System.out.println("Product name" + name);
        System.out.println("Product price" + price);

    }

    public static void displayTotalProductts() {
        System.out.println("Total product " + totalProducts);
    }

    public static void main(String[] args) {
        Product p1 = new Product("BMW", 99999);
        Product p2 = new Product("Porsche", 9999);
        p1.DisplayProductDetails();
        p2.DisplayProductDetails();
    }
}

