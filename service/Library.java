package service;
import java.util.ArrayList;
import model.material.Material;
import model.user.User;

public class Library {
    ArrayList<Material> materials = new ArrayList<>();
    ArrayList<User> users = new ArrayList<>();

    public void addMaterial(Material material){
        materials.add(material);
    }

    public void addUser(User user){
        users.add(user);
    }

    public void showMaterials(){
        Iterator<Material> it = materials.iterator();

        if(materials.isEmpty()){
            System.out.println("No materials found.")
            return;
        }

        while(it.hasNext()){
            Material material = it.next();
            System.out.println(material.getName());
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

        while(it.hasNext() && found = 0){
            Material material = it.next();

            if(material.getName().equalsIgnoreCase(name)){
                it.remove();
                System.out.println("Material removed.");
                found = 1;
            }
        }
        if(found == 0)
            System.out.prinln("Material not found.");
    }

    public void removeUser(String name){
        Iterator<User> it = users.iterator();
        int found = 0;

        while(it.hasNext() && found == 0){
            User user = it.next();

            if(user.getName().equalsIgnoreCase(name)){
                it.remove();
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

            if(material.getName().equalsIgnoreCase(name)){
                found = 1;

                System.out.println("Title: " + material.getTitle());
                System.out.println("Author: " + material.getAuthor());
                System.out.println("Quantity: " + material.getQuantity());

                if(material instanceof Book){
                    System.out.println("Type: Book");
                    System.out.println("Genre: " + book.getGenre());
                }
                else if(material instanceof ComicBook){
                    System.out.println("Type: Comic book");
                    System.out.println("Genre: " + comicbook.getGenre());
                }
            }
        }

        
    }

    public void consultUser(String name){
        Iterator<User> it = users.iterator();
        int found = 0;

        while(it.hasNext() && found == 0){
            User user = it.next();

            if(user.getName().equalsIgnoreCase(name)){
                found = 1;

                System.out.println("Name: " + user.getName());
                System.out.println("Email: " + user.getEmail());

                if(user instanceof Student){
                    System.out.println("Role: Student");
                    System.out.println("Registration: " + student.getRegistration());
                }
                else if(user instanceof Professor){
                    System.out.println("Role: Student");
                    System.out.println("Department: " + professor.getDepartment());
                }
                else if (user instanceof Guest) 
                    System.out.println("Role: Guest");
            }
        }

        if (found == 0) {
            System.out.println("User not found.");
        }
    }
}
