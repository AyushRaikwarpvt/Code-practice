package Collection.List_Interface;
//Array Lsit

//Important point

//Remember in one line: ArrayList = Dynamic Array + Insertion Order + Duplicates + Index-Based Access.

//Resizable array jaisa structure jo fast access deta
// hai, lekin middle me insert/delete slow hota hai
//Java ke andar ArrayList ek normal array ka hi wrapper hai.
//Jab list full ho jaati hai, to naya array create hota hai jiska size ~1.5x hota hai,
// aur purane data ko copy kar diya jaata hai (costly operation).
//Default capacity: 10


//Method
// add()	Add item to end
// add(index, val)	Insert at specific index
// get(index)	Access value by index
// set(index, val)	Update value at index
// remove(index)	Remove by index
// contains(val)	Check if value exists
// size()	Total elements


// How much Ways to Initalize and Difine(Value Fill Krna )

//(A) -Initalize
// 1)Using Default Constructor
     //ArrayList<String> Cars_Names = new ArrayList<>();

//  2) Using Initial Capacity
     // ArrayList<Integer> list = new ArrayList<>(20);


//B) Defination and Filling the element
//1) Using The Another Collection
//    Copyies all Elelemnt to Another Collection

//2) using AsList();
//3) using LilstOf();
//4) Add Method
//5) Add all
//Others but it's Common



















import java.util.ArrayList;
import java.util.List;
public class ArrayLists {

    public static void main(String[] args) {
//        ArrayList Rivise
// 1)
        ArrayList<String> Cars_Names = new ArrayList<>();
        Cars_Names.add("BMW");
        Cars_Names.add("Mercedes");
        Cars_Names.add("Audi");
        Cars_Names.add("Ford");

//   2)
        ArrayList<String> BikeNames = new ArrayList<>(5);
        BikeNames.add("Bajaj palsur");
        BikeNames.add("Honda shine");
        BikeNames.add("royal infiled");
        BikeNames.add("Apache RTR");
        BikeNames.add("Kawasaki Ninza");

//    Defination of and fill element

//    1) Copies All Element
        ArrayList<String> Class_12 = new ArrayList<>();
        Class_12.add("Bunty");
        Class_12.add("Binod");

        ArrayList<String> Class_11_12 = new ArrayList<>(Class_12);
        Class_11_12.add("Suresh");
        Class_11_12.add("Dongesh");

        System.out.println(Class_11_12);

//        Code Practice
        ArrayList<Integer> Rank =  new ArrayList<>(List.of(22,12,31,45));
        Rank.add(45);
        System.out.println(Rank.get(0));
        Rank.set(1,33);
        Rank.remove(2);
//       \Much Mores Methods







//        System.out.println(Cars_Names.size());




    }
}
