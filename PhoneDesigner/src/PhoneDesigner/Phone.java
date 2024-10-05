package PhoneDesigner;

import java.util.ArrayList;
import java.util.Comparator;


public class Phone implements Cloneable, Comparable<Phone> {
    int cacheMB;
    int storageGB;
    protected ArrayList<Character> IMEI = new ArrayList<>();

    public void setIMEI(char c){
        IMEI = new ArrayList<>();
        IMEI.add(c);
    }
    @Override
    public Object clone(){
        try {
            return super.clone();
        } catch (CloneNotSupportedException e) {
            System.exit(-1);
        }
        return null;
    }
    public int getStorageGB(){
        return this.storageGB;
    }
    public int getcacheMB(){
        return this.cacheMB;
    }
    public void setCache(int c){
        this.cacheMB = c;
    }
    public void setStorage(int s){
        this.storageGB = s;
    }
    @Override
    public String toString(){
        return String.format("%s", IMEI.get(0));
    }
    @Override
    public int compareTo(Phone o) {
        return -1;
    }
}
class sorter implements Comparator<Phone>{
    @Override
    public int compare(Phone phone1, Phone phone2){
        int cacheCompare = Integer.valueOf(phone1.getcacheMB()).compareTo(
            phone2.getcacheMB());

        int storageCompare = Integer.valueOf(phone1.getStorageGB()).compareTo(
            phone2.getStorageGB());

        return (cacheCompare == 0) ? storageCompare: cacheCompare;
    }
}

