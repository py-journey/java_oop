import java.util.HashMap;

public class HashMapDemo2 {
    public static void main(String[] args) {
        //统计Hello World 每个单词出现次数
        String text = "Hello World~";

        HashMap<Character,Integer> map = new HashMap<>();

        //遍历字符串中每个字符
        for (int i = 0; i < text.length(); i++) {
            //获取字符
            char c = text.charAt(i);
            //判断字符是否存在，次数+1，次数1
            map.put(c,map.containsKey(c)?map.get(c)+1:1);

        }
        System.out.println(map);
    }
}
