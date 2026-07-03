import java.util.*;
public class Main5 {
    public static void main(String[] args){
        int x=1; //Java is pass by value, meaning a copy of the value is passed to the method, not the original variable itself.
                // primitive type
        int [] y = new int[10]; // reference type
        mm(x,y);

        System.out.println("the value of x is :" + x);
        System.out.println("the value of array y at index 0 is:" + y[0]);



    }

    public static void mm(int number, int [] array){
        number = 10001;
        array[0] = 900;
    }
}

