package Project1;

public class Officer {

    private int id;
    private String name,department;

    public Officer(String name,String department){
        this.name=name;
        this.department=department;
    }

    public int getId(){ return id; }
    public String getName(){ return name; }
    public String getDepartment(){ return department; }
}