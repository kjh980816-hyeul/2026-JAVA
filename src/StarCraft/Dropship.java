package StarCraft;

//수송선
public class Dropship extends Unit{
    int loadIdx = 0;
    //8개의 유닛을 태울 수 있는 공간이 필요
    private Unit[] units = new Unit[8];

    public void load(Unit unit) {
        if(loadIdx == units.length){
            return;
        }
        units[loadIdx++] = unit;
    }

    public void check() {
        for(int i = 0 ; i< units.length; i++) {
            System.out.printf("[%d]: %s\n", i, units[i]);
        }
    }

    public Unit unload(int unloadIdx) {
        Unit temp = units[unloadIdx];
        for(int i = unloadIdx+1 ; i< units.length ; i++) {
            if(units[i] == null) {break;}
            units[i-1] = units[i];
        }
        units[--loadIdx] = null;
        return temp;
    }
}
