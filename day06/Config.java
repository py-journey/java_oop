public class Config {

    //属性
    static final String SYSTEM_NAME = "StudentSystem";
    static int userCount = 0;

    //构造方法
    public Config(){
        userCount++;
    }

    //静态方法
    public static void showCount(){
        System.out.println("当前对象数量："+userCount);
    }
}
