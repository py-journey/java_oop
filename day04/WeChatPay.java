public class WeChatPay implements PayService{

    //重写支付接口
    @Override
    public void pay(double money){
        System.out.println("微信支付："+money);
    }
}
