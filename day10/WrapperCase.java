import java.time.LocalDate;

public class WrapperCase {
    public static void main(String[] args) {
        //需求：实现一个简单的用户信息处理程序
        String name = "JavaStudent";
        String age = "20";

        //判断是否包含 --> java
        System.out.println(name.contains("Java"));

        //拼接个人信息输出
        StringBuilder sb = new StringBuilder();
        sb.append("姓名：");
        sb.append(name);
        sb.append("年龄：");
        sb.append(age);

        //年龄转换成整数
        int age_num = Integer.valueOf(age);
        System.out.println(age_num+1);

        //LocalDate获取当前日期
        LocalDate date = LocalDate.now();
        System.out.println(date);
    }
}
