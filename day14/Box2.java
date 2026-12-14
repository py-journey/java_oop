public class Box2<T extends Number> {
    //<T extend Number> 定义时限制类型范围
    //<? extend Number> 使用时限制类型范围
    private T value;

    //GETRER SETTER方法
    public void setValue(T value){
        this.value=value;
    }
    public T getValue(){
        return value;
    }
}
