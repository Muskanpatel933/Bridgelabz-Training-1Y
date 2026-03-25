package com.gla.level2;

public class UnitConvertorYard {
    public static double convertYards2Feet(double yards) {
        double yards2Feet= 3;
        return yards * yards2Feet;
    }
    public static double convertFeet2Yards(double Feet){
        double feet2yards = 0.333333;
        return Feet * feet2yards;
    }
    public static double convertMeter2inches(double Meter){
        double meter2Inches = 39.3701;
        return Meter * meter2Inches;
    }
    public static double convertInches2Meter(double Inches){
        double inches2meter = 0.0254;
        return Inches * inches2meter;
    }
    public static double convertInches2Cm(double Inches2){
        double inches2Cm = 2.54;
        return Inches2 * inches2Cm;
    }
    public static void main (String[] args){
        System.out.println("2 yards in feet" +convertYards2Feet(2));
        System.out.println("10 feet in yards" +convertFeet2Yards(10));
        System.out.println("5 meter in inches " +convertMeter2inches(5));
        System.out.println("6 inches in meter" +convertInches2Meter(6));
        System.out.println(" 8 inches in cm" +convertInches2Cm(8));
    }
}
