package com.binarybrains.HospitalMangement;

public class Bills {
    private String billID;
    private String patientID;
    private String tests;
    private String surgery;
    private int totalCharges;
    private String payStatus;
    private String payDate;
    private String payMethod;

    public String getBillID() {
        return billID;
    }

    public void setBillID(String billID) {
        this.billID = billID;
    }

    public String getPatientID() {
        return patientID;
    }

    public void setPatientID(String patientID) {
        this.patientID = patientID;
    }

    public String getTests() {
        return tests;
    }

    public void setTests(String tests) {
        this.tests = tests;
    }

    public String getSurgery() {
        return surgery;
    }

    public void setSurgery(String surgery) {
        this.surgery = surgery;
    }

    public int getTotalCharges() {
        return totalCharges;
    }

    public void setTotalCharges(int totalCharges) {
        this.totalCharges = totalCharges;
    }

    public String getPayStatus() {
        return payStatus;
    }

    public void setPayStatus(String payStatus) {
        this.payStatus = payStatus;
    }

    public String getPayDate() {
        return payDate;
    }

    public void setPayDate(String payDate) {
        this.payDate = payDate;
    }

    public String getPayMethod() {
        return payMethod;
    }

    public void setPayMethod(String payMethod) {
        this.payMethod = payMethod;
    }

    @Override
    public String toString() {
        return "bills{" +
                "billID='" + billID + '\'' +
                ", patientID='" + patientID + '\'' +
                ", tests='" + tests + '\'' +
                ", surgery='" + surgery + '\'' +
                ", totalCharges=" + totalCharges +
                ", payStatus='" + payStatus + '\'' +
                ", payDate='" + payDate + '\'' +
                ", payMethod='" + payMethod + '\'' +
                '}';
    }

    public Bills(String billID, String patientID, String tests, String surgery, int totalCharges, String payStatus, String payDate, String payMethod) {
        this.billID = billID;
        this.patientID = patientID;
        this.tests = tests;
        this.surgery = surgery;
        this.totalCharges = totalCharges;
        this.payStatus = payStatus;
        this.payDate = payDate;
        this.payMethod = payMethod;
    }

    public Bills()
    {

    }
}
