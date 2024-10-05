import hashMaps.*;

public class HashMapDriver{

    public static void main(String[] Args){
        MyHashMap<Integer,String> test = new MyHashMap<>();

        test.put(1, "hi");
        test.put(1, "Hey");

        System.out.println(test.get(1));
    }
}