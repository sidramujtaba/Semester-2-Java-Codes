import java.util.*;

public class Main7 {
    public static void main(String[] args) {
        Scanner userinput = new Scanner(System.in);
        System.out.print("Enter the element in the array to search for:");
        int key = userinput.nextInt();
        userinput.nextLine();
        int[] list1 = {1, 2, 3, 4, 5, 6, 7};
        int result = linearSearch(list1, key);

        System.out.println("Element found at index: " + result);


        System.out.println(Arrays.toString(list1));
        userinput.close(); // Close the scanner
    }

    public static int linearSearch(int[] array, int key) { // Changed void to int
        for (int i = 0; i < array.length; i++) {
            if (key == array[i]) {
                return i; // Return index if found
            }
        }
        return -1; // Return -1 only after checking all elements
    }
}