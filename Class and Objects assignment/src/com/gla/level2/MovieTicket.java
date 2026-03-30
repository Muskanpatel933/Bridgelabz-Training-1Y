package com.gla.level2;

public class MovieTicket {
    private String name;
    private int num;
    private double price;

    public MovieTicket(String name, int num, double price){
        this.name = name;
        this.num=num;
        this.price=price;
    }
    public void bookTicket(int seat, double ticketPrice){
        if(seat>0) {
            this.num = seat;
            this.price = ticketPrice;
            System.out.println("ticket booked successfully for" + name);
        }  else {
            System.out.println("invalid seat number");
        }
    }
    public void displayTicket() {
        System.out.println("Movie name" + name);
        if (num > 0) {
            System.out.println("SEat number" + num);
            System.out.println("ticket price" + price);
        } else {
        }
    }
        public static void main(String[] args){
            MovieTicket ticket1 = new MovieTicket("Inception", 45,300);
            ticket1.displayTicket();
            ticket1.displayTicket();
        }
}
