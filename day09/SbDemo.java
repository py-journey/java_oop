public class SbDemo {
    public static void main(String[] args) {
        //案例：反转字符串
        String s = "abcdefg";

        StringBuilder sb = new StringBuilder(s);

        System.out.println(sb.reverse());
    }
}
