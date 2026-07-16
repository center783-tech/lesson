package junior.car;

public class Area {
    public int length;
    public int width;
    public int base;
    public int height;


    public Area(int length, int width) {
        this.length = length;
        this.width = width;
    }
    public Area(int base, int height, boolean isTriangle) {
        this.base = base;
        this.height = height;
    }
    
    
    public int calculateArea() {
        return length * width;
    }

    public double calculateArea(int base, int height){
        double area = base * height * 0.5;
        return area;
    }
    public double calculateArea(int r){
        double area = 3.14 * r * r;
        return area;
    }
    public double calculateArea(int r1,int r2,int r3){
        double area = (r1+r2) * r3 * 0.5;
        return area;
    }
}
