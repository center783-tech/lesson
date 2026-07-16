package junior.practice3;

public class ApplePay extends AllPay{
    public ApplePay(){
        super("ApplePay", 0.01 );
        
    }

    @Override
    public void processMent(int amount,int fee){
        System.out.println("正在跳轉至 applePay 應用程式...");
        System.out.println("ApplePay 支付成功，金額: " + amount + "，手續費: " + fee);
    }
}
