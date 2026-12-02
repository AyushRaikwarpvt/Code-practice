//TreeSet ka use:
//- Unique elements store karna.
//- Automatically sorted data maintain karna.
//- Minimum aur maximum element find karna.
//- Kisi element se greater ya smaller element find karna.
//- Range-based operations perform karna.

//Basic methods

//Method	Work
//add()	Element add karta hai
//remove()	Element delete karta hai
//contains()	Element present hai ya nahi
//first()	Smallest element
//last()	Largest element
//size()	Total elements
//isEmpty()	Set empty hai ya nahi
//clear()	All elements remove

package Collection.Set_Interface.SortedSet_Interface;

import java.util.List;
import java.util.SortedSet;
import java.util.TreeSet;

public class TreeSet_Ex {
    static void main(String[] args) {
        SortedSet<Integer> set = new TreeSet<>(List.of(98,34,78,11,3,9,34));
        set.add(98);
        System.out.println(set.first());
        System.out.println(set.last());
        System.out.println(set);

    }
}
