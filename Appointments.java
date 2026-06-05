package com.binarybrains.HospitalMangement;

public class Appointments {

    private String appointmentID;
    private String patientName;
    private String docID;
    private String docName;
    private String symptoms;
    private int docFee;

    public String getAppointmentID() {
        return appointmentID;
    }

    public void setAppointmentID(String appointmentID) {
        this.appointmentID = appointmentID;
    }

    public String getPatientName() {
        return patientName;
    }

    public void setPatientName(String patientName) {
        this.patientName = patientName;
    }

    public String getDocID() {
        return docID;
    }

    public void setDocID(String docID) {
        this.docID = docID;
    }

    public String getDocName() {
        return docName;
    }

    public void setDocName(String docName) {
        this.docName = docName;
    }

    public String getSymptoms() {
        return symptoms;
    }

    public void setSymptoms(String symptoms) {
        this.symptoms = symptoms;
    }

    public int getDocFee() {
        return docFee;
    }

    public void setDocFee(int docFee) {
        this.docFee = docFee;
    }

    @Override
    public String toString() {
        return "appointments{" +
                "appointmentID='" + appointmentID + '\'' +
                ", patientName='" + patientName + '\'' +
                ", docID='" + docID + '\'' +
                ", docName='" + docName + '\'' +
                ", symptoms='" + symptoms + '\'' +
                ", docFee=" + docFee +
                '}';
    }

    public Appointments(String appointmentID, String patientName, String docID, String docName, String symptoms, int docFee) {
        this.appointmentID = appointmentID;
        this.patientName = patientName;
        this.docID = docID;
        this.docName = docName;
        this.symptoms = symptoms;
        this.docFee = docFee;
    }

    public Appointments()
    {

    }
}
