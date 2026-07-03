public class TV {
    int channel;
    int volumeLevel;
    boolean on;


    TV() {
    channel =1;
    volumeLevel =1;
    on = true;

    }

    public void turnOn(){
        on = true;
    }
    public void turnOff(){
        on = false;
    }
    public void setChannel(int newChannel){
        if(on && newChannel >=1 && newChannel<= 120){
            channel = newChannel;
        }
    }
    public void setVolumeLevel(int newVolumeLevel){
        if(on && newVolumeLevel >=1 && newVolumeLevel<= 120){
            volumeLevel = newVolumeLevel;
        }
    }

    public void channelUp(){
        if(on && channel >=1 && channel<= 120){
            channel++;
        }

    }
    public void channelDown(){
        if(on && channel >=1 && channel<= 120){
            channel--;
        }

    }
    public void volumeUp(){
        if(on && volumeLevel >=1 && volumeLevel<= 7){
            volumeLevel++;
        }

    }
    public void volumeDown(){
        if(on && volumeLevel >=1 && volumeLevel<= 7){
            volumeLevel--;
        }

    }



}