public class Person {
    //静态代码块
    static {
        System.out.println("静态代码块~");
    }
    //实例代码块
    {
        System.out.println("person实例代码块~");
    }
    //构造方法
    Person(){
        System.out.println("person构造方法~");
    }
}
