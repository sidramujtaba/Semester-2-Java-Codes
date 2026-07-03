import java.util.*;
public class Main6 {
    public static void main(String[] args) {
        int [] list1 ={1,2,3,4,5,6};
        int [] list2 = reverse(list1);

        System.out.println(Arrays.toString(list2));

    }

    public static int[] reverse (int [] array){
        int [] result = new int[array.length];
        for(int i=0, j = result.length-1; i<array.length ; i++, j--){
            result[j] = array[i];

        }
        return result;
    }
}
