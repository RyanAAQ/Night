import java.util.Scanner;

public class TaskSix{
    public static void main(String... args){
    
    Scanner input = new Scanner(System.in);
    
String pass = "Nigger";
while(true){
    System.out.print("Enter the password: ");
    String password = input.next();
    
    if(pass.equals(password)){
    System.out.println("Access Granted");
        break;
    } 
    else{
        System.out.println("Wrong Password");
    }
}
    }
}
        
 
