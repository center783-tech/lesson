package junior.practice2;

public class BlackTea extends Drink {
   public BlackTea(int sugarLevel, int iceLevel) {
        super("紅茶", 45, sugarLevel, iceLevel);
        
    }
    
    @Override
    public double calculatePrice() {
        return super.getPrice();
    }
}