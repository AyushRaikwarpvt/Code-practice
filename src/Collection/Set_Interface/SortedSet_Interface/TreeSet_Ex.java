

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


        TreeSet<Integer> TS = new TreeSet<>(List.of(34,12,89,34,90,49,24,29,22));
//      TS.add(Null);
        System.out.println(TS.ceiling(23));
        System.out.println(TS.floor(23));
//      PollFirst(),PollLast(),High(),Lower()
        System.out.println(TS.descendingSet());
        System.out.println(TS.subSet(10,100));
        System.out.println(TS.headSet(20));
        System.out.println(TS.tailSet(20));
    }
}
