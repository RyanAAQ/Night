import java.util.Scanner;

public class TaskNine{
    public static void main(String... args){
        
        Scanner input = new Scanner(System.in);
        
int count = 1;
    System.out.print("Enter the 5 numbers: ");
    int number = input.nextInt();
    
    int largest = number;

while(count <= 4){
    System.out.print("Enter the 5 numbers: ");
    int numbers = input.nextInt();
    
    if(numbers > largest){
        largest = numbers;
    }
count++;
}
System.out.print("The largest number = " + largest);
    }
}
