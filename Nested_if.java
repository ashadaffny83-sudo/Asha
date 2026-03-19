import java.util.Scanner;
public class Nested_if{
    public static void main(String[] args){
        Scanner reader = new Scanner(System.in);
        System.out.println("Enter a number:");
        int num = reader.nextInt();
        if (num<100){
            System.out.println("The number is below 100");
            if (num % 2==0){
                System.out.println("The number is even");
            }
            else{ 
                System.out.println("The number is odd number");
            }
        }
        else{
            System.out.println("The number is not below 100");
        }
    }
}