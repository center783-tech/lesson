package junior.car;

public class Car1 {
    public String brand;
    public String color;
    public int year;
    public String numberPlate;


    public Car1(String brand, String color, int year, String numberPlate) {
        this.brand = brand;
        this.color = color;
        this.year = year;
        this.numberPlate = numberPlate;
    }


    public void start() {
        System.out.println("車子啟動了。");
    }
    public void stop() {
        System.out.println("車子停止了。");
    }
}
