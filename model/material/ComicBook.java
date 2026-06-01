package model.material;

public class ComicBook extends Material{
    private boolean colored;

    public ComicBook(String title, String author, int quantity, boolean colored){
        super(title, author, quantity);
        this.colored = colored;
    }

    public boolean getColored(){
        return colored;
    }
}
