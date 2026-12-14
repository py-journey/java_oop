public class BankPay implements PayService{

    //重写接口方法
    @Override
    public void pay(double money){
        System.out.println("银行卡支付："+money);
    }
}
