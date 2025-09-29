import java.util.LinkedList;

// first in first out

public class Queuey {
    LinkedList queue;

    public Queuey(){
        queue = new LinkedList();
    }


    // if the linked list is empty our queue is then empty
    public boolean isEmpty() {
        return queue.isEmpty();
    }


    // Size of the queue
    public int size(){
        return queue.size();
    }


    //enqueing an item
    public void enqueue(int n){
        queue.addLast(n);
    }

    public int dequeue(){
        return (int) queue.remove(0);
    }

    public int peek(){
        return (int) queue.get(0);
    }



    public static void main(String[] args) {
        Queuey q = new Queuey();

        q.enqueue(5);
        q.enqueue(4);;
        q.enqueue(44);
        System.out.println(q.peek());
        System.out.println(" first out " + q.dequeue());
        System.out.println("Second out" + q.dequeue());
        System.out.println("Third out" + q.dequeue());

    }
}
