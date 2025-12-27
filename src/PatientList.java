public class PatientList {
    Node head;

    public void addPatient(Patient p) {
        Node newNode = new Node(p);
        if (head == null) {
            head = newNode;
            return;
        }
        Node temp = head;
        while (temp.next != null) {
            temp = temp.next;
        }
        temp.next = newNode;

    }

    public void removePatient(int id) {

        if (head == null) {
            return;
        }
        //case1
        if (head.data.id == id) {
            head = head.next;
            return;
        }
        //case2
        Node temp = head;
        while (temp.next != null) {
            if (temp.next.data.id == id) {
                temp.next = temp.next.next;
                return;
            }
            temp = temp.next;
        }
    }

    public Patient findPatient(int id) {
        if (head == null) {
            return null;
        }
        Node temp = head;
        while (temp.next != null) {
            if (temp.data.id == id) {
                return temp.data;
            }
            temp = temp.next;
        }

        return null;
    }

    public void printList() {
        Node temp = head;
        if (head == null) {
            System.out.println("List is empty");
        }
        while (temp != null) {
            System.out.println(temp.data.id + "");
            temp = temp.next;
        }

        System.out.println();
    }

}






