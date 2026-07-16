package junior.practice3;

public class IOrder {
    private ILinePay linepay;
    private IApplePay applepay;

    public IOrder(ILinePay linepay){
        this.linepay = linepay;
    }

    public IOrder(IApplePay applepay){
        this.applepay = applepay;
    }

    public void creatLinepay(int amount){
        System.out.println("訂單完成");
        this.linepay.pay(amount);
    }

    public void creatApplepay(int amount){
        System.out.println("訂單完成");
        this.applepay.pay(amount);
    }
}
