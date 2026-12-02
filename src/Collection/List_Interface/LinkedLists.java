// LinkedList

// LinkedList is a linear data structure in Java that belongs to the Collection
// Framework. It stores elements in nodes, where each node contains data and
// references to the previous and next nodes.

//. Important Properties
//- Dynamic size – grows and shrinks automatically.
//        - Maintains insertion order.
//- Allows duplicate elements.
//- Allows multiple null values.
//- Does not support direct index-based access efficiently.
//- Insertion and deletion at the beginning or end are efficient.
//        - Not synchronized (not thread-safe by default).
//        - Internally uses a Doubly Linked List.

//Important Methods
// Method	Purpose
// add()	Add element
// addFirst()	Add at beginning
// addLast()	Add at end
// get()	Access element
// getFirst()	Get first element
// getLast()	Get last element
// set()	Update element
// remove()	Remove element
// removeFirst()	Remove first element
// removeLast()	Remove last element
// peek()	Retrieve first element without removing
// poll()	Retrieve and remove first element
// offer()	Add element to the queue
// contains()	Search element
// size()	Get total elements
// clear()	Remove all elements
// isEmpty()	Check whether empty

package Collection.List_Interface;
import java.util.LinkedList;

public class LinkedLists {
    public static void main(String[] args) {

        LinkedList<String> Names = new LinkedList<>(java.util.List.of("Ayush","Kirten","Varun"));
        Names.add("Anuradha");
        Names.add("Kajal");
        System.out.println(Names);
        System.out.println(Names.peek());
        System.out.println(Names.poll());
        System.out.println(Names);
        Names.offer("Ayush");
        System.out.println(Names);
//      Much Of Methods







    }
}
