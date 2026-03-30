package com.gla.level3;

public class Vehicle {
    private String name;
    private String type;
    private static double registration = 800;

    public Vehicle(String name, String type){
        this.name= name;
        this.type= type;
    }
    public void DisplayVehicleDetails(){
        System.out.println("Owner of vehicle" +name);
        System.out.println("vehicle type" +type);
    }
    public static void updateRegistrationFees(double newFees){
        registration = newFees;
}
public static void main(String[] args){
        Vehicle v1= new Vehicle("BMW", "8 Series Gran Coupe");
        Vehicle v2 = new Vehicle("Porsche", "Macan");
        v1.DisplayVehicleDetails();
        v2.DisplayVehicleDetails();
}
}
