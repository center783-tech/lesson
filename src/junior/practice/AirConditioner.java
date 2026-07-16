package junior.practice;
import java.util.Scanner;

public class AirConditioner {
    private int temperature;
    private Scanner scanner = new Scanner(System.in);

    public  AirConditioner(int temperature){
        setTemperature(temperature);
    }
    public int getTemperature() {
        return temperature;
    }

    public void setTemperature(int temperature){

        if (temperature >= 16 && temperature <= 30) {
            this.temperature = temperature;
        } else {
            this.temperature = temperature;
            System.out.println("溫度必須在16-30度之間");
        }
    }
    

    public void displayTemperature() {
        boolean validTemperature = false;
        while (!validTemperature) {
            if (getTemperature() >= 16 && getTemperature() <= 30) {
                validTemperature = true;
            } else {
                System.out.println("!!請重新輸入溫度!!");
                System.out.println("目前溫度為: " + getTemperature() + "度");
                System.out.println("請輸入調整的溫度：");
                int temp = scanner.nextInt();
                setTemperature(temp);
            }
        }
        System.out.println("目前溫度調整為: " + getTemperature() + "度");
        // if (getTemperature() == 0) {
        //     while (true)
        //     System.out.println("請重新輸入溫度");
        // System.out.println("目前溫度為: " + getTemperature() + "度");
        // System.out.println("請輸入調整的溫度：");
        // int temp = scanner.nextInt();
        // setTemperature(temp);
        // System.out.println("目前溫度為: " + getTemperature() + "度");
    }
}

