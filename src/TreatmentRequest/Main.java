package TreatmentRequest;

public class Main {
    public static void main(String args[]){
        TreatmentQueue Tqueue = new TreatmentQueue();

        // Add
        Tqueue.enqueue(new TreatmentRequest(1,true));
        Tqueue.enqueue(new TreatmentRequest(2,false));
        Tqueue.enqueue(new TreatmentRequest(3,true));
        Tqueue.enqueue(new TreatmentRequest(4,true));
        Tqueue.enqueue(new TreatmentRequest(5,false));
        Tqueue.enqueue(new TreatmentRequest(6,false));
        Tqueue.enqueue(new TreatmentRequest(7,true));
        Tqueue.enqueue(new TreatmentRequest(8,false));

        // Print
        Tqueue.printQueue();
        System.out.println("----------------------------");

        // Delete
        Tqueue.dequeue();
        Tqueue.dequeue();
        Tqueue.dequeue();


        // Print queue size
        System.out.println("Queue size: " + Tqueue.size());

        //  Print
        System.out.println("Remaining treatment requests:");
        Tqueue.printQueue();


    }
}
