package junior.inheritian;

public class Dog extends Animal {
    String breed;
    public Dog(String name, int age, String breed) {
        super(name, age);
        this.breed = breed;
    }

    @Override
    public void eat() {
        System.out.println("名字: " + super.name1 + ", 年齡: " + this.age + ", 品種: " + this.breed);
    }
    
}
