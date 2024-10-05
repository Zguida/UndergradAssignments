package com.ZachGuida.TreeMap;

public class MyTreeMapTest {
    public static void main(String[] args) {
        MyTreeMap<Integer, String> test = new MyTreeMap<>(1);
        test.put(8, "1");
        test.put(12, "2");
        test.put(4, "3");
        test.put(3, "4");
        test.put(6, "5");
        test.put(10, "6");
        test.put(14, "7");
        test.remove(14);
        test.remove(6);
        test.remove(12);
        for (Integer identifier : test) {
            System.out.println(identifier);
        }
        System.out.println(test.values());
    }
}
