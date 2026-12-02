//Simple words mein, PriorityQueue mein jo element pehle insert hua hai,
// zaroori nahi ki woh pehle remove ho. Element ki priority decide karti
// hai ki kaunsa element pehle niklega.


package Collection.Queue_Interface;
import java.util.List;
import java.util.PriorityQueue;
public class PriorityQueue_Ex {
    public static void main(String[] args) {
        PriorityQueue<Integer> pq = new PriorityQueue<>(List.of(33,76,11,32));
        System.out.println(pq);
    }
}
