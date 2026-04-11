package Thread;

public class HomeDevice extends Thread{
    private String deviceName;
    private int interval;
    private int priority;

    public HomeDevice(String name, int interval, int priority){
        this.deviceName=name;
        this.interval=interval;
        this.priority=priority;
        this.setPriority(priority);
    }
    public void run(){
        for(int i=1;i<=5;i++){
            System.out.println(""+deviceName+ "" +i+"");
            try{
                Thread.sleep(interval*1000);
            } catch(InterruptedException e){
                e.printStackTrace();
            }
        }
        System.out.println(deviceName);
    }

}

class SmartPhone{
    public static void main(String[] args){
        new HomeDevice("Security Camera", 3,10).start();
        new HomeDevice("Temperature Sensor", 5,7).start();
        new HomeDevice("Door Lock Moniter" , 6,5).start();
    }
}
