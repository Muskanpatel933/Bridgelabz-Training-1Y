package com.gla.level2;

public class UnitConvertor {
    public static double convertKmToM(double Km ){
        double Km2miles = 0.621371;
        return Km * Km2miles;
    }
    public static double convertMilesToKm(double Miles){
        double miles2km = 1.60934;
        return Miles * miles2km;
    }
    public static double convertMeterToFeet(double Meter){
        double meters2feet = 3.28084;
        return Meter * meters2feet;
    }
    public static double convertFeetToMeter(double Feet){
        double feet2meters = 0.3048;
        return Feet * feet2meters;
    }
    public static void main(String[] args){
        System.out.println("5 km to mile"+convertKmToM(5));
        System.out.println("10 miles to km" +convertMilesToKm(10));
        System.out.println("2 meter to feet" +convertMeterToFeet(2));
        System.out.println("10 feet to meter" +convertFeetToMeter(10));
    }
}
