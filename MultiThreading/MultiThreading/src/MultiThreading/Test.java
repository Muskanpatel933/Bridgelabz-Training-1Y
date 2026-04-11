package MultiThreading;

import java.util.List;
import java.util.ArrayList;

public class Test {
    public static void main(String[] args){
        List<Integer> list=new ArrayList<>();
        list.add(10);
        list.add(23);
        list.add(44);
        list.add(43);
        list.add(51);
        list.add(32);
        list.add(21);


        boolean a=list.isEmpty();
        System.out.println(a);
        boolean b=list.contains(10);
        System.out.println(b);

        int x= list.getFirst();
        System.out.println(x);
        int y= list.remove(1);
        System.out.println(y);



    }
}
