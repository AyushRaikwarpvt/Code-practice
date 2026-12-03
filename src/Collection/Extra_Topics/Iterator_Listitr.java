package Collection.Extra_Topics;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

public class Iterator_Listitr {
    static void main(String[] args) {
        System.out.println("===============================================");
        ArrayList<Integer> Lts = new ArrayList<>(List.of(12, 34, 67, 90, 23, 56, 45, 78));
        Iterator<Integer> Itr = Lts.iterator();
        while (Itr.hasNext()) {
            if (Itr.next() == 45) {
                Itr.remove();
            }
            System.out.println(Itr.next());

            System.out.println("==============================");
            ArrayList<Integer> sets =
                    new ArrayList<>(List.of(12, 12, 34, 45, 6, 67, 32));

            ListIterator<Integer> listr = sets.listIterator();

            while (listr.hasNext()) {
                System.out.println(listr.next());
            }
            System.out.println(sets);

        }
    }
}
