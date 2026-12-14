import java.util.ArrayList;

public class StudentManager<T extends Student2> {
    //创建集合
    ArrayList<T> list = new ArrayList<>();

    //添加学生
    public void add(T student){
        list.add(student);
        System.out.println("添加成功："+student);
    }

    //删除学生
    public void remove(int id){
        //遍历学生
        for (int i = 0; i < list.size(); i++) {
            //获取学生索引
            T s = list.get(i);
            if (s.getId()==id){
                list.remove(i);
                System.out.println("删除成功："+id);
                return;
            }
        }
        System.out.println("没有找到 id = " + id + " 的学生");
    }

    //根据id查学生
    public T findById(int id){
        for (T s:list){
            if (s.getId()==id){
                return s;
            }
        }
        return null;
    }

    // 显示全部学生
    public void showAll(){
        //判断list是否为空
        if (list.isEmpty()) {
            System.out.println("暂无学生信息~");
        }
        System.out.println("=======全部学生========");
        for (T s:list){
            System.out.println(s);
        }
    }

    //统计学生数量
    public int getCount(){
        return list.size();
    }

}
