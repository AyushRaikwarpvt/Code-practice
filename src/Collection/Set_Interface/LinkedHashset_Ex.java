
package Collection.Set_Interface;

import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

public class LinkedHashset_Ex {
    static void main(String[] args) {
        Set<Integer> hs = new LinkedHashSet<Integer>(List.of(1,2,7,4,5));
        System.out.println(hs);
    }
}
