package senior.borrowGiveBackSystem.carRentSystem;

import java.util.Scanner;

public class Demo {
    public static void main(String[] args) {
        boolean end = true; // true 可以一直在系統內運行, false 代表離開系統

        RentalService rentalService = new RentalService();
        Scanner sc = new Scanner(System.in);
       

        while (end == true) {
            System.out.println("請輸入操作數字：1. 查看所有車輛 2. 借車 3. 還車 4. 離開");

            String choice = sc.nextLine();

            try {
                if (choice.equals("1")) {
                    // 查看所有書籍
                    rentalService.getAllCars();

                } else if (choice.equals("2")) {
                    // 借書
                    System.out.println("請輸入借車人姓名：");
                    String borrowUser = sc.nextLine();

                    System.out.println("請輸入車輛的系統編號(數字)：");
                    int carId = Integer.parseInt(sc.nextLine());

                } else if (choice.equals("3")) {
                    // 還書
                    System.out.println("請輸入車輛的系統編號(數字)：");
                    int carId = Integer.parseInt(sc.nextLine());

                    String result = rentalService.giveBack(carId);
                    System.out.println(result+" 已歸還成功");

                } else if (choice.equals("4")) {
                    System.out.println("謝謝您的使用");
                    System.out.println("===== 離開 =====");
                    end = false;

                } else {
                    System.out.println("===== 輸入錯誤 =====");

                }
            } catch (Exception e) {
                System.out.println("");
                System.out.println("=====操作錯誤====");
                System.out.println(e.getMessage());
            }
     }
    }
}
