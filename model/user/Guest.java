package model.user;

public class Guest extends User{
    public Guest(String name, String email, String password){
        super(name, email, password);
    }

    public int getLoanLimit(){
        return 1;
    }
}
