package ch08.sec02;

public class RemoteControlMain {
    public static void main(String[] args) {
        RemoteControl rc = new TvRemoteControl();
        rc.turnOn();
        TvRemoteControl rc1 = (TvRemoteControl)rc;
        // turnOff 호출!!
        rc1.turnOff();

        for(int i = 0; i<20; i++){
            rc.volumeup();
        }

        for(int i = 0; i<20; i++){
            rc.volumedown();
        }

    }
}
