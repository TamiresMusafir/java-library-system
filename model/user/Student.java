package model.user;

public class Student extends User{
    private String registration;

    public Student(String name, String email, String password, String registration){
        super(name, email, password);
        this.registration = registration;
    }

    public String getRegistration(){
        return registration;
    }

    public int getLoanLimit(){
        return 3;
    }
}
