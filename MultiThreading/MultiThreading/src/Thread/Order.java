package Thread;

public class Order implements Runnable{
    private String id;
    private int time;

    public Order( String id, int time){

        this.id=id;
        this.time=time;
    }
    public void run(){
        String agent=Thread.currentThread().getName();
            System.out.println(id+""+agent);
            try{
                Thread.sleep(time*10000);
            }catch (InterruptedException e){
                e.printStackTrace();
            }
        System.out.println(id+"Deliverd by  "+agent+"in  "+time);
        }
    }

    class FoodDelivery{
    public static void main(String[] args){
        Thread t1=new Thread(new Order("Express delivery",2));
        Thread t2=new Thread(new Order("Standard",5));
        Thread t3=new Thread(new Order("Economy",3));
         t1.setPriority(10);
         t2.setPriority(5);
         t3.setPriority(1);

         t1.start();
         t2.start();
         t3.start();
    }
}
