package basic;
import java.util.Scanner;

public class App3 {
    // 主方法：讀取一個 1~9 的數字，並列印該數字的乘法表
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("請輸入1-9的乘法表:");
        int n = scanner.nextInt();
        for (int i = 1; i <= 9; i++){
            if (i % 3 == 0){
                  System.out.println( n + "x" + i + "=" + (n * i) + "\t");
                }
                  else{
                  System.out.print( n + "x" + i + "=" + (n * i) + "\t");
            
        }

}
}
}