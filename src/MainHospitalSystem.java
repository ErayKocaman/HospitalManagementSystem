public class MainHospitalSystem {
    public static void main(String[] args) {
        HospitalSystem line4 = new HospitalSystem();


        //Adding patients
        line4.addPatient(new Patient(1,"Eray",5,21));
        line4.addPatient(new Patient(2,"Buse",2,22));
        line4.addPatient(new Patient(3,"Mehmet",1,20));
        line4.addPatient(new Patient(4,"Birce",4,20));
        line4.addPatient(new Patient(5,"Mustafa",6,22));
        line4.addPatient(new Patient(6,"Nil",9,21));
        line4.addPatient(new Patient(7,"Mustafa",4,21));
        line4.addPatient(new Patient(8,"Arda",3,21));
        line4.addPatient(new Patient(9,"Çağatay",8,21));
        line4.addPatient(new Patient(10,"Sıla",7,21));


        //Adding normal
        line4.addTreatmentRequest(2,false);
        line4.addTreatmentRequest(4,false);
        line4.addTreatmentRequest(7,false);
        line4.addTreatmentRequest(9,false);
        line4.addTreatmentRequest(10,false);


        //Adding priority
        line4.addTreatmentRequest(1,true);
        line4.addTreatmentRequest(6,true);
        line4.addTreatmentRequest(3,true);


        //Adding discharge
        line4.addDischargeRecord(5);
        line4.addDischargeRecord(8);


        //Process treatment
        line4.processTreatmentRequest();
        line4.processTreatmentRequest();


        //Sorting by severity
        line4.sortPatientsBySeverityDesc();


        //Print final state
        line4.printSystemState();
    }
}
