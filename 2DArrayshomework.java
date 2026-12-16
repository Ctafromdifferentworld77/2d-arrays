
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int[][] A = new int[10][10];
        int[][] B = new int[10][10];
        int[][] C = new int[10][10];

        int r1, c1, r2, c2;

        // Input dimensions
        System.out.print("Enter rows and columns of first matrix: ");
        r1 = sc.nextInt();
        c1 = sc.nextInt();

        System.out.print("Enter rows and columns of second matrix: ");
        r2 = sc.nextInt();
        c2 = sc.nextInt();
        if (c1 != r2) {
        System.out.println("Matrix multiplication is not possible.");
        return;
        
        } 
        System.out.print("Enter the elements of the first matrix");
        
        for (int i = 0; i < r1; i++) {
            for (int j = 0; j < c1; j++) {
                A[i][j] = sc.nextInt();
            }
        }
        
        System.out.print("Enter the elements of the Second matrix");
        
        for (int i = 0; i < r2; i++) {
            for (int j = 0; j < c2; j++) {
                B[i][j] = sc.nextInt();
            }
        }

        for (int k = 0; k < c1; k++) {
            C[i][j] += A[i][k] * B[k][j];
        }
    }
    
    System.out.println("Resultant Matrix:");
        for (int i = 0; i < r1; i++) {
            for (int j = 0; j < c2; j++) {
                System.out.print(C[i][j] + "\t");
            }
            System.out.println();
        }

        sc.close();
    }
}

// miss i have a few errors could we cover those next class thank you.