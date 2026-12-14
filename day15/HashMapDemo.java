import java.util.HashMap;

public class HashMapDemo {
    public static void main(String[] args) {
        /*
          HashMap集合：通过key-value存储数据
                      ArrayList通过下标获取数据
          HashMap底层：数组+链表+红黑树
        */

        HashMap<String,Integer> map = new HashMap<>();
        //HashMap常用方法
        // 1.添加数据
        map.put("python",78);
        map.put("javascript",90);
        map.put("rust",80);
        map.put("golang",85);
        map.put("solidity",95);

        // 2.获取数据
        System.out.println(map);
        //通过key获取value
        System.out.println(map.get("rust"));

        // 判断是否存在 Key --> containsKey
        System.out.println(map.containsKey("golang"));

        // 判断是否存在 Value --> containsKey
        System.out.println(map.containsValue("90"));

        // 删除数据 --> remove
        // 输出的是删除的数据
        System.out.println(map.remove("solidity"));

        // 获取集合大小 --> size
        System.out.println(map.size());

        // 遍历集合
        //KeySet 获取所有key
        //map.get(key) 根据key获取value
        for (String key: map.keySet()){
            System.out.println(key+"="+map.get(key));
        }
    }
}
