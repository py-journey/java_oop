public class StringBuilderDemo {
    public static void main(String[] args) {
        //StringBuilder：高效管理String字符串

        //创建StringBuilder对象
        StringBuilder sb = new StringBuilder("hello ");

        System.out.println(sb.append("java"));

        System.out.println(sb.delete(0,5));

        //sb.replace()

        //sb.reverse()

        //sb.toString()

        //sb.length()
    }
}
