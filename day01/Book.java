public class Book {
    //属性
    String title;
    Double price;

    //构造方法
    //1.无参构造
    public Book(){
        System.out.println("无参构造~");
    }
    //2.有参构造
    public Book(String title,Double price){
        this.title=title;
        this.price=price;
    }

    //方法
    public void showInfo(){
        System.out.println("书名："+title+","+"书价格："+price);
    }
}
