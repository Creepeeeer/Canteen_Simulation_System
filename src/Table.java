public class Table {
    private Student[]table =new Student[4];//桌子大小就规定成4吧感觉比较符合食堂
    int capacity=4;
    int id;
    static int asc_id;
    Table(){
        id=asc_id++;
    }

}
