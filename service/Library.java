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
}
