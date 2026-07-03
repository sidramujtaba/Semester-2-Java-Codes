import java.util.*;

public class Main{

    public static void main(String[] args) {
        Scanner userinput = new Scanner(System.in);
        int[][] matrix = new int[2][2];

        System.out.println("Enter the values for a 2x2 matrix (" + matrix.length + " rows and " + matrix[0].length + " columns):");
        System.out.println("Enter " + (matrix.length * matrix[0].length) + " integers:");

        // Fixed: Changed i++ to j++ in the inner loop
        for(int i = 0; i < matrix.length; i++){
            for(int j = 0; j < matrix[i].length; j++){
                matrix[i][j] = userinput.nextInt();
            }
        }

        // Optional: Display the matrix to verify input
        System.out.println("\nThe entered matrix is:");
        for(int i = 0; i < matrix.length; i++){
            for(int j = 0; j < matrix[i].length; j++){
                System.out.print(matrix[i][j] + "\t");
            }
            System.out.println();
        }

        userinput.close();
    }
}