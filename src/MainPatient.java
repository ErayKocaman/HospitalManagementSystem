import TreatmentRequest.TreatmentRequest;

public class MainPatient {
    public static void main(String args[]){
        PatientList line=new PatientList();
        line.addPatient(new Patient(23456,"ılgın",2,20));
        line.addPatient(new Patient(23442,"eray",3,21));
        line.addPatient(new Patient(28456,"cansu",6,27));
        line.addPatient(new Patient(34567,"yusuf",5,26));
        line.addPatient(new Patient(34568,"mehmet",4,20));
        System.out.println("List");
        System.out.println("----------------------------");

        line.printList();
        line.removePatient(34567);

        //print the last version
        System.out.println("Updated List");
        System.out.println("----------------------------");
        line.printList();
        System.out.println("----------------------------");
        System.out.println(line.findPatient(23456));





    }


}
 