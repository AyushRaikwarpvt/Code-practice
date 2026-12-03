package Collection.Map_Interface;

import java.util.Hashtable;

public class HashTable_ex {
    static void main(String[] args) {
        Hashtable<Integer, String> hashtable = new Hashtable<>();
        hashtable.put(3, "bunty");
        hashtable.put(5, "Ayush");
        hashtable.put(2, "Varun");
        hashtable.put(4, "Vaibhav");
        hashtable.put(1, "Ankit");
        hashtable.put(6, "Narayan");
        System.out.println(hashtable);

    }
}
