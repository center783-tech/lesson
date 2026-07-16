package junior.practice;

public class Car extends Vehicle {
    public Car(String brand) {
        super(brand);
       
    }

    

    @Override
    public void move() {
        super.move();
        System.out.println("汽車在快速道路行駛");
    }

}
