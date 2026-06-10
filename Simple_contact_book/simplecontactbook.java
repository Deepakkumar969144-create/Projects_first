package Simple_contact_book;
import java.util.*;

public class simplecontactbook {
    static ArrayList<contact> contacts = new ArrayList<>();

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        while (true) {
            System.out.println("==== CONTACT BOOK ====");
            System.out.println("1. add contact");
            System.out.println("2. view contacts");
            System.out.println("3. search contact");
            System.out.println("4. delete contact");
            System.out.println("5. exit");

            System.out.print("enter choice : ");
            int choice = sc.nextInt();
            System.out.println();

            if(choice == 1 ) {
                addcontact(sc);     // add 
                
            }
            else if( choice == 2 ){
                viewcontact();      // view 

            }
            else if( choice == 3 ){
                searchcontact(sc);      // search 

            }
            else if( choice == 4 ){
                deletecontact(sc);      // delete 

            }
            else if( choice == 5 ){
                System.out.println("Good bye! ");
                System.out.println();
                break;      // exist 

            }
            else {
                System.out.println("Invalid choice ! try again. ");
                System.out.println();

            }
        }

    }
    static class contact{
        String name;
        String phone;
        String email;
        contact(){

        }
        contact(String name , String phone , String email ){
            this.name = name;
            this.phone = phone;
            this.email = email;

        }
    }
    public static void addcontact(Scanner sc ){
        contact c = new contact();
        System.out.print("enter name : ");
        c.name = sc.next();
        
        System.out.print("enter phone number : ");
        c.phone = sc.next();

        System.out.print("enter email : ");
        c.email = sc.next();

        contacts.add(c);
        System.out.println("contact added successfully! ");
        System.out.println();

    }
    public static void viewcontact(){
        if(contacts.size() == 0 ){
            System.out.println("no contacts available ");
            System.out.println();
            return;

        }
        System.out.println(" ----- CONTACT LIST ----- ");
        for(contact c : contacts){
            System.out.println("name : " + c.name);
            System.out.println("phone : " + c.phone);
            System.out.println("emmail : " + c.email);
            System.out.println();

        }
    }
    public static void searchcontact(Scanner sc ){
        System.out.print("enter name to search : ");
        String searchname = sc.next();
        boolean found = false;
        for( contact c : contacts){
            if( c.name.equalsIgnoreCase(searchname) ){
                System.out.println("contact found ");
                System.out.println("name : " + c.name);
                System.out.println("phone : " + c.phone);
                System.out.println("email : " + c.email);
                System.out.println();

                found = true;
                break;

            }
        }
        if (found == false ) {
            System.out.println("contact not found ");
            System.out.println();
            
        }
    }
    public static void deletecontact(Scanner sc ){
        System.out.print("enter name to delete : ");
        String deletename = sc.next();
        boolean found = false;
        for( int i = 0 ; i< contacts.size() ; i++ ){
            if(contacts.get(i).name.equalsIgnoreCase(deletename) ){
                contacts.remove(i);
                found = true;
                System.out.println("contact delete successfully ! ");
                System.out.println();
                break;

            }
        }
        if(found == false){
            System.out.println("contact not found ");
            System.out.println();

        }
    } 
    
}