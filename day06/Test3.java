public class Test3 {
    public static void main(String[] args) {
        //创建对象
        Config c1 = new Config();
        Config c2 = new Config();

        Config.showCount();

        //报错：final修饰不能修改
        //SYSTEM_NAME = "xxx";
    }
}
