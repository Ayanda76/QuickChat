import java.util.Scanner;

class LoginDetails {

    
    String StoredUsername;
    String StoredPassword;
    String StoredCellPhoneNumber;
    Scanner inputuser = new Scanner(System.in);

    
    public boolean checkUsername(String Username) {
        
        if (Username.length()>=5 && Username.matches("[A-Za-z0-9_]+")) {
            return true;
        } else {
            System.out.println("");
            return false;
        }
    }

    
    public boolean checkPassword(String Password) {
        
        if (Password.length() >= 8 && Password.matches(".*[A-Z].*") && Password.matches(".*\\d.*") && Password.matches(".*[!@#$%^&*()].*")) {
            return true;
        } else {
            System.out.println("Password must contain at least 8 characters, a capital letter, a number, and a special character.");
            return false;
        }
    }

    
    public boolean checkCellPhoneNumber(String CellPhoneNumber) {
        
        if (CellPhoneNumber.length() == 12 && CellPhoneNumber.startsWith("+27") && CellPhoneNumber.matches(".*[0-9].*")) {
            return true;
        } else {
            System.out.println("Cell phone number must start with +27 and be 10 digits long.");
            return false;
        }
    }

    
    public void register() {
        System.out.println("\n======Register======");

        
        System.out.println("Enter username:");
        String Username = inputuser.nextLine();
        while (!checkUsername(Username)) {
            System.out.println("Do the correct username");
            Username = inputuser.nextLine();
        }

        
        System.out.println("Enter password:");
        String Password = inputuser.nextLine();
        while (!checkPassword(Password)) {
            System.out.println("Do the correct password");
            Password = inputuser.nextLine();
        }

       
        System.out.println("Enter cellphonenumber (+27...):");
        String CellPhoneNumber = inputuser.nextLine();
        while (!checkCellPhoneNumber(CellPhoneNumber)) {
            System.out.println("Do the correct cell number");
            CellPhoneNumber = inputuser.nextLine();
        }

        
        StoredUsername = Username;
        StoredPassword = Password;
        StoredCellPhoneNumber = CellPhoneNumber;

        System.out.println("Registration successful!");
    }

   
    public boolean userLogin() {
        if (StoredUsername == null) {
            System.out.println("No user registered yet.");
            return false;
        }

        int attempts = 3;
        boolean success = false;

        System.out.println("\n=======Login=======");
        while (attempts > 0 && !success) {
            System.out.println("Enter username:");
            String Username = inputuser.nextLine();
            System.out.println("Enter password:");
            String UserPassword = inputuser.nextLine();
            System.out.println("Enter cellphonenumber:");
            String UserCellPhoneNumber = inputuser.nextLine();

            
            if (Username.equals(StoredUsername) && UserPassword.equals(StoredPassword) && UserCellPhoneNumber.equals(StoredCellPhoneNumber)) {
                System.out.println("Welcome, " + Username + "! It is a pleasure meeting you.");
                success = true;
            } else {
                attempts--;
                if (attempts > 0) {
                    System.out.println("Username or password incorrect. Please try again:");
                }
            }
        }

        
        if (!success) {
            System.out.println("Too many attempts. Account is blocked.");
        }

        return success;
    }
}

public class QuickChat_ {

    public static void main(String[] args) {
        Scanner enterMenu = new Scanner(System.in);
        LoginDetails loginDetails = new LoginDetails();
        int choice;

        
        while (true) {
            System.out.println("\n=======MENU=======");
            System.out.println("1. REGISTER");
            System.out.println("2. LOGIN");
            System.out.println("3. EXIT");

            System.out.println("Enter menu option:");
            choice = enterMenu.nextInt();
            enterMenu.nextLine();  

            switch (choice) {
                case 1:
                    loginDetails.register();
                    break;
                case 2:
                    loginDetails.userLogin();
                    break;
                case 3:
                    System.out.println("Goodbye!");
                    return;  
                default:
                    System.out.println("Invalid choice, please try again.");
            }
        }
    }
}