import java.util.ArrayList;
import java.util.List;

public class PrintDemo {
    //定义泛型方法 --> 打印不同类型的数据
    public static <T> void print(T value){
        System.out.println(value);
    }

    //泛型方法并且返回值
    public static <T> T getFirst(List<T> list){
        return list.get(0);
    }


    public static void main(String[] args) {
        //调用print方法打印不同类型数据
        print(100);
        print(20.5);
        print(20.5f);
        print("Hello World~");
        print(true);


        List<String> list = new ArrayList<>();
        list.add("jack");
        list.add("mery");

        //调用getFirst方法
        System.out.println(getFirst(list));
    }
}
