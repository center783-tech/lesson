package basic;

public class App2 {
    // 主方法：輸出九乘法表，並在每三欄後進行換行
    public static void main(String[] args) {
       for (int c = 1 ; c <=9 ; c++)
        {
              for (int j = 1; j <= 9; j++) {
                if (j % 3 == 0)
                  System.out.println( c + "x" + j + "=" + (c * j) + "\t");
                 else
                  System.out.print( c + "x" + j + "=" + (c * j) + "\t");
               }
              System.out.println("  ");
         }
    }
}
