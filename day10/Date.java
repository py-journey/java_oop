import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Date {
    public static void main(String[] args) {
        /*
        LocalDate 日期
        LocalTime 时间
        LocalDateTime 日期和时间
        DateTimeFormatter 日期格式化
        Period 计算日期间隔
        Duration 计算时间间隔
        */

        //LocalDate
        LocalDate date = LocalDate.now();
        System.out.println(date);

        //常用方法
        System.out.println(date.getYear());
        System.out.println(date.getMonthValue());
        System.out.println(date.getDayOfMonth());

        //LocalDateTime
        LocalDateTime now = LocalDateTime.now();
        System.out.println(now);

        //DateTimeFormatter日期格式化
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyy年MM月dd日");
        String result = date.format(formatter);
        System.out.println(result);
    }
}
