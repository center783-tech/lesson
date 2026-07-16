package junior.practice3;

public class ILinePay implements IPay {

    @Override
    public void pay(int amount){
        System.out.println("正在用LinePay付款中");
        System.out.println("扣款成功，金額為：" + amount);
    }

}
