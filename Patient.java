package com.binarybrains.HospitalMangement;

public class Patient {

    private String patientID;
    private String patientName;
    private int patientAge;
    private String patientGender;
    private String pastSurgeries;
    private String currentMedication;
    private String admissionDate;
    private String dischargeDate;
    private int wardNo;
    private String docAssigned;

    public String getPatientID() {
        return patientID;
    }

    public void setPatientID(String patientID) {
        this.patientID = patientID;
    }

    public String getPatientName() {
        return patientName;
    }

    public void setPatientName(String patientName) {
        this.patientName = patientName;
    }

    public int getPatientAge() {
        return patientAge;
    }

    public void setPatientAge(int patientAge) {
        this.patientAge = patientAge;
    }

    public String getPatientGender() {
        return patientGender;
    }

    public void setPatientGender(String patientGender) {
        this.patientGender = patientGender;
    }

    public String getPastSurgeries() {
        return pastSurgeries;
    }

    public void setPastSurgeries(String pastSurgeries) {
        this.pastSurgeries = pastSurgeries;
    }

    public String getCurrentMedication() {
        return currentMedication;
    }

    public void setCurrentMedication(String currentMedication) {
        this.currentMedication = currentMedication;
    }

    public String getAdmissionDate() {
        return admissionDate;
    }

    public void setAdmissionDate(String admissionDate) {
        this.admissionDate = admissionDate;
    }

    public String getDischargeDate() {
        return dischargeDate;
    }

    public void setDischargeDate(String dischargeDate) {
        this.dischargeDate = dischargeDate;
    }

    public int getWardNo() {
        return wardNo;
    }

    public void setWardNo(int wardNo) {
        this.wardNo = wardNo;
    }

    public String getDocAssigned() {
        return docAssigned;
    }

    public void setDocAssigned(String docAssigned) {
        this.docAssigned = docAssigned;
    }

    @Override
    public String toString() {
        return "patient{" +
                "patientID='" + patientID + '\'' +
                ", patientName='" + patientName + '\'' +
                ", patientAge=" + patientAge +
                ", patientGender='" + patientGender + '\'' +
                ", pastSurgeries='" + pastSurgeries + '\'' +
                ", currentMedication='" + currentMedication + '\'' +
                ", admissionDate='" + admissionDate + '\'' +
                ", dischargeDate='" + dischargeDate + '\'' +
                ", wardNo=" + wardNo +
                ", docAssigned='" + docAssigned + '\'' +
                '}';
    }

    public Patient(String patientID, String patientName, int patientAge, String patientGender, String pastSurgeries, String currentMedication, String admissionDate, String dischargeDate, int wardNo, String docAssigned) {
        this.patientID = patientID;
        this.patientName = patientName;
        this.patientAge = patientAge;
        this.patientGender = patientGender;
        this.pastSurgeries = pastSurgeries;
        this.currentMedication = currentMedication;
        this.admissionDate = admissionDate;
        this.dischargeDate = dischargeDate;
        this.wardNo = wardNo;
        this.docAssigned = docAssigned;
    }

    public Patient() {

    }

}
