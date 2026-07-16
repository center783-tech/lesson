package junior.inheritian;

public class Cat extends Animal {
    public Cat(String name, int age) {
        super(name, age);
        
    }
    @Override
    public void eat() {
        System.out.println("名字: " + this.name1 + ", 年齡: " + this.age);
    }
}
