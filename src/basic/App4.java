package basic;
import java.util.*;

public class App4 {
    public static int romanToInt(String s) {
        Map<Character, Integer> map = new HashMap<>();
        map.put('I', 1);
        map.put('V', 5);
        map.put('X', 10);
        map.put('L', 50);
        map.put('C', 100);
        map.put('D', 500);
        map.put('M', 1000);

        int result = 0;
        for (int i = 0; i < s.length(); i++) {
            int value = map.get(s.charAt(i));
            // 如果後面比前面大，表示要減去
            if (i + 1 < s.length() && map.get(s.charAt(i + 1)) > value) {
                result -= value;
            } else {
                result += value;
            }
        }
        return result;
    }

    // 整數轉羅馬數字
    public static String intToRoman(int num) {
        int[] values = {1000, 900, 500, 400, 100, 90, 50, 40, 10, 9, 5, 4, 1};
        String[] symbols = {
            "M", "CM", "D", "CD", "C", "XC", "L", "XL",
            "X", "IX", "V", "IV", "I"
        };

        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < values.length; i++) {
            while (num >= values[i]) {
                num -= values[i];
                sb.append(symbols[i]);
            }
        }
        return sb.toString();
    }

    public static void main(String[] args) {
        // 測試
        Scanner scanner = new Scanner(System.in);
        String roman;
        while (true) {
            System.out.print("請輸入羅馬數字: ");
            roman = scanner.nextLine().toUpperCase();
            try {
                int value = romanToInt(roman);
                System.out.println("對應的整數是: " + value);
                break; // 成功才跳出迴圈
            } catch (Exception e) {
                System.out.println("輸入錯誤，請重新輸入正確的羅馬數字！");
            }
        }

        // 整數輸入驗證
        int number;
        while (true) {
            System.out.print("請輸入整數 (1~10000): ");
            if (scanner.hasNextInt()) {
                number = scanner.nextInt();
                if (number > 0 && number <= 10000) {
                    System.out.println("對應的羅馬數字是: " + intToRoman(number));
                    break; // 成功才跳出迴圈
                } else {
                    System.out.println("範圍錯誤，請重新輸入 1~10000 的整數！");
                }
            } else {
                System.out.println("輸入錯誤，請輸入整數！");
                scanner.next(); // 清除錯誤輸入
            }
        }
    }
}
