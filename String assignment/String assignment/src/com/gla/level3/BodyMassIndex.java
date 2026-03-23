package com.gla.level3;

import java.sql.SQLOutput;
import java.util.Scanner;

public class BodyMassIndex {
    public static String[] calculateBMIAndStatus(double weight, double heightCm){
        double heightMeter = heightCm/100.0;
        double bmi=weight/(heightMeter*heightMeter);
        String status;
        if(bmi <= 18.4) status="Underweight";
        else if(bmi<=24.9) status="Normal";
        else if(bmi<=39.9) status="Overweight";
        else status="Obese";
        return new String[]
                {String.format("%.2f" ,bmi),status};
    }
    public static void main(String[] args){
        Scanner sc= new Scanner(System.in);
        double[][] personData = new double[10][2];
        String[][] results = new String[10][4];
        for(int i=0; i<10;i++){
            System.out.println("Enter details for person" +(i+1));
            System.out.println("Weight(kg)");
            personData[i][1] = sc.nextDouble();
            String[] bmiResult = calculateBMIAndStatus(personData[i][0],personData[i][1]);
            results[i][0]=String.valueOf(personData[i][1]);
            results[i][1]=String.valueOf(personData[i][0]);
            results[i][2]=bmiResult[0];
            results[i][3]=bmiResult[1];
        }
        for(int i=0;i<10;i++) {
            System.out.println(results[i][0] + "" + results[i][1] + "" + results[i][2] + "" + results[i][3]);
        }
        }
    }


