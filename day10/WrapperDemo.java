import java.util.Scanner;

public class WrapperDemo {
    public static void main(String[] args) {
        //案例：键盘输入字符串25，+5 输入两数字之和=30

        Scanner sc = new Scanner(System.in);
        System.out.println("请输入字符串25：");
        String str = sc.next();

        //字符串转成基本数据类型int
        try {
            //字符串str转基本数据类型int
            int num = Integer.parseInt(str);
            //(num+5) --> 必须加括号，+从左开始拼接，最后拼接也是字符串
            System.out.println("字符串转数字后，两数之和："+(num+5));
        }catch (NumberFormatException e){
            System.out.println("输入的不是有效整数~");
        }finally {
            sc.close();
        }
    }
}
