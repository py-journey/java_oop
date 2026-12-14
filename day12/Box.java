public class Box<T> {
    private T value;

    //setValue方法
    public void setValue(T value){
        this.value=value;
    }
    //getValue方法
    public T getValue() {
        return value;
    }

    @Override
    public String toString() {
        return "Box{" +
                "value='" + value + '\'' +
                '}';
    }
}
