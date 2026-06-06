import java.util.Scanner;
import service.Library; 

import model.material.*;
import model.user.*;

public class Main{
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Library library = new Library();
        int op = 0;

        while(op != 9){
            System.out.println("Welcome to the Library System!");
            System.out.println("Options:");
            System.out.println("1. Add Material");
            System.out.println("2. View Materials");
            System.out.println("3. Remove Material");
            System.out.println("4. Consult Material");
            System.out.println("5. Add User");
            System.out.println("6. View Users");
            System.out.println("7. Remove User");
            System.out.println("8. Consult Material");
            System.out.println("9. Exit");
            System.out.println("Type an option:");
            op = scanner.nextInt();
            scanner.nextLine();

            switch(op){
                case 1:
                    System.out.println("\nEnter material type (Book / ComicBook / Magazine):");
                    String materialType = scanner.nextLine();

                    System.out.println("\nEnter material name: ");
                    String materialName = scanner.nextLine();

                    System.out.println("\nEnter material author: ");
                    String materialAuthor = scanner.nextLine();

                    System.out.println("\nEnter material quantity: ");
                    int materialQuantity = scanner.nextInt();
                    scanner.nextLine();

                    if(materialType.equalsIgnoreCase("book")){
                        System.out.println("\nEnter book genre: ");
                        String bookGenre = scanner.nextLine();
                        Book book = new Book(materialName, materialAuthor, materialQuantity, bookGenre);
                        library.addMaterial(book);
                    }
                    else if(materialType.equalsIgnoreCase("ComicBook")){
                        System.out.println("\nIs the comic book colored? Type 'true' or 'false' ");
                        boolean comicColored = scanner.nextBoolean();
                        scanner.nextLine();
                        ComicBook comicbook = new ComicBook(materialName, materialAuthor, materialQuantity, comicColored);
                        library.addMaterial(comicbook);
                    }
                    else if(materialType.equalsIgnoreCase("Magazine")){                      
                        Magazine magazine = new Magazine(materialName, materialAuthor, materialQuantity);
                        library.addMaterial(magazine);
                    }
                    break;

                case 2:
                    library.showMaterials();
                    break;

                case 3:
                    System.out.println("\nEnter the name of the material to remove: ");
                    String removeMaterial = scanner.nextLine();
                    library.removeMaterial(removeMaterial);
                    break;

                case 4:
                    System.out.println("\nEnter the name of the material to consult: ");
                    String consultMaterial = scanner.nextLine();
                    library.consultMaterial(consultMaterial);
                    break;

                case 5:
                    System.out.println("\nEnter user role (Student / Professor / Guest):");
                    String userRole = scanner.nextLine();

                    System.out.println("\nEnter user name:");
                    String userName = scanner.nextLine();

                    System.out.println("\nEnter user email:");
                    String userEmail = scanner.nextLine();

                    System.out.println("\nEnter user password:");
                    String userPassword = scanner.nextLine();

                    if(userRole.equalsIgnoreCase("student")){
                        System.out.println("\nEnter student registration:");
                        String studentRegistration = scanner.nextLine();
                        Student student = new Student(userName, userEmail, userPassword, studentRegistration);
                        library.addUser(student);
                    }
                    else if(userRole.equalsIgnoreCase("professor")){
                        System.out.println("\nEnter professor department:");
                        String professorDepartment = scanner.nextLine();
                        Professor professor = new Professor(userName, userEmail, userPassword, professorDepartment);
                        library.addUser(professor);
                    }
                    else if(userRole.equalsIgnoreCase("guest")){
                        Guest guest = new Guest(userName, userEmail, userPassword);
                        library.addUser(guest);
                    }
                    break;

                case 6:
                    library.showUsers();
                    break;

                case 7:
                    System.out.println("\nEnter the name of the user to remove: ");
                    String removeUser = scanner.nextLine();
                    library.removeUser(removeUser);
                    break;
                
                case 8:
                    System.out.println("\nEnter the email of the user to consult: ");
                    String consultUser = scanner.nextLine();
                    library.consultUser(consultUser);
                    break;
                default:
                    System.out.println("\nInvalid option. Try again");
            }
        }
        scanner.close();
    }
}