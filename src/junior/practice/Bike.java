package junior.practice;

public class Bike extends Vehicle {
    public Bike(String brand) {
        super(brand);
       
    }

    @Override
    public void move() {
        super.move();
        System.out.println("腳踏車在自行車道騎行");
    }

}
