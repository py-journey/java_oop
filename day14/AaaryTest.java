import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.List;

public class AaaryTest {
    public static void main(String[] args) {
        List<Integer> list = new ArrayList<>();
        list.add(10);
        list.add(20);
        System.out.println("第一个元素："+ArrayUtils2.getFirst(list));


        Integer[] intarr = {12,45,90,20,13};
        String[] strarr = {"jack","mery","nick"};
        ArrayUtils2.printArray(intarr);
        ArrayUtils2.printArray(strarr);
    }
}
