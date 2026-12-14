public class Test8 {
    public static void main(String[] args) {
        Box2<Integer> box = new Box2<>();
        Box2<Double> box2 = new Box2<>();
        Box2<Float> box3 = new Box2<>();

        //编译错误实例
        //<T extend Number> --> 不包含String类型
        //Box2<String> box4 = new Box<>();

        box.setValue(20);
        box2.setValue(20.5);
        box3.setValue(20.5f);

        System.out.println(box.getValue());
        System.out.println(box2.getValue());
        System.out.println(box3.getValue());


        CompareBox<Integer> box4 = new CompareBox<>(100);

        System.out.println(box4.isGreaterThan(10));

    }
}
