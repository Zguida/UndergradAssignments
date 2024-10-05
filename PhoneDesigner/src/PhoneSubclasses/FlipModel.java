package PhoneSubclasses;

public class FlipModel extends PhoneDesigner.Phone implements PhoneDesigner.Repairable{

    final String processor = "HorseRacer 300";
    final int cacheMB = 3;
    final int storageGB = 16;

    public FlipModel(){
        IMEI.add('d');
    }
    public FlipModel(char c){
        IMEI.add(c);
    }
    public String howToRepair(){
        return "Turn off phone, Turn on phone";
    }
    public String costToRepair(){
        return "One months salary";
    }
    @Override
    public String toString(){
        return String.format("IMEI: %s\nCache: %sMB\nStorage: %sGB", IMEI.get(0), getcacheMB(), getStorageGB());
    }
}