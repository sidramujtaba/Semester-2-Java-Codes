
      import java.util.*;

       public class Main4 {

           public static void main(String[] args) {
               // Invoke the method with an array variable
               int[] list = {3, 1, 2, 6, 4, 2};
               System.out.print("Array elements: ");
               printArray(list);

               System.out.print("\nAnonymous array: ");
               // Invoke the method with an anonymous array
               printArray(new int[]{3, 1, 2, 6, 4, 2});
           }

           public static void printArray(int[] array) {
               for (int i = 0; i < array.length; i++) {
                   System.out.print(array[i] + " ");
               }
           }
       }


