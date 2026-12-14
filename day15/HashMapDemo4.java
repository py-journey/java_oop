import java.util.HashMap;

public class HashMapDemo4 {
    public static void main(String[] args) {
        //综合案例：写一个简单学生成绩管理程序，使用HashMap存储
        HashMap<String,Integer> scores = new HashMap<>();

        //1.添加五名学生成绩
        scores.put("jack", 90);
        scores.put("mery", 78);
        scores.put("nick", 80);
        scores.put("ikun", 70);
        scores.put("tunk", 95);
        System.out.println(scores);

        System.out.println("==============");

        //2.根据学生姓名查成绩 --> (key --> value)
        System.out.println(scores.get("jack"));
        System.out.println(scores.get("mery"));
        System.out.println(scores.get("nick"));
        System.out.println(scores.get("ikun"));
        System.out.println(scores.get("ikun"));
        System.out.println(scores.get("tunk"));

        System.out.println("==============");

        //3.修改某名学生成绩
        scores.replace("jack",89);
        System.out.println("修改后学生的成绩为："+scores.get("jack"));

        System.out.println("==============");

        //4.遍历所有学生成绩
        //keySet：获取key
        for (String key:scores.keySet()){
            //再根据key获取value
            System.out.println(key+"="+scores.get(key));
        }

        System.out.println("==============");

        //5.统计所有学生平均成绩
        int sum = 0;
        double avg;
        for (String key:scores.keySet()){
            //System.out.println(scores.get(key));
            //根据key-->value,然后加入sum
            sum = sum+scores.get(key);
        }
        System.out.println("所有学生成绩之和："+sum);
        avg = sum / scores.size();
        System.out.println("所有学生平均数为："+avg);


    }
}
