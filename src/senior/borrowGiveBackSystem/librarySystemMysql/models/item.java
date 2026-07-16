package senior.borrowGiveBackSystem.librarySystemMysql.models;

public class item {
    private int id;
    private int categoryId;
    private String name;

    public item(int id, int categoryId, String name) {
        this.id = id;
        this.categoryId = categoryId;
        this.name = name;
    }

    public int getId() {
        return this.id;
    }

    public int getCategoryId() {
        return this.categoryId;
    }

    public String getName() {
        return this.name;
    }
}