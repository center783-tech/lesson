package junior.inheritian;

public class Bird extends Animal {
    int type;
    public Bird(String name, int age,int type) {
        super(name, age);
        this.type = type;
        
    }
    @Override
    public void eat() {
        System.out.println("名字: " + super.name1 + ", 年齡: " + this.age + ", 類型: " + this.type);

    }
    

}
