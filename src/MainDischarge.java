public class MainDischarge {
    public static void main(String args[]){
        DischargeStack stack=new DischargeStack();

        //Add 5 leaved
        stack.push(new DischargeRecord(230444063, System.currentTimeMillis()));
        stack.push(new DischargeRecord(230444020, System.currentTimeMillis()));
        stack.push(new DischargeRecord(230444049, System.currentTimeMillis()));
        stack.push(new DischargeRecord(230444078, System.currentTimeMillis()));
        stack.push(new DischargeRecord(230444031, System.currentTimeMillis()));


        System.out.println("Processing discharged patients");
        System.out.println("-------------------------");

        stack.printStack();
        System.out.println("-------------------------");

        //Pop
        stack.pop();
        stack.pop();

        //Print
        System.out.println("\nRemaining discharge records:");
        System.out.println("-------------------------");
        stack.printStack();

    }
}
 