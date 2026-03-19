import java.util.Scanner;
public class Transpose{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Rows:");
        int r = sc.nextInt();
        System.out.println("columns:");
        int c = sc.nextInt();
        int[][] matrix = new int[r][c];
        System.out.println("Enter elements");
        int row=sc.nextInt();
        System.out.println("Enter elements");
        int column=sc.nextInt();
        for(int i=0;i<r;i++){
            for(int j=0;j<c;j++){
            matrix[i][j]=sc.nextInt();
            }
        }     
        System.out.println("After");
        for(int i=0;i<c;i++){
            for(int j=0;j<r;j++){
                matrix[j][i]=sc.nextInt();
                System.out.print(matrix[j][i]);
            }
        }
    }
}
