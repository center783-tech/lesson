package junior.practice3;

public abstract class AllPay {
    private final String name;
    private final double fee;

    public AllPay(String name,double fee){
        this.name = name;
        this.fee = fee;
    }

    public double getfee(){
        return this.fee;
    }

    public String getname(){
        return this.name;
    }

    public void pay(int amount){
        String validate = validate(amount);
        if (!validate.isEmpty()){
            System.out.println(validate);
            System.out.println(getname()+"付款失敗");
        }
        else{
            int fee = calculateFee(amount);
            System.out.println("開始使用"+getname()+"付款" );
            processMent(amount,fee);
            print(amount,fee);

        }

    }

    public String validate(int amount){
        if (amount <=0){
            return "付款金額必須大於0";
        }
        else{
            return "";
        }
    }

    public abstract void processMent(int amount,int fee);

    private  int calculateFee(int amount){
        return (int) (amount * getfee());
    }

    private void print(int amount,int fee){
        System.out.println("付款金額："+ amount);
        System.out.println("手續費：" + fee);
        System.out.println(getname() + "付款完成" );
        
    }

}
