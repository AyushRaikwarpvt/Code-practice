package Collection.Map_Interface.SortedMap;

import java.util.Map;
import java.util.TreeMap;

public class TreeMap_ex {
    static void main(String[] args) {
        TreeMap<Integer,String> Tm = new TreeMap<Integer,String>();
        Tm.put(1,"Ayush");
        Tm.put(2,"Varun");
        Tm.put(4,"Kirten");
        Tm.put(5,"Krutika");
        Tm.put(3,"Nikhil");
        Tm.put(6,"Bhavesh");
        Tm.put(7,"Karan");
        Tm.put(8,"biyu");
        Tm.put(9,"bhakti");
        Tm.put(10,"salu bhai");
        System.out.println(Tm.firstKey());
        System.out.println(Tm.lastKey());
        System.out.println(Tm.ceilingKey(2));
        System.out.println(Tm.floorKey(4));
        System.out.println(Tm.higherKey(5));
        System.out.println(Tm.lowerKey(6));
        System.out.println(Tm.pollFirstEntry());
        System.out.println(Tm.pollLastEntry());
        System.out.println(Tm.headMap(2));
        System.out.println(Tm.tailMap(2));
        System.out.println(Tm.lowerKey(6));
//        Tm.put(null,"Ayush");

    }
}
