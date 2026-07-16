package junior.practice;

public class Demo {
    public static void main(String[] args) {
        // AirConditioner ac1 = new AirConditioner(10);
        // ac1.displayTemperature();

        Vehicle p1[] = new Vehicle[22];
        p1[0] = new Car("");
        p1[1] = new Car("Honda");
        p1[2] = new Bike("Giant");
        p1[3] = new Motorcycle("Yamaha");
        p1[4] = new Vehicle("Ford");
        p1[5] = new Car("BMW");
        p1[6] = new Bike("Merida");
        p1[7] = new Motorcycle("Suzuki");
        p1[8] = new Vehicle("Nissan");
        p1[9] = new Car("Audi");
        p1[10] = new Bike("Trek");
        p1[11] = new Motorcycle("Kawasaki");
        p1[12] = new Vehicle("Hyundai");
        p1[13] = new Car("Mercedes");
        p1[14] = new Bike("Specialized");
        p1[15] = new Motorcycle("Ducati");
        p1[16] = new Vehicle("Volkswagen");
        p1[17] = new Car("Lexus");
        p1[18] = new Bike("Cannondale");
        p1[19] = new Motorcycle("Harley-Davidson");
        p1[20] = new Vehicle("Subaru");
        p1[21] = new Car("Mazda");

        for (int i = 0; i < p1.length; i++) {
            System.out.print((i + 1) + "：");
            p1[i].move();
        }

        // NetflixMember member = new NetflixMember("小明");

        // member.watchMovie(); // 不能看

        // member.upVip();

        // member.watchMovie(); // 可以看
    }

    // 封裝的課後練習
    // 1. 冷氣機的控制 AirConditioner
    // 屬性: temperature(int)
    // 設定溫度防呆: 溫度要在16-30度之間
    // 要有設定溫度的方法, 還要取得溫度的方法
    // 2. Netflix的會員系統 NetflixMember
    // 屬性: name(String), vip(boolean)
    // 初始化就設定好會員名稱name, vip是false
    // 方法是升級會員 upgradeToVip()
    // watchMovie() 方法裡面要判斷如果是vip會員就可以看電影, 不是vip會員就不能看電影, 要升級會員才能看電影
}
