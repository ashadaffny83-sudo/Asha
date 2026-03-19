import java.util.Scanner;
public class task {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String correctUsername = "user";
        int correctPassword = "1234";
        System.out.print("Enter Username: ");
        String username = sc.nextLine();
        System.out.print("Enter Password: ");
        Int password = sc.nextInt();
        if (username.equals(correctUsername) && password.equals(correctPassword)) {
            System.out.println("Login Successful!");
        }
        else{
            System.out.println("Login unsuccessful!");
        }
        
        
    }
}