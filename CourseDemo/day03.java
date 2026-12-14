import java.text.SimpleDateFormat;
import java.util.Date;

public class day03 {
    public static void main(String[] args) throws Exception {
        String birthdayStr = "2001年09月02日";           // 修正：补全格式
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy年MM月dd日"); // 修正：nn -> dd

        Date birthday = sdf.parse(birthdayStr);           // 解析生日字符串
        long birthdayTime = birthday.getTime();          // 生日的时间戳

        long nowTime = System.currentTimeMillis();       // 当前时间戳
        long diff = nowTime - birthdayTime;              // 相差的毫秒数

        System.out.println("出生至今的毫秒数: " + diff);
        System.out.println("出生至今的天数: " + diff / 1000 / 60 / 60 / 24);
    }
}
