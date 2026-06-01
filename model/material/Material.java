package model.material;

import model.interfaces.Borrowable;

public abstract class Material implements Borrowable{
    private String title;
    private String author;
    private int quantity;

    public Material(String title, String author, int quantity){
        this.title = title;
        this.author = author;
        this.quantity = quantity;
    }

    public String getTitle(){
        return title;
    }

    public String getAuthor(){
        return author;
    }

    public int getQuantity(){
        return quantity;
    }

    public void borrow(){
        if(quantity > 0)
            quantity--;
    }

    public void devolution(){
        quantity++;
    }

    public boolean available(){
        return quantity > 0;
    }
}
