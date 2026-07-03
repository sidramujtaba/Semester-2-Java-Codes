import java.util.*;
public class Main{
  public static void main(String[] args) {  //Main function
    // return value type in main method is void
    int i = 5;
    int j = 6;
    int k = max(i, j);
    System.out.println("The maximum between" + i + "and" + j + "is:" + k);
  }


    public static int max(int num1, int num2){ // return max of two numbers
      int result;

      if(num1 > num2){
        result = num1;
      }
      else{
        result= num2;
      }
      return result;
    }


}