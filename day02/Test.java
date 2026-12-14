public class Test{
    public static void main(String[] args) {
        //创建对象
        Account account = new Account();

        account.setUsername("jack");
        System.out.println(account.getUsername());
        account.setBalance(2000.0);
        System.out.println(account.getBalance());

        //存款方法
        account.deposit(1000);

        //取款方法
        account.withdraw(1500);
    }
}
