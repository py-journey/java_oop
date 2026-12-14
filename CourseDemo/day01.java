import javax.xml.crypto.Data;
import java.text.SimpleDateFormat;
import java.util.Date;

public class day01 {
    public static void main(String[] args) throws Exception{
        //创建时间对象，获取当前时间
        System.out.println(new Date());

        //创建日期对象，当前毫秒转为日期对象
        System.out.println(new Date(0L));


        Date d = new Date();
        long time = System.currentTimeMillis();
        d.setTime(time);
        System.out.println(d);


        //`public Date parse(String source)`：将字符串解析为Date对象
        //字符串时间
        String str = "2026-12-8 9:30:10";
        //格式化
        SimpleDateFormat sdf = new SimpleDateFormat(str);
        //字符串转日期
        Date date = sdf.parse(str);
        System.out.println(date);


        //`public String format(Date date)`：将Date对象格式化为字符串。
        SimpleDateFormat sdf1 = new SimpleDateFormat();
        Date d1 = new Date(0L);  //0L:代表1970:00:00
        //日期转字符串
        String str1 = sdf1.format(d1);
        System.out.println(str1);

        SimpleDateFormat sdf2 = new SimpleDateFormat("yy年MM月dd日 HH:mm:ss");
        String str2 =sdf2.format(d1);
        System.out.println(str2);
    }
}
