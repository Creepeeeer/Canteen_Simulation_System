import Status.SeatingKind;

import java.util.ArrayDeque;
import java.util.PriorityQueue;
import java.util.Queue;
import java.util.TreeSet;

public class DiningArea implements Runnable{
    private Table[] diningArea;
    private int tableCapacity=10;
    Queue<Student>timeFirstStudent=new ArrayDeque<>(),seatOnlyStudent=new ArrayDeque<>();
    TreeSet<Integer>emptyTable=new TreeSet<Integer>(),haveSeatTable=new TreeSet<Integer>(), fullTable=new TreeSet<Integer>();
    PriorityQueue<Student>eattingStudent=new PriorityQueue<>((a,b)->{
        return a.leavingTime-b.leavingTime;
    });
    Object queueLock=new Object();
    int lastTime;
    boolean beNotify;
    DiningArea(){
        this(5);
    }
    DiningArea(int _tableCapacity){
        tableCapacity=_tableCapacity;
        diningArea =new Table[tableCapacity];
        for(int i=0;i<tableCapacity;i++){
            diningArea[i]=new Table();
            emptyTable.add(i);
        }
    }
    public void run(){
        while(Canteen.running){
            while(!eattingStudent.isEmpty()&&eattingStudent.peek().leavingTime==lastTime){
                 Student student=eattingStudent.poll();
                 if(diningArea[student.tableId].capacity==0){
                     fullTable.remove(student.tableId);
                     haveSeatTable.add(student.tableId);
                 }
                 else if(diningArea[student.tableId].capacity==3){
                     haveSeatTable.remove(student.tableId);
                     emptyTable.add(student.tableId);
                 }
                 diningArea[student.tableId].capacity++;
            }
            synchronized (queueLock){
                while(!emptyTable.isEmpty()){
                    Student student=null;
                    if(!timeFirstStudent.isEmpty()&&!seatOnlyStudent.isEmpty()){
                        int t1=timeFirstStudent.peek().arriveTime+timeFirstStudent.peek().waitForFoodTime+timeFirstStudent.peek().getFoodTime;
                        int t2=seatOnlyStudent.peek().arriveTime+seatOnlyStudent.peek().waitForFoodTime+seatOnlyStudent.peek().getFoodTime;
                        if(t1<=t2){
                            student=timeFirstStudent.poll();
                        }
                        else{
                            student=seatOnlyStudent.poll();
                        }
                    }
                    else if(!timeFirstStudent.isEmpty()){
                        student=timeFirstStudent.poll();
                    }
                    else if(!seatOnlyStudent.isEmpty()){
                        student=seatOnlyStudent.poll();
                    }
                    else{
                        break;
                    }
                    Integer id=emptyTable.pollFirst();
                    student.tableId=id;
                    haveSeatTable.add(id);
                    diningArea[id].capacity--;
                    student.leavingTime=lastTime+student.eattingTime;
                    student.waitForSeatTime=lastTime-student.arriveTime-student.waitForFoodTime-student.getFoodTime;
                    eattingStudent.add(student);
                }
                while(!haveSeatTable.isEmpty()){
                    Student student=null;
                    if(!timeFirstStudent.isEmpty()){
                        student=timeFirstStudent.poll();
                    }
                    else break;
                    Integer id=haveSeatTable.pollFirst();
                    student.tableId=id;
                    diningArea[id].capacity--;
                    student.leavingTime=lastTime+student.eattingTime;
                    student.waitForSeatTime=lastTime-student.arriveTime-student.waitForFoodTime-student.getFoodTime;
                    eattingStudent.add(student);
                    if(diningArea[id].capacity>0)
                        haveSeatTable.add(id);
                    else
                        fullTable.add(id);
                }
                beNotify=false;
                if(eattingStudent.isEmpty()){
                    try {
                        queueLock.wait();
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }
                }
                else{
                    int nextTime=eattingStudent.peek().leavingTime;
                    try {
                        queueLock.wait((nextTime-lastTime)*Canteen.time);
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }
                    if(!beNotify){
                        lastTime=nextTime;
                    }
                }
            }
        }
    }
    void getSeat(Student student){
        synchronized (queueLock){
            if(student.seatingKind== SeatingKind.TIME_FIRST){
                timeFirstStudent.add(student);
            }
            else{
                seatOnlyStudent.add(student);
            }
            lastTime=student.arriveTime+student.waitForFoodTime+student.getFoodTime;
            beNotify=true;
            queueLock.notifyAll();
        }
    }
}
