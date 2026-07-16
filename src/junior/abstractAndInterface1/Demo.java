package junior.abstractAndInterface1;

import junior.practice3.IApplePay;
import junior.practice3.ILinePay;
import junior.practice3.IOrder;


public class Demo {
    public static void main(String[] args) {
        // ALinePayPaymentService linePayPay = new ALinePayPaymentService();
        // // new 就是類別(class)已經被生產出來 變成物件(object)
        // AOrderService order1 = new AOrderService(linePayPay);
        // order1.createOrderLinePay(1000);

        // System.out.println("=================================================");
        // // 課堂練習 AOrderService order2 使用信用卡付款(ACreditCardPaymentService)
        // ACreditCardPaymentService creditCardPayment = new ACreditCardPaymentService();
        // AOrderService order2 = new AOrderService(creditCardPayment);
        // order2.createOrderCreditCard(2000);

        // System.out.println("=================================================");
        
        // AOrderService order3 = new AOrderService(creditCardPayment);
        // order3.createOrderCreditCard(10);

        // LinePay linepay = new LinePay();
        // AllOrder order = new AllOrder(linepay);
        // order.creatLinepay(1000);

        // System.out.println("========================");

        // ApplePay applepay = new ApplePay();
        // AllOrder order1 = new AllOrder(applepay);
        // order1.createApplepay(3000);

        IApplePay aa = new IApplePay();
        IOrder order4 = new IOrder(aa);
        order4.creatApplepay(1000);

        ILinePay bb = new ILinePay();
        IOrder order3 = new IOrder(bb);
        order3.creatLinepay(1000);
        

    


        // public AOrderService (ALinePayPaymentService);


        // Iphone iphone = new Iphone("");
        // iphone.display();
        // iphone.powerOn();
        // iphone.powerOff();
        // iphone.charge();

        // Android oppo = new Android("oppo");
        // oppo.powerOn();
        // oppo.display();
        // oppo.charge();

    }
}
