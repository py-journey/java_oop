import java.util.List;

public class ArrayUtils2 {
    //定义三个方法
    //1.getFirst() 使用泛型方法
    public static <T> T getFirst(List<T> list){
        //判断是否为空
        if (list==null || list.isEmpty()){
            return null;
        }
        return list.get(0);
    }

    //2.printArray() 使用泛型方法
    public static <T> void printArray(T[] arr){
        //判断是否为空
        if (arr==null){
            System.out.println("数组为空~");
        }
        //遍历打印
        for (T item : arr) {
            System.out.println(item);
        }
        System.out.println();
    }

    //3.getMax()
}
