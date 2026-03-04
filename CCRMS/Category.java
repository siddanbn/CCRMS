package Project1;

public class Category {

    private int id;
    private String categoryName;

    public Category(String categoryName){
        this.categoryName=categoryName;
    }

    public int getId(){ return id; }
    public String getCategoryName(){ return categoryName; }
}