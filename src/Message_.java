/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
import java.util.*;
import java.util.concurrent.ThreadLocalRandom;
import java.security.MessageDigest;
import java.io.FileWriter;
import java.io.IOException;

/**
 *
 * @author Student
 */
public class Message_ {
    String messageID;
    String recipientCell;
    String messageText;
    String messageHash;
    
String generateMessageID(){
   long id= 
}
  
    public boolean checkMessageID(){
    return messageID.length()<=10;
   
}
    public String checkRecipientCell(){
        if(recipient.length()<=10 && recipient.startsWith("+"){
            return "Cell number correct";
        }else{
            return "Cell number incorrect";
        }
    }
    
    public String MessageLength(){
        if (this.text.Length()<= 250){
            return "Message ready to send";
        }else{
            
        }
    }

    
}
