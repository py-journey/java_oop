import java.text.SimpleDateFormat;
import java.util.Date;

public class day02 {
    public static void main(String[] args) throws Exception {
        /*
     假设，你初恋的出生年月日为:2000-11-11
     请用字符串表示这个数据，并将其转换为:2000年11月11日

     创建一个Date对象表示2000年11月11日
     创建一个SimpleDateFormat对象，并定义格式为年月日把时间变成:2000年11月11日
       */

        //定义字符串日期
        String str = "2000-11-11";
        //解析
        SimpleDateFormat sdf = new SimpleDateFormat("yyy-MM-dd");
        Date date = sdf.parse(str);

        SimpleDateFormat sdf2 = new SimpleDateFormat("yyy年MM月dd日");
        String result = sdf2.format(date);
        System.out.println(result);

        //字符串-->日期-->字符串


    }
}
