public class main4 {
    public static void main(String[] args) {
        OrderService order = new OrderService();
        order.checkout(new WeChatPay());
        order.checkout(new AliPay());
        order.checkout(new BankPay());
    }
}
