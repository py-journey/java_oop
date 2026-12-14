import java.util.Scanner;

public class LoginTry {
    public static void main(String[] args) {
        //调用login方法
        try {
            login("admin","123456");
        }catch (IllegalArgumentException e){
            System.out.println("登录失败："+e.getMessage());
        }finally {
            System.out.println("登录流程结束~");
        }
    }

    //login方法
    public static void login(String uname,String pw){
        String username = "admin";
        String password = "123qw56";

        //判断用户名和密码是否为空  --> 抛出异常
        if (username == null || username.isEmpty()){
            //手动抛出异常
            throw new IllegalArgumentException("用户名不能为空~");
        }

        //判断密码是否小于6位  --> 抛出异常
        if (password == null || password.length() < 6){
            throw new IllegalArgumentException("密码不能少于6位~");
        }
        //用户名和密码正确  --> 登录成功
        if (username.equals("admin") && password.equals("123456")){
            System.out.println("登录成功~");
        }else {
            throw new IllegalArgumentException("用户名或密码错误~");
        }
    }
}
