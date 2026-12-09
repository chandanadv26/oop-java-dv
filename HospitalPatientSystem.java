

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

class PatientRecord<T1, T2> {
    private T1 patientID;
    private T2 doctorAssigned;

    public void addRecord(T1 patientID, T2 doctorAssigned) {
        this.patientID = patientID;
        this.doctorAssigned = doctorAssigned;
    }

    public void displayRecord() {
        System.out.println("Patient ID: " + patientID + " | Doctor Assigned: " + doctorAssigned);
    }
}

public class HospitalPatientSystem {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PatientRecord<String, String> record1 = new PatientRecord<>();
        System.out.println("Enter Alphanumeric Patient ID:");
        String alphaId = br.readLine();
        System.out.println("Enter Doctor Name:");
        String doc1 = br.readLine();
        record1.addRecord(alphaId, doc1);

        PatientRecord<String, String> record2 = new PatientRecord<>();
        System.out.println("\nEnter Numeric Patient ID:");
        String numId = br.readLine();
        System.out.println("Enter Doctor Name:");
        String doc2 = br.readLine();
        record2.addRecord(numId, doc2);

        System.out.println("\n--- Hospital Patient Records ---");
        record1.displayRecord();
        record2.displayRecord();
    }
}

