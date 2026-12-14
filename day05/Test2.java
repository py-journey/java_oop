public class Test2 {
    public static void main(String[] args) {
        //创建对象
        JavaDeveloper jd = new JavaDeveloper();
        System.out.println(jd.name = "jack");
        System.out.println(jd.salary = 2000.0);
        jd.work();

        DataAnalyst da = new DataAnalyst();
        System.out.println(da.name = "mery");
        System.out.println(da.salary = 3000.0);
        da.work();

        //Skill接口不能new 对象，真正创建对象的是实现类
        Skill skill = new JavaDeveloper();
        skill.learn();
    }
}
