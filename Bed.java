package com.binarybrains.HospitalMangement;

public class Bed {

    private int bedAvail;
    private int icuAvail;

    public int getBedAvail() {
        return bedAvail;
    }

    public void setBedAvail(int bedAvail) {
        this.bedAvail = bedAvail;
    }

    public int getIcuAvail() {
        return icuAvail;
    }

    public void setIcuAvail(int icuAvail) {
        this.icuAvail = icuAvail;
    }

    @Override
    public String toString() {
        return "PojoBed{" +
                "bedAvail=" + bedAvail +
                ", icuAvail=" + icuAvail +
                '}';
    }

    public Bed(int bedAvail, int icuAvail) {
        this.bedAvail = bedAvail;
        this.icuAvail = icuAvail;
    }

    public Bed() {

    }
}
