package com.binarybrains.HospitalMangement;

public class Doctor {
    private String docId;
    private String docName;
    private String docSpec;
    private int age;
    private String gender;
    private int exp;
    private String docSchedule;
    private String emailId;
    private String contact;
    private int docSalary;

    public String getDocId() {
        return docId;
    }

    public void setDocId(String docId) {
        this.docId = docId;
    }

    public String getDocName() {
        return docName;
    }

    public void setDocName(String docName) {
        this.docName = docName;
    }

    public String getDocSpec() {
        return docSpec;
    }

    public void setDocSpec(String docSpec) {
        this.docSpec = docSpec;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public int getExp() {
        return exp;
    }

    public void setExp(int exp) {
        this.exp = exp;
    }

    public String getDocSchedule() {
        return docSchedule;
    }

    public void setDocSchedule(String docSchedule) {
        this.docSchedule = docSchedule;
    }

    public String getEmailId() {
        return emailId;
    }

    public void setEmailId(String emailId) {
        this.emailId = emailId;
    }

    public String getContact() {
        return contact;
    }

    public void setContact(String contact) {
        this.contact = contact;
    }

    public int getDocSalary() {
        return docSalary;
    }

    public void setDocSalary(int docSalary) {
        this.docSalary = docSalary;
    }

    @Override
    public String toString() {
        return "doctor{" +
                "docId='" + docId + '\'' +
                ", docName='" + docName + '\'' +
                ", docSpec='" + docSpec + '\'' +
                ", age=" + age +
                ", gender='" + gender + '\'' +
                ", exp=" + exp +
                ", docSchedule='" + docSchedule + '\'' +
                ", emailId='" + emailId + '\'' +
                ", contact='" + contact + '\'' +
                ", docSalary=" + docSalary +
                '}';
    }

    public Doctor(String docId, String docName, String docSpec, int age, String gender, int exp, String docSchedule, String emailId, String contact, int docSalary) {
        this.docId = docId;
        this.docName = docName;
        this.docSpec = docSpec;
        this.age = age;
        this.gender = gender;
        this.exp = exp;
        this.docSchedule = docSchedule;
        this.emailId = emailId;
        this.contact = contact;
        this.docSalary = docSalary;
    }

    public Doctor() {

    }

}






