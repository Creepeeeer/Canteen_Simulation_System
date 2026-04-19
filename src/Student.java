import Status.DishKind;
import Status.SeatingKind;

public class Student {
    String id=null;
    DishKind dishKind= DishKind.GetRandomDish();//食物偏好
    SeatingKind seatingKind= SeatingKind.GetRandomSeat();//座位偏好
    int arriveTime;//到达食堂的时间
    int waitForFoodTime=0;//打菜排队需要的时间
    int getFoodTime;//打菜需要的时间
    int waitForSeatTime=0;//等座位需要的时间
    int eattingTime;//吃饭需要的时间
    int leavingTime;
    int tableId;//坐的桌子的编号
}
