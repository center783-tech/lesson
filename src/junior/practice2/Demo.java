package junior.practice2;

public class Demo {
    public static void main(String[] args) {
        Drink[] drinks = {
                new BlackTea(2, 1),          // 半糖微冰
                new MilkTea(1, 2, true),     // 少糖少冰加珍珠
                new Coffee(0, 0, true)       // 無糖去冰大杯
        };

        int total = 0;

        for (Drink n : drinks) {

            System.out.println("==========");

            System.out.println("名稱：" + n.getName());

            System.out.println("甜度：" + n.getSugarLevel());

            System.out.println("冰塊：" + n.getIceLevel());

            System.out.println("價格：" + n.calculatePrice());

            if (n.calculatePrice() > 60) {
                System.out.println("高價飲料");
            } else {
                System.out.println("一般飲料");
            }

            total += n.calculatePrice();
        }

        System.out.println("==========");

        System.out.println("總金額：" + total + " 元");
    }
        
    }
