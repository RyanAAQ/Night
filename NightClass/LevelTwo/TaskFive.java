import java.util.Scanner;

public class TaskFive{
    public static void main(String... args){
    
    Scanner input = new Scanner(System.in);
        
int count = 1;
int sum = 0;

while(count <= 5){
    System.out.print("Enter number -> " + count + ": ");
    int number = input.nextInt();
    
    sum += number;
    
count++;
}
System.out.print("The sum = " + sum);
    }
}
        
 
