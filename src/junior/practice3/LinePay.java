package junior.practice3;

public class LinePay extends AllPay {
    public LinePay() {
        super("LinePay",0.01);
        }

    @Override
    public void processMent(int amount,int fee){
        System.out.println("正在跳轉至 LinePay 應用程式...");
        System.out.println("LinePay 支付成功，金額: " + amount + "，手續費: " + fee);
    }

}
