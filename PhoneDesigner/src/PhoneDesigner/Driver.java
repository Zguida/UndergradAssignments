package PhoneDesigner;


import java.util.ArrayList;

import PhoneSubclasses.*;

public class Driver {
    public static void main(String[] args) {
        ArrayList<Phone> Inventory = new ArrayList<>();

        BarModel BarModel = new BarModel('s');
        BarModel BarModelClone = (BarModel)BarModel.clone();
        BarModel s1 = (BarModel)BarModel.clone();

        Inventory.add(BarModel);
        Inventory.add(BarModelClone);
        Inventory.add(s1);
        
        s1.setCache(10);
        s1.setStorage(40);
        BarModelClone.setIMEI('t');
        BarModel.setStorage(50);
        BarModel.setCache(10);
        BarModelClone.setCache(15);
        BarModelClone.setStorage(100);

        Inventory.sort(new sorter());

        for (Phone p : Inventory) {
            System.out.println(p);
        }
    }
}
