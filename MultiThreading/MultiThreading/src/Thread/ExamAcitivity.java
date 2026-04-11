package Thread;

public class ExamAcitivity implements Runnable{
    private String activity;
    private int delay;

    public ExamAcitivity(String activity,int delay){
        this.activity=activity;
        this.delay=delay;
    }
    public void run(){
    try {
        Thread.sleep(delay * 1000);
        System.out.println("Starting " + activity + "" + Thread.currentThread().getState());
        Thread.sleep(2000);
        System.out.println(activity);
    } catch (InterruptedException e){
        e.printStackTrace();
    }
    }
}


 class ExamHall{
    public static void main(String[] args){

        Thread entry = new Thread(new ExamAcitivity("Student Entry", 0));
        Thread papers=new Thread(new ExamAcitivity("Paper Distribution",5));
        Thread attendence=new Thread(new ExamAcitivity("Attendence",10));

        papers.setPriority(10);
        attendence.setPriority(8);
        entry.setPriority(5);

        entry.start();
        papers.start();
        attendence.start();
    }
}