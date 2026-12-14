public class main5 {
    public static void main(String[] args) {
        //创建匿名类对象
        Pay pay = new Pay() {
            @Override
            public void pay() {
                System.out.println("支付宝支付~");
            }
        };
        pay.pay();


        //创建成员内部类对象-->依赖外部对象
        //外部类.内部类 对象 = 外部类对象.new 内部类();
        Member m = new Member();
        Member.member member = m.new member();
        m.study();


        //创建静态内部类对象
        Computer.CPU cpu = new Computer.CPU();
        cpu.run();

    }
}
