package Project1;

public class User {

    private int id;
    private String name,password,role,email;

    public User(String name,String password,String role,String email){
        this.name=name;
        this.password=password;
        this.role=role;
        this.email=email;
    }

    public User(int id,String name,String role,String email){
        this.id=id;
        this.name=name;
        this.role=role;
        this.email=email;
    }

    public int getId(){ return id; }
    public String getName(){ return name; }
    public String getPassword(){ return password; }
    public String getRole(){ return role; }
    public String getEmail(){ return email; }
}