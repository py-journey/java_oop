public class Manager extends Emp {
    //子类属性
    Double bonus;

    //调用父类构造方法
    public Manager(String name,Double salary,Double bonus){
        super(name,salary);
        this.bonus=bonus;
    }


    //重写父类work方法
    @Override
    public void work(){
        System.out.println("经理正在管理员工~");
    }
}
