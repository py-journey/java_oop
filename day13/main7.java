public class main7 {
    public static void main(String[] args) {
        StudentManager<Student2> manager = new StudentManager<>();

        // 添加学生
        manager.add(new Student2(1, "张三", 18));
        manager.add(new Student2(2, "李四", 19));
        manager.add(new Student2(3, "王五", 20));

        // 显示全部
        manager.showAll();

         //查询 id = 2
//        Student2 s = manager.findById(2);
//        System.out.println("查询结果：" + s);

        System.out.println(manager.findById(2));

        // 删除 id = 1
        manager.remove(1);

        // 再次显示全部
        manager.showAll();

        // 学生数量
        System.out.println("学生总数：" + manager.getCount());
    }
}
