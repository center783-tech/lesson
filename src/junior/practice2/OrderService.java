package junior.practice2;

public class OrderService {
    public OrderService(Drink drink) {
        double total = drink.getPrice();
        System.out.println(drink.getName() + " x1 金額:" + total);
    }

    public OrderService(Drink drink, int quantity) {
        double total = drink.getPrice() * quantity;
        System.out.println(drink.getName() + " x" + quantity + " 金額:" + total);
    }

    
}
