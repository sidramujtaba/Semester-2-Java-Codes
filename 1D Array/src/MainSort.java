import java.util.*;
public class MainSort {
    public static void main(String[] args) {
    double [] array = {2,8,7,9,4,1,12,18,11};
        System.out.println("Original array:");
        for(int i=0; i<array.length; i++){
            System.out.println(array[i]);
        }
        System.out.println();

        selectionSort(array);

        System.out.println("Sorted array:");
        for(int i=0; i<array.length; i++){
            System.out.println(array[i]);
        }



    }
    public static void selectionSort(double [] list){
        for(int i=0; i<list.length; i++) {
            double currentMindigit = list[i];
            int currentminindex = i;

            for (int j = i + 1; j < list.length; j++) {
                if (currentMindigit > list[j]) {
                    currentMindigit = list[j];
                    currentminindex = j;
                }
            }

            if (currentminindex != i) {
                list[currentminindex] = list[i];
                list[i] = currentMindigit;
            }
            //Example: [5, 2, 8, 1, 3] with i = 0
            //We find minimum is 1 at currentMinIndex = 3
            //Since 0 != 3, we need to swap positions 0 and 3
            //Result: [1, 2, 8, 5, 3]
        }

    }
}
