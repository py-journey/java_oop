public class AliPay implements PayService{

    //重写支付接口
    @Override
    public void pay(double money){
        System.out.println("支付宝支付："+money);
    }
}
