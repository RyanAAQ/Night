import java.util.Scanner;

public class TaskTen{
    public static void main(String... args){
        
        Scanner input = new Scanner(System.in);
        
int count = 1;
    System.out.print("Enter the 5 numbers: ");
    int number = input.nextInt();
    
    int smallest = number;

while(count <= 4){
    System.out.print("Enter the 5 numbers: ");
    int numbers = input.nextInt();
    
    if(numbers < smallest){
        smallest = numbers;
    }
count++;
}
System.out.print("The smallest number = " + smallest);
    }
}
