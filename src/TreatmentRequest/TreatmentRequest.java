package TreatmentRequest;
/*This class tracks a patient's treatment process.
 It doesn't perform any operations.It only stores data.*/

public class TreatmentRequest {
    //Stores the patient ID and the arrival time.
    public int patientId;
    private long arrivalTime;
    public boolean priority;


    public TreatmentRequest(int patientId,boolean priority){
        this.patientId=patientId;
        this.arrivalTime=System.currentTimeMillis();
        this.priority=priority;

    }
    //Returns the patient ID.
    public int getPatientId() {
        return patientId;
    }
    //Returns the arrival time.
    public long getArrivalTime() {
        return arrivalTime;

    }
    //Used to print the object in a readable format on the console.
    @Override
    public String toString(){
        return "Patient ID:" + patientId + " , Arrival Time:" + arrivalTime;
    }
}
