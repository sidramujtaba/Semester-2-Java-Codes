import java.util.*;

public class Main9 {
    public static void main(String[] args) {
        // Call the getArray() method to create and fill the 2D array
        int[][] myArray = getArray();

        // Display the 2D array
        System.out.println("The 2D array is:");
        for (int i = 0; i < myArray.length; i++) {
            for (int j = 0; j < myArray[i].length; j++) {
                System.out.print(myArray[i][j] + " ");
            }
            System.out.println();
        }
    }

    // Separate public function (just like your reverse method)
    public static int[][] getArray() {
        Scanner input = new Scanner(System.in);

        int[][] m = new int[3][4];
        System.out.println("Enter " + m.length + " rows and " +
                m[0].length + " columns: ");

        for (int i = 0; i < m.length; i++) {
            for (int j = 0; j < m[i].length; j++) {
                m[i][j] = input.nextInt();
            }
        }
        return m;
    }
}