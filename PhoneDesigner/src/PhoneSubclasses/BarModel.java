package PhoneSubclasses;


public class BarModel extends PhoneDesigner.Phone implements PhoneDesigner.Repairable{
    
    final String processor = "DragonSlayer 600";
    final int cacheMB = 8;
    final int storageGB = 32;

    public BarModel(){
        IMEI.add('d');
    }
    public BarModel(char c){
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
