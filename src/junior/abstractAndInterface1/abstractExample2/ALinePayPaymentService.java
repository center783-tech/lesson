package junior.abstractAndInterface1.abstractExample2;

public class ALinePayPaymentService extends APaymentService {
    public ALinePayPaymentService() {
        super("LinePay", 0.01);
    }

    @Override
    public void processPayment(int amount, int fee) {
        System.out.println("正在跳轉至 LinePay 應用程式...");
        System.out.println("LinePay 支付成功，金額: " + amount + "，手續費: " + fee);
    }
    // public void pay(int amount) {
    //     int fee = (int)(amount * getFeeRate()); // 假設 APaymentService 有 getFeeRate()
    //     processPayment(amount, fee);
    // }

}
