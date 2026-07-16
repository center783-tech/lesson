package junior.inheritian;

public class Demo {
    public static void main(String[] args) {
        // Animal[] animals = new Animal[]{new Dog(), new Cat()};
        // for (Animal animal : animals) {
        //     System.out.println("動物名稱: " + animal.getClass().getSimpleName());
        //     animal.eat();
        // }
     

    //     Animal[] animals = new Animal[]{new Animal("小狗", Animal.Dog), new Animal("小貓", Animal.Cat), new Animal("小兔", Animal.Rabbit),new Animal("螞蟻",Animal.Ant), new Animal("未知動物", Animal.Unknown)};
    //     for (Animal animal : animals) {
    //         System.out.println("動物名稱: " + animal.getName());
    //         animal.name();
    //         animal.eat();
    //     }
        Animal animal1 = new Animal("動物", 3);
        animal1.eat();
        

        Dog dog1 = new Dog("旺旺", 5, "拉布拉多");
        System.out.println("動物:狗");
        dog1.eat();
        dog1.sleep();

        Cat cat1 = new Cat("咪咪", 3);
        System.out.println("動物:貓"); 
        cat1.eat();
        // cat1.sleep();

        Bird bird1 = new Bird("飛飛", 2, 1);
        System.out.println("動物:鳥");
        bird1.eat();
        // bird1.sleep();
    }
}
