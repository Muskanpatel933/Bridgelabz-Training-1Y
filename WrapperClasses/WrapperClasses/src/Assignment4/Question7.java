package Assignment4;

import java.util.ArrayList;
import java.util.Collections;

public class Question7 {
    public void wrapperObjectsInCollections(){
        double[] prices={10,5,20.0,35.75,5.5};

        ArrayList<Double> priceList=new ArrayList<>();
        for(double p: prices){
            priceList.add(p);
        }
        double highest= Collections.max(priceList);

        double sum=0;
        for(double p : priceList){
            sum +=p;
        }
        double average = sum/priceList.size();

        System.out.println("ArrayList: " +priceList);
        System.out.println("Highest price "+highest);
        System.out.println("Average price  "+average);
    }
    public static void main(String[] args){
        Question7 q7=new Question7();
        q7.wrapperObjectsInCollections();
    }
}
