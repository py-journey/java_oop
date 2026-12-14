public class ArrayUtils {
    public static void main(String[] args) {
        String[] names = {"Jack","mery","nick"};
        Integer[] numbers = {12,13,14};
        Double[] prices = {1.2,1.3,1.5};

        printArray(names);
        printArray(numbers);
        printArray(prices);

    }

    //定义泛型方法
    public static <T> void printArray(T[] arr){
        //普通for循环
//        for (int i = 0; i <arr.length; i++) {
//            System.out.println(arr[i]);
//        }
        //增强for循环
        for (T element:arr){
            System.out.println(element);
        }
    }
}
