package Status;

import java.util.Random;

public enum DishKind {
    LARGE_PORTION_DISHES,SMALL_PORTION_DISHES,PASTA,EVERYTHING_OK;
    //偏好为所有都行的，就看哪个排队时间少选哪个菜
    public static DishKind GetRandomDish(){
        DishKind[]dish= DishKind.values();
        Random random=new Random();
        return dish[random.nextInt(dish.length)];
    }
}
