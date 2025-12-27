public class DischargeStack {
    //Node for stack
    private class Node {
        //Nodes have DischargeRecord
        DischargeRecord data;
        Node next;


        //Node constructor
        public Node(DischargeRecord data) {
            this.data = data;
            this.next = null;
        }
    }

    //Show top
    private Node top;


    //Empty
    public DischargeStack() {
        top = null;
    }

    //New discharged patient to stack(push)
    public void push(DischargeRecord record) {
        Node newNode = new Node(record);

        newNode.next = top;
        //new node is top

        top = newNode;
    }

    public DischargeRecord pop() {
        //Empty
        if (top == null) {
            return null;
        }
        DischargeRecord removedRecord = top.data;
        top = top.next;
        return removedRecord;

    }

    //Peek
    public DischargeRecord peek() {

        //Empty
        if (top == null) {
            return null;
        }
        return top.data;
    }

    //All Patient
    public void printStack() {
        Node current = top;

        while (current != null) {
            System.out.println(current.data);
            current = current.next;
        }
    }
}