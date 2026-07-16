package basic;

public class BasicDeclare {
    // 主方法：示範基本資料型別宣告與輸出
    public static void main(String[] args) {
        int a = 100;
        double b = 3.14;
        char c = 'A';
        boolean d = true;

        System.out.println("Integer: " + a);
        System.out.println("Double: " + b);
        System.out.println("Character: " + c);
        System.out.println("Boolean: " + d);

        String [] x1 = {"你","我","他"};
        System.out.println(x1[0]+" "+x1[1]+" "+x1[2]);
        boolean MM = a < b;
        System.out.println("Comparison (a < b): " + MM);

        
       
    }
}
