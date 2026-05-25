import java.util.Scanner;
import java.util.ArrayList;
import java.util.Random;
import java.io.FileWriter;
import java.io.IOException;

class Message{
    String messageID;
    int messageNumber;
    String recipient;
    String messageText;
    String messageHash;
    String status;
    
 public Message(int messageNumber, String recipient, String messageText){
     this.messageNumber = messageNumber;
     this.recipient = recipient;
     this.messageText = messageText;
     this.messageID = generateMessageID();
     this.messageHash = createMessageHash();
     this.status = "Stored";
 }
 String generateMessageID(){
     Random rand = new Random();
     long num = 1000000L + rand.nextLong(9000000L);
     return String.valueOf(num);
 }
 boolean checkMessageID(){
     return messageID.length()<=10;
 }
 String checkRecipientCell(){
     if (recipient.length() == 12 && recipient.startsWith("+27") && recipient.matches("\\+27[0-9]{9}")){
         return "Cell phone number successfully captured.";
     }else{
         return "Cell phone number does not contain an international code. Please enter the correct number & try again";
     }
 }
 String createMessageHash(){
     String idPart = messageID.substring(0, 2);
     String[] words = messageText.trim().split("\\s+");
     String firstword = words.length > 0? words[0].toUpperCase().replaceAll("[^A-Z0-9]","") :"";
     String lastword = words.length > 1? words[words.length - 1].toUpperCase().replaceAll("[^A-Z0-9]", "") : firstword;
     return idPart + ":" + messageNumber +":" + firstword + lastword;
     
 }
 String SentMessage (int choice){
     switch (choice){
         case 1:
            status = "Sent";
            return "Message successfully sent.";
         case 0:
             status = "Disregarded";
             return "press 0 to delete the message.";
         case 2:
             status = "Stored";
             return "Message successfully stored.";
         default:
             return "Invalid choice";
     }
 }
 String printMessage(){
     return "messageID: " + messageID + "n" +
             "messageHash: " + messageHash + "n" +
             "Recipient: " + recipient + "n" +
             "messageText: " + messageText + "n" +
             "Status: " + status;
     
    
 }
    String getStatus() { return status; }
    String getMessageHash() { return messageHash;}
    String getMessageID() { return messageID;}
    String getRecipientCell() { return recipient;}
}
        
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
    static ArrayList<Message> messages = new ArrayList<>();
    static int totalSent = 0;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        LoginDetails loginDetails = new LoginDetails();
        int choice;

        
        while (true) {
            System.out.println("\n=======MENU=======");
            System.out.println("1. REGISTER");
            System.out.println("2. LOGIN");
            System.out.println("3. EXIT");

            System.out.println("Enter menu option:");
            choice = sc.nextInt();
            sc.nextLine();  

            switch (choice) {
                case 1:
                    loginDetails.register();
                    break;
                case 2:
                   if (loginDetails.userLogin()){
                       runMessagingMenu(sc);
                   }
                    break;
                case 3:
                    System.out.println("Goodbye!");
                    return;  
                default:
                    System.out.println("Invalid choice, please try again.");
            }
        }
    }
    static void runMessagingMenu(Scanner sc){
        System.out.println("Welcome to QuickChat.");
        System.out.println("How many messages do you wish to enter? ");
        int numMessages = sc.nextInt();
        sc.nextLine();
        
        for (int i = 0; i < numMessages; i++){
            System.out.println("\n--- Message" + (i + 1) + " ---");
            
            System.out.print("Enter Recipient number: ");
            String Recipient = sc.nextLine();
            
            System.out.print("Enter message (max 250 chars): ");
            String text = sc.nextLine();
            
            if (text.length() > 250){
                System.out.println("Please enter a message of less than 250 characters.");
                i--;
                continue;
            }
            Message msg = new Message (i, Recipient, text);
            System.out.println(msg.checkRecipientCell());
            
            System.out.println("1. Send Message\n2. Store Message\n0. Disregard Message");
            System.out.print("Choose option:");
            int msgChoice = sc.nextInt();
            sc.nextLine();
            
            String result = msg.SentMessage(msgChoice);
            System.out.println(result);
            
            if (msgChoice == 1) totalSent++;
            messages.add(msg);
        }
        
        int option;
        do{
            System.out.println("\n1) Send Messages");
            System.out.println("2) Show recently sent messages");
            System.out.println("3) Quit to main menu");
            System.out.print("Choose option: ");
            option = sc.nextInt();
            sc.nextLine();
            
            switch (option) {
                case 1:
                    System.out.println("Coming soon.");
                    break;
                case 2:
                    printMessages();
                    break;
                case 3:
                    storeMessage();
                    System.out.println("Total messages sent: " + totalSent);
                    System.out.println("Returning to main menu...");
                    break;
                
            }
        }while (option!= 3);
            
    }
            static void printMessages() {
                boolean found = false;
                for (Message m : messages) {
                    if (m.getStatus().equals("Sent")) {
                        System.out.println("\n" + m.printMessage());
                        found = true;
                    }
                }
                if (!found) {
                    System.out.println("No sent messages to display.");
                }
            }
            
            static void storeMessage() {
                StringBuilder sb = new StringBuilder();
                sb.append("[\n");
                
                for (int i = 0; i < messages.size(); i++) {
                    Message m = messages.get(i);
                    sb.append("{\n");
                    sb.append(" \"MessageID\": \"").append(m.getMessageID()).append("\",\n");
                    sb.append(" \"MessageHash\": \"").append(m.getMessageHash()).append("\",\n");
                    sb.append(" \"Status\": \"").append(m.getStatus()).append("\"\n");
                    sb.append("}");
                   
                 if (i < messages.size() - 1){
                     sb.append(",");
                 }
                 sb.append("\n");
            }
                
                sb.append("]");
                
                try (FileWriter file = new FileWriter("messages.json")){
                    file.write(sb.toString());
                    System.out.println("Messages stored to messages.json");
                    
                }catch (IOException e) {
                    System.out.println("Error saving file: " + e.getMessage());
                }
            }
}





      