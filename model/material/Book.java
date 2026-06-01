package model.material;

public class Book extends Material{
    private String genre;

    public Book(String title, String author, int quantity, String genre){
        super(title, author, quantity);
        this.genre = genre;
    }

    public String getGenre(){
        return genre;
    }
}
