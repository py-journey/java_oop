public class JavaDeveloper extends Emp implements Skill{
    //重写父类抽象类方法
    @Override
    public void work(){
        System.out.println("正在编写java代码~");
    }

    @Override
    public void learn(){
        System.out.println("Java工程师，正在学习OOP~");
    }
}
