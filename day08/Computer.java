public class Computer {
    private static String brand="联想";

    //静态内部类
    static class CPU{
        public void run(){
            System.out.println(brand+"CPU运行~");
        }
    }
}
