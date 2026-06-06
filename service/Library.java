package service;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.HashMap;

import model.material.*;
import model.user.*;

public class Library {
    ArrayList<Material> materials = new ArrayList<>();
    ArrayList<User> users = new ArrayList<>();
    HashMap<String, User> usersKey = new HashMap<>();

    public void addMaterial(Material material){
        materials.add(material);
    }

    public void addUser(User user){
        if(usersKey.containsKey(user.getEmail().toLowerCase())){
            System.out.println("Error! The email " + user.getEmail().toLowerCase() + " is already registred.");
            return;
        }
        users.add(user);
        usersKey.put(user.getEmail().toLowerCase(), user);
    }

    public void showMaterials(){
        Iterator<Material> it = materials.iterator();

        if(materials.isEmpty()){
            System.out.println("No materials found.");
            return;
        }

        while(it.hasNext()){
            Material material = it.next();
            System.out.println(material.getTitle());
        }
    }

    public void showUsers(){
        Iterator<User> it = users.iterator();

        if(users.isEmpty()){
            System.out.println("No users found.");
            return;
        }

        while(it.hasNext()){
            User user = it.next();
            System.out.println(user.getName());
        }
    }

    public void removeMaterial(String name){
        Iterator<Material> it = materials.iterator();
        int found = 0;

        while(it.hasNext() && found == 0){
            Material material = it.next();

            if(material.getTitle().equalsIgnoreCase(name)){
                it.remove();
                System.out.println("Material removed.");
                found = 1;
            }
        }
        if(found == 0)
            System.out.println("Material not found.");
    }

    public void removeUser(String name){
        Iterator<User> it = users.iterator();
        int found = 0;

        while(it.hasNext() && found == 0){
            User user = it.next();

            if(user.getName().equalsIgnoreCase(name)){
                it.remove();
                usersKey.remove(user.getEmail().toLowerCase());
                System.out.println("User removed.");
                found = 1;
            }
        }

        if(found == 0)
            System.out.println("User not found.");
    }

    public void consultMaterial(String name){
        Iterator<Material> it = materials.iterator();
        int found = 0;

        while(it.hasNext() && found == 0){
            Material material = it.next();

            if(material.getTitle().equalsIgnoreCase(name)){
                found = 1;

                System.out.println("Title: " + material.getTitle());
                System.out.println("Author: " + material.getAuthor());
                System.out.println("Quantity: " + material.getQuantity());

                if(material instanceof Book){
                    Book book = (Book) material;
                    System.out.println("Type: Book");
                    System.out.println("Genre: " + book.getGenre());
                }
                else if(material instanceof ComicBook){
                    ComicBook comicbook = (ComicBook) material;
                    System.out.println("Type: Comic book");
                    System.out.println("Is colored? " + (comicbook.getColored() ? "yes" : "no"));                
                }
                else if(material instanceof Magazine){
                    System.out.println("Type: Magazine");
                }
            }
        }
    }

    public void consultUser(String email){
        
        User user = usersKey.get(email.toLowerCase());

        if(user == null){
            System.out.println("User not found.");
            return;
        }
        
        System.out.println("Name: " + user.getName());
        System.out.println("Email: " + user.getEmail());

        if(user instanceof Student){
            Student student = (Student) user;
            System.out.println("Role: Student");
            System.out.println("Registration: " + student.getRegistration());
        }
        else if(user instanceof Professor){
            Professor professor = (Professor) user;
            System.out.println("Role: Student");
            System.out.println("Department: " + professor.getDepartment());
        }
        else if (user instanceof Guest) 
            System.out.println("Role: Guest");
    }
}
