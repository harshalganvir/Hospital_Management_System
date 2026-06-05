package com.binarybrains.HospitalMangement;

public class Staff {
    private int tNurses;
    private String nurseName;
    private String nurseDept;
    private int tCleaners;


    public int getNurses() {
        return tNurses;
    }

    public void setNurses(int tNurses) {
        this.tNurses = tNurses;
    }


    public int getCleaners() {
        return tCleaners;
    }

    public void setCleaners(int tCleaners) {
        this.tCleaners = tCleaners;
    }

    public String getNurseDept() {
        return nurseDept;
    }

    public void setNurseDept(String nurseDept) {
        this.nurseDept = nurseDept;
    }

    public String getNurseName() {
        return nurseName;
    }

    public void setNurseName(String nurseName) {
        this.nurseName = nurseName;
    }

    @Override
    public String toString() {
        return "staff{" +
                "tNurses=" + tNurses +
                ", nurseName='" + nurseName + '\'' +
                ", nurseDept='" + nurseDept + '\'' +
                ", tCleaners=" + tCleaners +
                '}';
    }

    public Staff(int tNurses, String nurseName, String nurseDept, int tCleaners) {
        this.tNurses = tNurses;
        this.nurseName = nurseName;
        this.nurseDept = nurseDept;
        this.tCleaners = tCleaners;
    }

    public Staff() {

    }
}
