package Thread;

public class SupportTicket extends Thread {
    private int num;
    private String agent;


    public SupportTicket(int num, String agent , int priority){
        this.num=num;
        this.agent=agent;
        this.setPriority(priority);

    }
    public void run(){
        long startTime=System.currentTimeMillis();
        System.out.println("Processing" +agent+ "Ticket"+num+"" +this.getPriority());
        try{
            Thread.sleep((long)(Math.random()*4000)+1000);
        }catch (InterruptedException e){
            e.printStackTrace();
        }
        long duration=(System.currentTimeMillis()-startTime)/100;
        System.out.println("Completed" +num+ "in" +duration+ "" +getName());

    }
}
class SupportSystem{
    public static void main(String[] args){
        SupportTicket t1=new SupportTicket(101," Critical Bug",10);
        SupportTicket t2=new SupportTicket(102,"Feature Request",4);

        t1.start();
        t2.start();
        }
}