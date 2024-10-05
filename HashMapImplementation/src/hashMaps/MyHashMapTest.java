package hashMaps;

import java.util.Map;

public class MyHashMapTest {
    public static void main(String[] args) {
        Map<String, Integer> map = new MyHashMap<String, Integer>();
        map.put("red", 1);
        map.put("blue", 4);
        map.put("blue", 2);
        map.remove("blue");

        if (map.containsKey("red")){
            System.out.println("contains red.");
        }
    }
}
