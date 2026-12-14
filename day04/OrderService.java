public class OrderService {
    //统一支付类
    public void checkout(PayService payService){
        payService.pay(100.0);
    }
}
