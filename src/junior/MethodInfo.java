package junior;

public class MethodInfo {
    public static void main(String[] args) {
        // printHello("Alice", 2);
        // printHello("Bob", 3);
        // int sum = add(5, 10);
        // int sum2 = add(20, 30);
        // System.out.println("5 + 10 = " + sum);
        // System.out.println("20 + 30 = " + sum2);
        // String names []= {"AA", "BB", "CC"};
        // String name1 = "ABC";
        //String name []= {"Alice", "Bob", "Charlie","David"};
    //     int num[] = {1,2,3,4,5,6,7,8};
    //     printNames(name,num);
    //     // printNamess(names);
    //     // printNamesss(name1);
    //     int a = add(10, 20);
    //     System.out.println("10 + 20 = " + a);

            // double score []  =  calScore(new int[]{85, 90, 78, 92, 88});
            // System.out.println("平均分數: " + score[0]);
            // System.out.println("最高分數: " + score[1]);
            // System.out.println("最低分數: " + score[2]);
            // System.out.println("總分: " + score[3]);

    // }
    }
    public static void printHello(String name, int times) {
        for (int i = 0; i < times; i++) {
            System.out.println("Hello, " + name + "!");
        }
    }
    public static int add(int a, int b) {
        return a + b;
    }
    public static void printNames(String[] names, int[] numbers) {
        for (int i = 0; i < numbers.length; i++) {
            if (i < names.length) {
                System.out.println("Hello, " + names[i] + " , " + numbers[i]);
            }
            else {
                System.out.println("Hello, empty , " + numbers[i]);
            }
        }
    }
     public static int add1(int a, int b) {
        int sum = a + b;
        return sum;
    }
    public static void printNamess(String[] a) {
        for (String b : a) {
            System.out.println(b);
        }
    }
    public static void printNamesss(String c) {
        for (int i = 0; i < c.length(); i++){
            System.out.println(c.charAt(i));
        }
    }


public static double[] calScore(int[] scores) {
    int sum = 0;
    int max = 0;
    int min = 100;
    for (int i = 0; i < scores.length; i++) {
        sum += scores[i];
        if (scores[i] > max) {
            max = scores[i];
        }
        if (scores[i] < min) {
            min = scores[i];
        }
    }
    double[] results = {(double) sum / scores.length, (double) max, (double) min,(double) sum};
    return results;
}
}