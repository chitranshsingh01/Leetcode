import java.util.*;
public class priorityQueue{
    public static void main(String[] args) {

        PriorityQueue<Integer> pq=new PriorityQueue<>();

        pq.add(10);
        pq.add(20);
        pq.add(90);
        pq.add(-80);
        pq.peek();
        pq.remove();
        System.out.println(pq.peek());
    }
}