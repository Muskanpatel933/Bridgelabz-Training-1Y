package com.gla.level3;

import java.sql.SQLOutput;
import java.util.Random;

public class FootballTeamStats {
    public static void main(String[] args){
        int[] heights = new int[11];
        Random random = new Random();
        for(int i =0; i<heights.length; i++){
            heights[i] =  random.nextInt(101) + 150;

        }
        System.out.println("Players heigth");
        for(int h: heights)
            System.out.println(h + " ");
        System.out.println("Shortest height" +findShortest(heights) );
        System.out.println("Tallest height" +findTallest(heights));
        System.out.println("Mean height " +String.format("%.2f", findmean(heights)));
    }
    public static int findSum(int[] array){
        int sum=0;
        for(int val: array){
            sum +=val;
        }
        return sum;
    }
    public static double findmean(int[] array){
        return (double) findSum(array);
    }
    public static int findShortest(int[] array){
        int min = array[0];
        for(int val: array){
            if(val<min)min=val;
        }
        return min;
    }
    public static int findTallest(int[] array){
        int max = array[0];
        for(int val: array){
            if(val>max)max=val;
        }
        return max;
    }
}
