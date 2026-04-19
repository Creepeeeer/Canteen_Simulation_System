package Status;

import java.util.Random;

public enum SeatingKind {
    SEARCHING_FOR_FRIEND,TIME_FIRST,SEAT_BY_MYSELF;//先保留这两种吧，一个是有空就坐（追求时间），一个是找空桌子一个人坐,剩下的找朋友先不实现
    public static SeatingKind GetRandomSeat(){
        SeatingKind[]seat= SeatingKind.values();
        Random random=new Random();
        return seat[random.nextInt(seat.length)];
    }
}
