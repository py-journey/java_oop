public class Wrapper {
    public static void main(String[] args) {
        //包装类：基本数据类型 --> 包装类（使它变成对象能调用更多方法）

        //一：写法
        //第一种写法：每次 new 包装类对象 --> 缺点：每次new对象开辟空间，占内存
        Integer i1 = new Integer(100);
        System.out.println(i1);

        Integer i2 = new Integer("100");
        System.out.println(i2);

        //第二种写法：使用valueOf方法 --> 节省内存
        Integer i3 = Integer.valueOf(100);
        System.out.println(i3);

        Integer i4 = Integer.valueOf("100");
        System.out.println(i4);

        //二：拆装箱
        //装箱：基本类型 --> 包装类
        Integer i5 = 111;
        System.out.println(i5);
        //拆箱：包装类 --> 基本类型
        Integer i6 = 222;
        int i7 = i6;
        System.out.println(i7);

        //常见转换
        //int --> string
        String c = String.valueOf(100);
        System.out.println(c);

        //string --> int
        int n = Integer.parseInt("2000000");
        System.out.println(n);

        //string --> double
        double d = Double.parseDouble("199.9");
        System.out.println(d);

    }
}
