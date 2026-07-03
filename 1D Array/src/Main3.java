import java.util.*;
public class Main3 {
   public  static void main(String[] args) {
       int[] sourcearray ={2,3,4,5,6,7};
       int [] targetarray = new int[sourcearray.length-2];

       /*for(int i=0; i<sourcearray.length; i++){
           targetarray[i] = sourcearray[i];
       }

       System.out.println("the elements of targetarray are:" + Arrays.toString(targetarray));*/
       // to convert array into readable string
       System.arraycopy(sourcearray, 2, targetarray, 0, sourcearray.length-2);
       System.out.println("The elements of targetarray are:" + Arrays.toString(targetarray));

    }
}
