package junior;

import java.util.Random;
import java.util.Scanner;

public class Practice {
    public static void main(String[] args) {
    //     try (Scanner sc = new Scanner(System.in)){
    //     String password = "123456";
    //     boolean isAuthenticated = false;
    //     int attempts = 0;
    //     while (isAuthenticated == false && attempts < 3) {
    //         System.out.print("請輸入密碼: ");
    //         String input = sc.nextLine();
    //         if (input.equals(password)) {
    //             isAuthenticated = true;
    //             System.out.println("登入成功！");
    //         } else {
    //             attempts++;
    //             System.out.println("密碼錯誤，請再試一次。" + (3 - attempts) + "次機會剩下" );
    //         }
    //     }
        
    // }
            // Scanner sc = new Scanner(System.in);
            // int num[] = new int[7];
            // int count = 0;
            // while (count < 7) {
            //     boolean check = false;
            //     System.out.print("請輸入第" + (count + 1) + "個1到100整數: ");
            //     int getNum = sc.nextInt();
            //     if( getNum > 0 && getNum <= 100){
            //         for (int i = 0; i < count; i++) {
            //             if (num[i] == getNum) {
            //                 check = true;
            //                 break;
            //             }
            //         }
            //         if (!check) {
            //             num[count] = getNum;
            //             System.out.println("您輸入的數字是: " + num[count]);
            //             count++;
            //         } else {
            //             System.out.println("該數字已存在，請重新輸入");
            //         }
            //     } else {
            //         System.out.println("輸入錯誤，請重新輸入正整數");
                

            //         }
            //  }
            //  System.out.print("您輸入的7個數字為: ");
            //  for (int i = 0; i <= 6; i++){
            //     if(i <= 5)
            //     System.out.print(num[i] + ", ");
            //     else
            //     System.out.print(num[i]);
            //  }
            //  System.out.println(); // Print a new line at the end
            Random random = new Random();
            int answer = random.nextInt(100) + 1; // 產生1到100的隨機數字
            Scanner sc = new Scanner(System.in);
            int min = 1;
            int max = 100;
            int count = 0;
            System.out.print("請猜一個1到100的數字: ");
            boolean isValidInput = false;
            while (isValidInput == false) {
                if (!sc.hasNextInt()) {
                    System.out.println("輸入錯誤，請輸入" + min + "到" + max + "之間的正整數！！");
                    sc.next(); // 吸收錯誤的輸入
                    continue; // 跳過本次迴圈，繼續下一次
                }
                int guess = sc.nextInt();
                count++;

                if (guess < 1 || guess > 100) {
                    System.out.println("您輸入的範圍超過了，請重新輸入" + min + "到" + max + "之間的數字！");
                    continue; // 跳過本次迴圈，繼續下一次
                }
                if (guess < min || guess > max) {
                    System.out.println("您輸入的範圍超過了，請重新輸入" + min + "到" + max + "之間的數字！");
                    continue; // 跳過本次迴圈，繼續下一次
                }
                if (guess < answer) {
                    min = guess ; // 更新最小值為猜測值的下一個數字
                    System.out.println(guess + " 太小了，請輸入" + min + "到" + max + "之間的數字！");
                } else if (guess > answer) {
                    max = guess ; // 更新最大值為猜測值的下一個數字
                    System.out.println(guess + " 太大了，請輸入" + min + "到" + max + "之間的數字！");
                } else {
                    System.out.println("恭喜你猜對了！您總共猜了 " + count + " 次。");
                    isValidInput = true; // 設置為true，跳出迴圈
                }
            }
            

    }
}
