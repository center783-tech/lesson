package junior.practice;

public class Motorcycle extends Vehicle {
    public Motorcycle(String brand) {
        super(brand);
       
    }

    @Override
    public void move() {
        super.move();
        System.out.println("摩托車在慢車道路行駛");
    }

}
