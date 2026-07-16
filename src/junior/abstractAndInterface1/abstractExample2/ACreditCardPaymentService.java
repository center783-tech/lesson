package junior.abstractAndInterface1.abstractExample2;

public class ACreditCardPaymentService extends APaymentService {
    public ACreditCardPaymentService() {
        super("信用卡", 0.03);
    }

    @Override
    public void processPayment(int amount, int fee) {
        System.out.println("正在進行信用卡授權驗證...");
        System.out.println("信用卡扣款成功，金額: " + amount + "，手續費: " + fee);
    }
    // public void pay(int amount) {
    //     int fee = (int)(amount * getFeeRate()); // 假設 APaymentService 有 getFeeRate()
    //     processPayment(amount, fee);
    // }
}
