import Status.DishKind;

import java.util.ArrayDeque;
import java.util.Queue;

public class FoodWindow implements Runnable{
    public DishKind dishKind;
    private Queue<Student>queue=new ArrayDeque<>();
    private static int asc=1;
    int id;
    int waitingtime=0;
    Object queueLock=new Object();
    WindowGroup group;
    FoodWindow(DishKind _dishKind,WindowGroup _group){
        dishKind=_dishKind;
        id=asc++;
        group=_group;
    }
    public void run(){
        while(Canteen.running){
            Student student=null;
            synchronized (queueLock){
               if(queue.isEmpty()&&Canteen.running){
                   try {
                       queueLock.wait();
                   } catch (InterruptedException e) {
                       throw new RuntimeException(e);
                   }
               }
               if(!Canteen.running){
                   break;
               }
               student=queue.poll();
                try {
                    Thread.sleep(student.getFoodTime*Canteen.time);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
                waitingtime-=student.getFoodTime;
                group.canteen.getSeat(student);
            }
        }
    }
    public void addStudent(Student student){
        synchronized(queueLock){
            queue.add(student);
            student.waitForFoodTime=waitingtime;
            waitingtime+=student.getFoodTime;
            queueLock.notifyAll();
        }
    }
}
