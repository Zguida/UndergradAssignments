package PhoneSubclasses;

public class FoldModel extends PhoneDesigner.Phone{

    final String processor = "SpeedRacer 800";
    final int cacheMB = 6;
    final int storageGB = 64;

    public FoldModel(){
        IMEI.add('d');
    }
    public FoldModel(char c){
        IMEI.add(c);
    }
    @Override
    public String toString(){
        return String.format("IMEI: %s\nCache: %sMB\nStorage: %sGB", IMEI.get(0), getcacheMB(), getStorageGB());
    }
}
