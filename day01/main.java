public class main {
    public static void main(String[] args) {
        //对象1 使用无参构造
        Book book = new Book();

        //对象2 使用有参构造
        Book book2 = new Book("《Java核心技术》",89.9);
        System.out.println(book2.title);
        System.out.println(book2.price);

    }
}
