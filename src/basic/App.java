package basic;

public class App {
    // 主方法：讀取使用者輸入的行數，並印出對應的數字金字塔
    public static void main(String[] args) {
        printPyramid(20);
         System.out.println("11111");
         System.out.println("11111");
        }
    
     
    public static void printPyramid(int rows) {
        // try (Scanner scanner = new Scanner(System.in)){
        // System.out.print("請問要多少金字塔行數:");
        // int a = scanner.nextInt();
        for (int i = 1; i <= rows; i++) {
            for (int j = 1; j <= rows - i; j++) {
                System.out.print(" ");
            }
            for (int k = 1; k <= i ; k++) {
                    System.out.print("* ");
            }
            System.out.println();
            }
         // return rows;
        }
    
}
