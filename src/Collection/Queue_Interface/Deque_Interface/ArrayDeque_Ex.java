

//ArrayDeque = Dynamic Circular Array + Double Ended + FIFO & LIFO
// + Duplicates Allowed + Null Not Allowed + Not Synchronized.

//Deque (Double Ended Queue) is a linear data structure that allows insertion
// and deletion of elements from both ends: front and rear.but Not Snychronized

//Important Properties
//1. Insertion from both ends.
//2. Deletion from both ends.
//3. Can work as FIFO Queue.
//4. Can work as LIFO Stack.
//5. Extends the Queue interface.
//6. ArrayDeque and LinkedList are common implementations

package Collection.Queue_Interface.Deque_Interface;
import java.util.ArrayDeque;
public class ArrayDeque_Ex {
    public static void main(String[] args) {
        ArrayDeque<Integer> dq = new ArrayDeque<>();
        dq.add(10);
        dq.add(20);
        dq.add(30);
        dq.add(40);
        dq.addLast(55);
        dq.addFirst(11);
        System.out.println(dq);
        System.out.println(dq.peekFirst());
        System.out.println( dq.peek());
    }
}
