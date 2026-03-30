package com.gla.level1;

public class MobilePhone {
    private String brand;
    private String name;
    private double price;

    public MobilePhone(String brand, String name, double price){
        this.brand = brand;
        this.name = name;
        this.price = price;
    }
    public void  displayMobilePhoneDetails(){
        System.out.println("Mobile phone brand name" +brand);
        System.out.println("Mobile phone name" +name);
        System.out.println("Mobile price" +price);
    }
    public static void main(String[] args){
        MobilePhone phone1  = new MobilePhone("Apple inc" , "iPhone 20", 1000.00);
        MobilePhone phone2 = new MobilePhone("Samsung","Galaxy S24" , 899.00);
        phone1.displayMobilePhoneDetails();
        phone2.displayMobilePhoneDetails();
    }
}
