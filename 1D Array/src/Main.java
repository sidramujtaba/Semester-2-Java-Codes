import java.util.*;
public class Main{
   public static void main(String[] args) {
       double [] array = {1,2,3,4,5,5,5};  // declaring creating and initializing an array
       double max = array[0];
       int indexOfMax =0;
       for(int i=1; i<array.length; i++){
           if( array[i] >= max){
               max = array[i];
               indexOfMax = i;
           }
       }
       System.out.println("The index of maximum number is : " + indexOfMax);


    }
}