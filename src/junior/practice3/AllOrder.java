package junior.practice3;

public class AllOrder {
    private ApplePay applepay;
    private LinePay linepay;

    public AllOrder(ApplePay applepay){
        this.applepay = applepay;   
    }

    public  AllOrder(LinePay linepay){
        this.linepay = linepay;
    }

    public void createApplepay(int amount){
        System.out.println("建立訂單");
        this.applepay.pay(amount);
    }

    public void creatLinepay(int amount){
        System.out.println("建立訂單");
        this.linepay.pay(amount);
    }
}
