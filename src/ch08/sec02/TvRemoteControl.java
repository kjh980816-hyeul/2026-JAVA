package ch08.sec02;

/* 인터페이스를 상속받을 땐 implements 키워드를 사용한다. 그리고
인터페이스를 상속받는다라고 표현하지 않고 구현한다라고 표혆나다.
 */

public class TvRemoteControl implements RemoteControl{
    private int volume = MIN_VALUME;
    private int memoryVolume = MIN_VALUME;
    @Override
    public void turnOn() {
        System.out.println("Tv를 켠다.");
    }

    @Override
    public void volumeup() {
        if(volume <MAX_VALUME) {
            volume++;
        }
            displayVolume();
    }

    @Override
    public void volumedown() {
        if(volume > MIN_VALUME) {
            volume--;
        }
            displayVolume();
    }

    @Override
    public void mute() {
        if(volume != MIN_VALUME) {
            memoryVolume = volume;
            volume = MIN_VALUME;
            System.out.print("(음소거) ");
        } else {
            volume = memoryVolume;
        }
        displayVolume();
    }

    private void displayVolume() {
        System.out.println("volume: " + volume);
    }

    public void turnOff() {
        System.out.println("Tv를 끄다.");
    }
}
