import Status.DishKind;
import sun.awt.FontDescriptor;

import java.awt.*;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Queue;
import java.util.Set;
import java.util.TreeSet;
import java.lang.Math;

public class Canteen {
    WindowGroup largeDishWindow,smallDishWindow,pastaWindow;
    DiningArea diningArea;
    int largeDishCount=1,smallDishCount=1,pastaCount=1,tableCount=10;
    int openingtime=1000;//餐厅营业时间 单位s
    static boolean running=true;
    static int rate=1;//仿真倍率,默认为一倍
    static int time=1000/rate;
    Canteen(){
        this(1,1,1,10);
    }
    Canteen(int _largeDishCount,int _smallDishCount,int _pastaCount,int _tableCount){
        largeDishCount=_largeDishCount;
        smallDishCount=_smallDishCount;
        pastaCount=_pastaCount;
        tableCount=_tableCount;
        largeDishWindow=new WindowGroup(largeDishCount,DishKind.LARGE_PORTION_DISHES,this);
        smallDishWindow=new WindowGroup(smallDishCount,DishKind.SMALL_PORTION_DISHES,this);
        pastaWindow=new WindowGroup(pastaCount,DishKind.PASTA,this);
        diningArea =new DiningArea(tableCount);
        work();
    }
    void addStudent(Student student){
        if(student.dishKind==DishKind.LARGE_PORTION_DISHES){
            largeDishWindow.addStudent(student);
        }
        else if(student.dishKind==DishKind.SMALL_PORTION_DISHES){
            smallDishWindow.addStudent(student);
        }
        else if(student.dishKind==DishKind.PASTA){
            pastaWindow.addStudent(student);
        }
        else{
            int largeDishWaitingTime=largeDishWindow.waitingTime();
            int smallDishWaitingTime=smallDishWindow.waitingTime();
            int pastaWaitingTime=pastaWindow.waitingTime();
            int mi=Math.min(Math.min(largeDishWaitingTime,smallDishWaitingTime),pastaWaitingTime);
            if(mi==largeDishWaitingTime){
                largeDishWindow.addStudent(student);
            }
            else if(mi==smallDishWaitingTime){
                smallDishWindow.addStudent(student);
            }
            else{
                pastaWindow.addStudent(student);
            }
        }
    }
    void getSeat(Student student){
        diningArea.getSeat(student);
    }
    void work(){
        while(openingtime>0){

            openingtime-=rate;
        }
        running=false;
    }
}
