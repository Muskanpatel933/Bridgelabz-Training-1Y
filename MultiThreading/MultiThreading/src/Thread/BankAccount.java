package Thread;

import MultiThreading.B;

public class BankAccount implements Runnable{
    private String name;
    private String type;

    public BankAccount(String name, String type){
        this.name=name;
        this.type=type;
    }
    public void run(){
        for(int i=1;i<=3;i++){
            System.out.println(name+""+type);
            try{
                Thread.sleep(2000);
            } catch (InterruptedException e){
                e.printStackTrace();
            }
        }
    }
}


 class BankSimulation{
    public static void main(String[] args){
        Thread t1= new Thread(new BankAccount("Peter", "Premium"));
        Thread t2=new Thread(new BankAccount("Demon", "Regular"));
        Thread t3=new Thread(new BankAccount("Stephan", "Basic"));

        t1.setPriority(Thread.MAX_PRIORITY);
        t2.setPriority(Thread.NORM_PRIORITY);
        t3.setPriority(Thread.MIN_PRIORITY);

        t1.start();
        t2.start();
        t3.start();
    }
}
