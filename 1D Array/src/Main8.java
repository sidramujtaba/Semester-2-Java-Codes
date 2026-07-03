import java.util.*;
public class Main8 {
    public static void main(String[] args) {
        Scanner userinput = new Scanner(System.in);

        TV tv = new TV();

       tv.turnOn();
       tv.setChannel(7);
       tv.volumeUp();

        System.out.println("Channel:" + tv.channel);
        System.out.println("VolumeLevel:"  + tv.volumeLevel);





    }
}
