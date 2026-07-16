package senior.databaseinfo;

public class Student {
    private int id;
    private String name;
    private int age;

    public Student(int id,String name,int age){
        setId(id);
        setName(name);
        setAge(age);
    }

    public Student(String name,int age){
        setName(name);
        setAge(age);
    }

    public int getId(){
        return this.id;
    };

    public void setId(int id){
        this.id = id;
    } 

    public String getName(){
        return this.name;
    };

    public void setName(String name){
        this.name = name;
    } 

    public int getAge(){
        return this.age;
    };

    public void setAge(int age){
        this.age = age;
    } 
}
