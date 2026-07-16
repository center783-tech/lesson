package junior.practice;

public class Vehicle {
    private String brand;


    public Vehicle(String brand) {
        setBrand(brand);
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

   
    public void move() {
        System.out.println("幾車");
    }

}
