package senior.borrowGiveBackSystem.carRentSystem.models;


public class Category {
    private int id;
    private String name;

    public Category(int id, String name) {
        setId(id);
        setName(name) ;
    }

    public int getId() {
        return this.id;
    }

    public String getName() {
        return this.name;
    }

    public void setId(int id){
        this.id = id ;
    }

     public void setName(String name){
        this.name = name ;
    }
}