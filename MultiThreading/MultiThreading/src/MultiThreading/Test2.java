package MultiThreading;

import java.util.ArrayList;
import java.util.List;

public class Test2 {

        public static void main(String[] args){
            List<String> list=new ArrayList<>();
            list.add("Muskan");
            list.add("Ritika");
            list.add("Suman");
            list.add("Ram");
            list.add("Raunak");
            list.add("Moni");
            list.add("Shalu");


            boolean a=list.isEmpty();
            System.out.println(a);
            boolean b=list.contains("Ram");
            System.out.println(b);

            String x= list.get(0);
            System.out.println(x);
            String y= list.remove(1);
            System.out.println(y);



        }
    }


