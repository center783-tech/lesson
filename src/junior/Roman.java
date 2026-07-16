package junior;

public class Roman {
    public static void main(String[] args) {
         System.out.println("MCMXCIV" + " 轉換結果為 "  + romanToInt("MCMXCIV"));
    }

    public static int romanToInt(String s) {
        char[] symbols = { 'I', 'V', 'X', 'L', 'C', 'D', 'M' };
        int[] values = { 1, 5, 10, 50, 100, 500, 1000 };
        String ss = new String(symbols);
        int result = 0;
        int lastint = 0;
        for (int i = s.length() - 1; i >= 0; i--) {
            char getOne = s.charAt(i);
            int getIndex = ss.indexOf(getOne);
            int getValue = values[getIndex];
            if (lastint > getValue) {
                result -= getValue;
            } else {
                result += getValue;
            }
            lastint = getValue;
        }
        return result;
    }
}
