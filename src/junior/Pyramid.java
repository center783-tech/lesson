package junior;

public class Pyramid {
    public static void main(String[] args) {
        int rows = 5; // 金字塔的行數
        for (int i = 1; i <= rows; i++) {
            // 印出空格
            for (int j = 1; j <= rows - i; j++) {
                System.out.print(" ");
            }
            // 印出星號
            for (int k = 1; k <= 2 * i - 1; k++) {
                System.out.print("*");
            }
            System.out.println(); // 換行
        }
}

}
