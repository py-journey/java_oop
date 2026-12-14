public class main3 {
    public static void main(String[] args) {
        //创建manager对象
        Manager m = new Manager("jack",1000.0,2000.0);
        System.out.println(m.name);
        System.out.println(m.salary);
        System.out.println(m.bonus);


        m.work();
    }
}
