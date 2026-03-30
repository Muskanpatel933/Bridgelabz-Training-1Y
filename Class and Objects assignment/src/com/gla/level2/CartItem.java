package com.gla.level2;

public class CartItem {
    private String name;
    private double price;
    private int quantity;

    public CartItem(String name, double price, int quantity){
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }
    public void AddItemCart(int num ){
        if(num>0){
            quantity +=num;
            System.out.println(num+ " " +name);
        }

    }
    public void RemoveItemCart( int num){
        if(num>0 && num<=quantity){
            quantity -=num;
            System.out.println(num+ " " +name );
        }else{
            System.out.println("not enough item in cart to remove");
        }
    }
    public void DisplayTotalCost(){
        double total = price*quantity;
        System.out.println("Item name" +name);
        System.out.println("Quantity in carts" +quantity);
        System.out.println("Total cost of items" +total);
    }
    public static void main(String[] args){
        CartItem item1 = new CartItem("chocolate" , 50000, 100);
        item1.AddItemCart(2);
        item1.RemoveItemCart(1);
        item1.DisplayTotalCost();
    }
}
