public class Account {
    private String username;
    private Double balance;


    //构造方法
    public Account(){

    }
    public Account(String username,Double balance){
        this.username=username;
        this.balance=balance;
    }

    //存款方法
    public void deposit(double money){
        if (money>0){
            balance = balance+money;
            System.out.println("存款成功，当前余额剩余："+balance);
        }else {
            System.out.println("存款余额必须大于0~");
        }
    }
    //取款方法
    public void withdraw(double money){
        if (money>0 && money<balance){
            balance=balance-money;
            System.out.println("取款成功，当前余额剩余："+balance);
        }else {
            System.out.println("取款余额必须大于0，并且取款不能大于账户余额");
        }
    }

    //getter/setter方法
    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public Double getBalance() {
        return balance;
    }

    public void setBalance(Double balance) {
        this.balance = balance;
    }

    @Override
    public String toString() {
        return "Account{" +
                "username='" + username + '\'' +
                ", balance=" + balance +
                '}';
    }
}
