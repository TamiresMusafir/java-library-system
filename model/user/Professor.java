package model.user;

public class Professor extends User{
    private String department;

    public Professor(String name, String email, String password, String department){
        super(name, email, password);
        this.department = department;
    }

    public String getDepartment(){
        return department;
    }

    public int getLoanLimit(){
        return 5;
    }
}