public class HashMapDemo3 {
    public static void main(String[] args) {
        //HashMap两个Key是否相同
        String a = new String("java");
        String b = new String("java");

        // == --> 判断两个对象是否相同
        System.out.println(a==b);

        // equals --> 判断两个值是否相同
        System.out.println(a.equals(b));

        //hashcode --> 计算哈希值
        System.out.println(a.hashCode());

        System.out.println(b.hashCode());

        /*
        如果两个对象equals相等，则hashcode也相等
        反之不成立
        */
    }
}
