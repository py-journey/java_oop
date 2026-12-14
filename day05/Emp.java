public abstract class Emp {
    //抽象类

    //属性
    String name;
    Double salary;

    //构造方法
    public Emp(){
    }
    public Emp(String name,Double salary){
        this.name=name;
        this.salary=salary;
    }

    //普通方法
    public void showInfo(){
    }

    //抽象方法
    public abstract void work();
}
