package junior;

public class RomanII {
    public static void main(String[] args) {
        String roman = "MCMXCIV";
        int lastValue = 0;
        int result = 0;
        int getValue = 0;
        for (int i = roman.length() - 1; i >=0; i--) {
            switch(roman.charAt(i)){
                case 'I':
                    getValue = 1;
                    break;
                case 'V':
                    getValue = 5;
                    break;
                case 'X':
                    getValue = 10;
                    break;
                case 'L':
                    getValue = 50;
                    break;
                case 'C':
                    getValue = 100;
                    break;
                case 'D':
                    getValue = 500;
                    break;
                default:
                    getValue = 1000;
                    break;
            }
            if (lastValue > getValue) {
                result -= getValue;
            } else {
                result += getValue;
            }
            lastValue = getValue;
        }
        System.out.println("轉換結果: " + result );
    }
}
