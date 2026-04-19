import Status.DishKind;
import java.util.TreeSet;
public class WindowGroup {
    DishKind dishKind;
    int windowCount=1;
    Canteen canteen;
    TreeSet<FoodWindow>group=new TreeSet<FoodWindow>((a,b)->{
        if(a.waitingtime!=b.waitingtime){
            return a.waitingtime-b.waitingtime;
        }
        else return a.id-b.id;
    });
    WindowGroup(DishKind _dishKind,Canteen _canteen){
        this(1,_dishKind,_canteen);
    }
    WindowGroup(int _windowCount,DishKind _dishKind,Canteen _canteen){
        windowCount=_windowCount;
        canteen=_canteen;
        dishKind=_dishKind;
        for(int i=0;i<windowCount;i++){
            FoodWindow temp=new FoodWindow(dishKind,this);
            group.add(temp);
        }
    }
    int waitingTime(){
        return group.first().waitingtime;
    }
    void addStudent(Student student){
        FoodWindow foodWindow=group.pollFirst();
        foodWindow.addStudent(student);
        group.add(foodWindow);
    }
}
