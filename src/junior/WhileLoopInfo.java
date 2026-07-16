package junior ;

import java.util.Scanner;

public class WhileLoopInfo {
    public static void main(String[] args) {
    //     Scanner sc = new Scanner(System.in);
    //     System.out.print("請輸入一個正整數: ");
    //     int getNum = sc.nextInt();
    //     System.out.println("你輸入的數字是: " + getNum);

    //     sc.nextLine(); // 吸收換行符
    //     System.out.print("請輸入字串: ");
    //     String getString = sc.nextLine();
    //     System.out.println("你輸入的字串是: " + getString);

    //     sc.close();

    // System.out.println("for 迴圈開始");
        // for (int i = 0; i <= 10; i++) {
        //     System.out.println(i);
        // }

        // System.out.println("for 迴圈結束");
        // System.out.println("while 迴圈開始");
        // int z = 0;
        // while (z <= 10) {
        //     System.out.println(z);
        //     z++;
        // }
        // System.out.println("while 迴圈結束");
        Scanner sc = new Scanner(System.in);
        boolean aa = false;
        boolean bb = false;
        int Money = 50000;
        while (aa == false && Money >= 0) {
            aa = false;
            bb = false;
            int get = 0;
            System.out.println("請您輸入要服務的項目: 1.提領 2.存款 3.查詢餘額 4.轉帳 5.離開");
            int getNum = sc.nextInt();
            if (getNum == 1 && Money >= 0) {
                while (bb == false) {
                    System.out.println("請您輸入要提領的金額: 1.1000 2.3000 3.5000 4.10000 5.離開");
                    int getMoney = sc.nextInt();
                    if (getMoney == 1) {
                        if (Money < 1000) {
                            System.out.println("您的餘額不足，無法提領1000元");
                            continue; // 跳過本次迴圈，繼續下一次
                        }
                        System.out.println("您提領了1000元");
                        get += 1000;
                        Money -= 1000;
                    } else if (getMoney == 2) {
                        if (Money < 3000) {
                            System.out.println("您的餘額不足，無法提領3000元");
                            continue; // 跳過本次迴圈，繼續下一次
                        }
                        System.out.println("您提領了3000元");
                        get += 3000;
                        Money -= 3000;
                    } else if (getMoney == 3) {
                        if (Money < 5000) {
                            System.out.println("您的餘額不足，無法提領5000元");
                            continue; // 跳過本次迴圈，繼續下一次
                        }
                        System.out.println("您提領了5000元");
                        get += 5000;    
                        Money -= 5000;
                    } else if (getMoney == 4) {
                        if (Money < 10000) {
                            System.out.println("您的餘額不足，無法提領10000元");
                            continue; // 跳過本次迴圈，繼續下一次
                        }
                        System.out.println("您提領了10000元");
                        get += 10000;
                        Money -= 10000;
                    } else if (getMoney == 5) {
                        System.out.println("您已離開");  
                        bb = true;
                    } else {
                        System.out.println("請輸入正確的選項");
                    }
                    System.out.println("您剩下" + Money + "元");
                }
            } else if (getNum == 2) {
                while (bb == false) {
                    System.out.println("請您輸入要存款的金額: 1.1000 2.3000 3.5000 4.10000 5.離開");
                    int getMoney = sc.nextInt();
                    if (getMoney == 1) {
                        System.out.println("您存款了1000元");
                        get += 1000;
                        Money += 1000;
                    } else if (getMoney == 2) {
                        System.out.println("您存款了3000元");
                        get += 3000;
                        Money += 3000;
                    } else if (getMoney == 3) {
                        System.out.println("您存款了5000元");
                        get += 5000;
                        Money += 5000;
                    } else if (getMoney == 4) {
                        System.out.println("您存款了10000元");
                        get += 10000;
                        Money += 10000;
                    } else if (getMoney == 5) {
                        System.out.println("您已離開");   
                        bb = true;
                    } else {
                        System.out.println("請輸入正確的選項");
                    }
                System.out.println("您帳戶目前有 " + Money + " 元");
                }
            } else if (getNum == 3) {
                System.out.println("您查詢到了" + Money + "元");
            } else if (getNum == 4 && Money >= 0) {
                while (bb == false) {
                    System.out.println("請您輸入要轉帳的金額: 1.1000 2.3000 3.5000 4.10000 5.離開");
                    int getMoney = sc.nextInt();
                    if (getMoney == 1) {
                        if (Money < 1000) {
                            System.out.println("您的餘額不足，無法轉帳1000元");
                            continue; // 跳過本次迴圈，繼續下一次
                        }
                        System.out.println("您轉帳了1000元");
                        get += 1000;
                        Money -= 1000;
                    } else if (getMoney == 2) {
                        if (Money < 3000) {
                            System.out.println("您的餘額不足，無法轉帳3000元");
                            continue; // 跳過本次迴圈，繼續下一次
                        }
                        System.out.println("您轉帳了3000元");
                        get += 3000;
                        Money -= 3000;
                    } else if (getMoney == 3) {
                        if (Money < 5000) {
                            System.out.println("您的餘額不足，無法轉帳5000元");
                            continue; // 跳過本次迴圈，繼續下一次
                        }
                        System.out.println("您轉帳了5000元");
                        get += 5000;    
                        Money -= 5000;
                    } else if (getMoney == 4) {
                        if (Money < 10000) {
                            System.out.println("您的餘額不足，無法轉帳10000元");
                            continue; // 跳過本次迴圈，繼續下一次
                        }
                        System.out.println("您轉帳了10000元");
                        get += 10000;
                        Money -= 10000;
                    } else if (getMoney == 5) {
                        System.out.println("您已離開");  
                        bb = true;
                    } else {
                        System.out.println("請輸入正確的選項");
                    }
                    System.out.println("您剩下" + Money + "元");
                }
            }
              else if (getNum == 5) {
                System.out.println("您已離開");
                aa = true;  
            } else {
                System.out.println("請輸入正確的選項");
            }
            
        }
        sc.close();


    }
}
