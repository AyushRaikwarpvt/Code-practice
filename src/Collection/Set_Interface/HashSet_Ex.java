// Definition: HashSet is an implementation class of the Set interface
// that stores unique elements using a hash table.

package Collection.Set_Interface;

import java.util.LinkedHashSet;
import java.util.List;

public class HashSet_Ex {
    static void main(String[] args) {
       LinkedHashSet<Integer> Hs = new LinkedHashSet<>(List.of(90,34,78,12,67));
       Hs.add(null);
       Hs.add(null);
        System.out.println(Hs);
        Hs.addFirst(12);
        System.out.println(Hs.size());
    }
}
