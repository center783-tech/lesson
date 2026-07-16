package junior.car;

public class CDemo {
    public static void main(String[] args) {
        // Car car1 = new Car();
        // System.out.println("車子資訊: " + car1.brand + ", " + car1.color + ", " + car1.year + ", " + car1.numberPlate);
        Car car1 = new Car();
        car1.brand = "Toyota";
        car1.color = "Red";
        car1.year = 2020;
        car1.numberPlate = "ABC-1234";
        System.out.println("車子資訊: " + car1.brand + ", " + car1.color + ", " + car1.year + ", " + car1.numberPlate);
        car1.start();
        car1.stop();

        Area area1 = new Area(10, 20);
        int result = area1.calculateArea();
        System.out.println("面積: " + result);

        double result2 = area1.calculateArea(5, 10);
        System.out.println("三角形面積: " + result2);
        
        double result3 = area1.calculateArea(7);
        System.out.println("圓形面積: " + result3); 

        double result4 = area1.calculateArea(5, 10, 15);
        System.out.println("梯形面積: " + result4); 
    }
}
