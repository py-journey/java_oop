public class Employee {
    //父类属性
    String name;
    Double salary;

    //构造方法
    public Employee(){
    }
    public Employee(String name,Double salary){
        this.name=name;
        this.salary=salary;
    }

    //父类方法
    public void work(){
        System.out.println("普通员工正在工作~");
    }
}
