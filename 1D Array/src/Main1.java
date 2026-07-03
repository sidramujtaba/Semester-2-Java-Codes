import java.util.*;
public class Main1 {
    public static void main(String[] args) {
        double [] array = {1,2,3,4,5,6};// another way double []array = new double [9] (just creating and declaring)
        for(int i=1; i<array.length -1; i++){
            int j = (int)(Math.random()*array.length);

            double temp = array[i];
            array[i]= array[j];
            array[j] = temp;

        }
        System.out.println("After:  " + Arrays.toString(array));

    }
}
