public class CompareBox<T extends Comparable<T>>{
    private T value;

    //构造方法
    public CompareBox(T value){
        this.value=value;
    }

    //比较方法
    public boolean isGreaterThan(T other){
        //return value.compareTo(other) > 0;
        // value是创建对象时存入的参数；other是调用比较方法时传入的参数
        //调用这个方法，先拿value和other比较 --> 得到一个数字，再拿这个数字和0比较 --> 得到true/false
        int result = value.compareTo(other);

        if (result>0){
            return true;
        }else {
            return false;
        }
    }
}
