import java.util.*;
public class Main2 {
    public static void main(String[] args) {
        double [] array = {1.2,3,4,5,6};
        double temp = array[0];

        for(int i=1; i<array.length; i++){ // shifting elements to left
            array[i-1] = array[i]; // 2nd index par 3rd index ki value ah jaye gi we are moving left side
        }

        array[array.length-1] = temp; //move the first element to fill in the last position

        System.out.println("After:" + Arrays.toString(array));

    }
}
