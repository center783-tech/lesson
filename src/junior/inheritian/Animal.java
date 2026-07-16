package junior.inheritian;

public class Animal {
    String name1;
    int age;

    public Animal(String name, int age) {
        this.name1 = name;
        this.age = age;
    }

    public void eat() {
        System.out.println("名字: " + this.name1 + ", 年齡: " + this.age);
    }

    public final void sleep() {
        System.out.println("睡覺。");
    }
    // public static final int Dog = 0;
    // public static final int Cat = 1;
    // public static final int Rabbit = 2;
    // public static final int Ant = 3;
    // public static final int Unknown = -1;
    // public static void main(String[] args) {
        
    // }
    // private String name;
    

    // // public Animal() {
    // //     this.name = name;
    // //  }
    

    // public String getName() {
    //     return name;
    // }
    // public void setName(String name) {
    //     this.name = name;
    // }
  

}
