package com.binarybrains.HospitalMangement;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class Controler {
    static Scanner scInt = new Scanner(System.in);
    static Scanner scStr = new Scanner(System.in);


    public void addDocRecords(Doctor doc, Connection con) {
        try {
            System.out.print("Enter Doctor ID: ");
            doc.setDocId(scStr.nextLine());
            System.out.print("Enter Name: ");
            doc.setDocName(scStr.nextLine());
            System.out.print("Enter Specialization: ");
            doc.setDocSpec(scStr.nextLine());
            System.out.print("Enter Age: ");
            doc.setAge(scInt.nextInt());
            scInt.nextLine();
            System.out.print("Enter Gender: ");
            doc.setGender(scStr.nextLine());
            System.out.print("Enter Experience (Years): ");
            doc.setExp(scInt.nextInt());
            scInt.nextLine();
            System.out.print("Enter Schedule: ");
            doc.setDocSchedule(scStr.nextLine());
            System.out.print("Enter Email ID: ");
            doc.setEmailId(scStr.nextLine());
            System.out.print("Enter Contact Number: ");
            doc.setContact(scStr.nextLine());
            System.out.print("Enter Salary: ");
            doc.setDocSalary(scInt.nextInt());

            String query = "INSERT INTO Doctor (DocID, Name, Specialization, Age, Gender, Experience, Schedule, EmailID, Contact, DocSalary) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setString(1, doc.getDocId());
            ps.setString(2, doc.getDocName());
            ps.setString(3, doc.getDocSpec());
            ps.setInt(4, doc.getAge());
            ps.setString(5, doc.getGender());
            ps.setInt(6, doc.getExp());
            ps.setString(7, doc.getDocSchedule());
            ps.setString(8, doc.getEmailId());
            ps.setString(9, doc.getContact());
            ps.setInt(10, doc.getDocSalary());
            ps.executeUpdate();
            System.out.println("*******Doctor record added successfully!*******\n");
        } catch (SQLException e) {
            System.out.println("Error in adding the doctor record: " + e.getMessage());
        }
    }

    public void addStaffRecords(Staff staff, Connection con) {
        try {
            System.out.println("Enter Total Number of Nurses");
            staff.setNurses(scInt.nextInt());
            scInt.nextLine();
            System.out.println("Enter Name of Nurse: ");
            staff.setNurseName(scStr.nextLine());
            System.out.println("Enter Nurse Department: ");
            staff.setNurseDept(scStr.nextLine());
            System.out.println("Enter Total Cleaners: ");
            staff.setCleaners(scInt.nextInt());

            String query = "INSERT INTO Staff(totalNurses, nurseName, nurseDept, totalCleaners ) VALUES(?, ?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setString(1, String.valueOf(staff.getNurses()));
            ps.setString(2, staff.getNurseName());
            ps.setString(3, staff.getNurseDept());
            ps.setString(4, String.valueOf(staff.getCleaners()));
            ps.executeUpdate();
            System.out.println("*******Staff record added successfully!*******\n");
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }


    }

    public void addBedRecords(Bed bed, Connection con) {
        try {
            System.out.println("Enter total number of beds: ");
            bed.setBedAvail(scInt.nextInt());
            System.out.println("Enter total ICU beds: ");
            bed.setIcuAvail(scInt.nextInt());
            String query = "INSERT INTO Staff(Beds_Available, ICU_Available) VALUES(?, ?)";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setInt(1, bed.getBedAvail());
            ps.setInt(2, bed.getIcuAvail());
            ps.executeUpdate();
            System.out.println("*******Bed record added successfully!*******\n");
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public void addPatientRecords(Patient pat, Connection con) {
        try {
            System.out.print("Enter Patient ID: ");
            pat.setPatientID(scStr.nextLine());
            System.out.print("Enter Name: ");
            pat.setPatientName(scStr.nextLine());
            System.out.print("Enter Age: ");
            pat.setPatientAge(scInt.nextInt());
            scInt.nextLine();
            System.out.print("Enter Gender: ");
            pat.setPatientGender(scStr.nextLine());
            System.out.print("Enter Past Surgeries: ");
            pat.setPastSurgeries(scStr.nextLine());
            System.out.print("Enter Current Medication: ");
            pat.setCurrentMedication(scStr.nextLine());
            System.out.print("Enter Admission Date (YYYY/MM/DD): ");
            pat.setAdmissionDate(scStr.nextLine());
            System.out.print("Enter Discharge Date (YYYY/MM/DD): ");
            pat.setDischargeDate(scStr.nextLine());
            System.out.print("Enter Ward Number: ");
            pat.setWardNo(scInt.nextInt());
            scInt.nextLine();
            System.out.print("Enter Doctor Assigned: ");
            pat.setDocAssigned(scStr.nextLine());
            String query = "INSERT INTO Patient (PatientID, Name, Age, Gender, PastSurgeries, CurrentMedication, AdmissionDate, DischargeDate, WardNo, DocAssigned) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setString(1, pat.getPatientID());
            ps.setString(2, pat.getPatientName());
            ps.setInt(3, pat.getPatientAge());
            ps.setString(4, pat.getPatientGender());
            ps.setString(5, pat.getPastSurgeries());
            ps.setString(6, pat.getCurrentMedication());
            ps.setString(7, pat.getAdmissionDate());
            ps.setString(8, pat.getDischargeDate());
            ps.setInt(9, pat.getWardNo());
            ps.setString(10, pat.getDocAssigned());

            ps.executeUpdate();
            System.out.println("*******Patient record added successfully!*******\n");
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public void addAppointmentRecords(Appointments appoint, Connection con) {
        try {
            System.out.print("Enter Appointment ID: ");
            appoint.setAppointmentID(scStr.nextLine());
            System.out.print("Enter Patient Name: ");
            appoint.setPatientName(scStr.nextLine());
            System.out.print("Enter Doctor ID: ");
            appoint.setDocID(scStr.nextLine());
            System.out.print("Enter Doctor Name: ");
            appoint.setDocName(scStr.nextLine());
            System.out.print("Enter Symptoms: ");
            appoint.setSymptoms(scStr.nextLine());
            System.out.print("Enter Doctor Fee: ");
            appoint.setDocFee(scInt.nextInt());
            scInt.nextLine();

            String query = "INSERT INTO Appointments (AppointmentID, PatientName, DocID, DocName, Symptoms, DocFee) VALUES (?, ?, ?, ?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setString(1, appoint.getAppointmentID());
            ps.setString(2, appoint.getPatientName());
            ps.setString(3, appoint.getDocID());
            ps.setString(4, appoint.getDocName());
            ps.setString(5, appoint.getSymptoms());
            ps.setInt(6, appoint.getDocFee());

            ps.executeUpdate();
            System.out.println("*******Appointment record added successfully!*******\n");
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void addBillRecords(Bills bill, Connection con) {
        try {
            System.out.print("Enter Bill ID: ");
            bill.setBillID(scStr.nextLine());
            System.out.print("Enter Patient ID: ");
            bill.setPatientID(scStr.nextLine());
            System.out.print("Enter Tests Conducted: ");
            bill.setTests(scStr.nextLine());
            System.out.print("Enter Surgery Details: ");
            bill.setSurgery(scStr.nextLine());
            System.out.print("Enter Total Charges: ");
            bill.setTotalCharges(scInt.nextInt());
            scInt.nextLine();
            System.out.print("Enter Payment Status: ");
            bill.setPayStatus(scStr.nextLine());
            System.out.print("Enter Payment Date (YYYY-MM-DD): ");
            bill.setPayDate(scStr.nextLine());
            System.out.print("Enter Payment Method: ");
            bill.setPayMethod(scStr.nextLine());

            String query = "INSERT INTO Bills (BillID, PatientID, Tests, Surgery, TotalCharges, PayStatus, PayDate, PayMethod) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setString(1, bill.getBillID());
            ps.setString(2, bill.getPatientID());
            ps.setString(3, bill.getTests());
            ps.setString(4, bill.getSurgery());
            ps.setInt(5, bill.getTotalCharges());
            ps.setString(6, bill.getPayStatus());
            ps.setString(7, bill.getPayDate());
            ps.setString(8, bill.getPayMethod());

            ps.executeUpdate();
            System.out.println("*******Bill record added successfully!*******");
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public void printDocRecords(Connection con) {
        try {
            String query = "SELECT * FROM Doctor";
            PreparedStatement ps = con.prepareStatement(query);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                System.out.println("____________________________________________");
                System.out.println("DocID: " + rs.getString("DocID"));
                System.out.println("Name: " + rs.getString("Name"));
                System.out.println("Specialization: " + rs.getString("Specialization"));
                System.out.println("Age: " + rs.getInt("Age"));
                System.out.println("Gender: " + rs.getString("Gender"));
                System.out.println("Experience: " + rs.getInt("Experience"));
                System.out.println("Schedule: " + rs.getString("Schedule"));
                System.out.println("EmailID: " + rs.getString("EmailID"));
                System.out.println("Contact: " + rs.getString("Contact"));
                System.out.println("Salary: " + rs.getInt("DocSalary"));
                System.out.println("------------------------------------------");
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void printStaffRecords(Connection con) {
        try {
            String query = "SELECT * FROM Staff";
            PreparedStatement ps = con.prepareStatement(query);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                System.out.println("____________________________________________");
                System.out.println("Total Nurses: " + rs.getString("totalnurses"));
                System.out.println("Nurse Name: " + rs.getString("nursename"));
                System.out.println("Nurse Department: " + rs.getString("nursedept"));
                System.out.println("Total Cleaners: " + rs.getString("totalcleaners"));
                System.out.println("--------------------------------------------");
            }

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public void printBedRecords(Connection con) {
        try {
            String query = "SELECT * FROM beds";
            PreparedStatement ps = con.prepareStatement(query);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                System.out.println("____________________________________________");
                System.out.println("Total Beds Available: " + rs.getString("beds_available"));
                System.out.println("Total ICU Available: " + rs.getString("icu_available"));

            }

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public void printPatientRecords(Connection con) {
        try {
            String query = "SELECT * FROM Patient";
            PreparedStatement ps = con.prepareStatement(query);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                System.out.println("____________________________________________");
                System.out.println("Patient ID: " + rs.getString("PatientID"));
                System.out.println("Name: " + rs.getString("Name"));
                System.out.println("Age: " + rs.getInt("Age"));
                System.out.println("Gender: " + rs.getString("Gender"));
                System.out.println("Past Surgeries: " + rs.getString("PastSurgeries"));
                System.out.println("Current Medication: " + rs.getString("CurrentMedication"));
                System.out.println("Admission Date: " + rs.getString("AdmissionDate"));
                System.out.println("Discharge Date: " + rs.getString("DischargeDate"));
                System.out.println("Ward No: " + rs.getInt("WardNo"));
                System.out.println("Doctor Assigned: " + rs.getString("DocAssigned"));
                System.out.println("------------------------------------------");
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);

        }

    }

    public void printAppointmentRecords(Connection con) {
        try {
            String query = "SELECT * FROM Appointments";
            PreparedStatement ps = con.prepareStatement(query);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                System.out.println("____________________________________________");
                System.out.println("Appointment ID: " + rs.getString("AppointmentID"));
                System.out.println("Patient Name: " + rs.getString("PatientName"));
                System.out.println("Doctor ID: " + rs.getString("DocID"));
                System.out.println("Doctor Name: " + rs.getString("DocName"));
                System.out.println("Symptoms: " + rs.getString("Symptoms"));
                System.out.println("Doctor Fee: " + rs.getInt("DocFee"));
                System.out.println("------------------------------------------");
            }
        } catch (SQLException e) {
            System.out.println("Error fetching appointment records: " + e.getMessage());
        }
    }

    public void printBillRecords(Connection con) {
        try {
            String query = "SELECT * FROM Bills";
            PreparedStatement ps = con.prepareStatement(query);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                System.out.println("____________________________________________");
                System.out.println("Bill ID: " + rs.getString("BillID"));
                System.out.println("Patient ID: " + rs.getString("PatientID"));
                System.out.println("Tests: " + rs.getString("Tests"));
                System.out.println("Surgery: " + rs.getString("Surgery"));
                System.out.println("Total Charges: " + rs.getInt("TotalCharges"));
                System.out.println("Payment Status: " + rs.getString("PayStatus"));
                System.out.println("Payment Date: " + rs.getString("PayDate"));
                System.out.println("Payment Method: " + rs.getString("PayMethod"));
                System.out.println("------------------------------------------");
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

    }

    public void searchDocId(Connection con) {
        try {
            System.out.print("Enter Doctor ID to search: ");
            String docId = scStr.nextLine();
            String query = "SELECT * FROM Doctor WHERE DocID = ?";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setString(1, docId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                System.out.println("row" + rs.getString(1) + "|" + rs.getString(2) + "|" + rs.getString(3) + "|" + rs.getString(4) + "|" + rs.getString(5) + "|" + rs.getString(6) + "|" + rs.getString(7) + "|" + rs.getString(8) + "|" + rs.getString(9) + "|" + rs.getString(10));
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void searchPatientId(Connection con) {
        try {
            System.out.print("Enter Patient ID to search: ");
            String patientId = scStr.nextLine();
            String query = "SELECT * FROM Patient WHERE PatientID = ?";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setString(1, patientId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                System.out.println("row" + rs.getString(1) + "|" + rs.getString(2) + "|" + rs.getInt(3) + "|" + rs.getString(4) + "|" + rs.getString(5) + "|" + rs.getString(6) + "|" + rs.getString(7) + "|" + rs.getString(8) + "|" + rs.getInt(9) + "|" + rs.getString(10));
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void searchAppointmentId(Connection con) {
        try {
            System.out.print("Enter Appointment ID to search: ");
            String appointmentId = scStr.nextLine();
            String query = "SELECT * FROM Appointments WHERE AppointmentID = ?";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setString(1, appointmentId);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                System.out.println("row" + rs.getString(1) + "|" + rs.getString(2) + "|" + rs.getString(3) + "|" + rs.getString(4) + "|" + rs.getString(5) + "|" + rs.getInt(6));
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);

        }
    }

    public void searchBillsId(Connection con) {
        try {
            System.out.print("Enter Bill ID to search: ");
            String billId = scStr.nextLine();
            String query = "SELECT * FROM Bills WHERE BillID = ?";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setString(1, billId);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                System.out.println("Bill ID: " + rs.getString("BillID"));
                System.out.println("Patient ID: " + rs.getString("PatientID"));
                System.out.println("Tests: " + rs.getString("Tests"));
                System.out.println("Surgery: " + rs.getString("Surgery"));
                System.out.println("Total Charges: " + rs.getInt("TotalCharges"));
                System.out.println("Payment Status: " + rs.getString("PayStatus"));
                System.out.println("Payment Date: " + rs.getString("PayDate"));
                System.out.println("Payment Method: " + rs.getString("PayMethod"));
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }


    public void updateDocSalary(Connection con) {
        try {
            System.out.print("Enter Doc ID to update salary: ");
            String docId = scStr.nextLine();
            System.out.print("Enter the new Salary: ");
            int salary = scInt.nextInt();
            String query = "UPDATE Doctor SET DocSalary = ? WHERE DocID = ?";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setInt(1, salary);
            ps.setString(2, docId);
            ps.executeUpdate();
            System.out.println("Doctor's salary updated successfully.");
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void updatePatientDischarge(Connection con) {
        try {
            System.out.print("Enter Patient ID to update discharge date: ");
            String patientId = scStr.nextLine();
            System.out.print("Enter new Discharge Date (YYYY-MM-DD): ");
            String dischargeDate = scStr.nextLine();
            String query = "UPDATE Patient SET DischargeDate = ? WHERE PatientID = ?";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setString(1, dischargeDate);
            ps.setString(2, patientId);
            ps.executeUpdate();
            System.out.println("Patient's discharge date updated successfully.");
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }


    public void updateBillsStatus(Connection con) {
        try {
            System.out.print("Enter Bill ID to update status: ");
            String billId = scStr.nextLine();
            System.out.print("Enter new Payment Status: ");
            String payStatus = scStr.nextLine();
            String query = "UPDATE Bills set PayStatus = ? where BillID = ?";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setString(1, payStatus);
            ps.setString(2, billId);
            ps.executeUpdate();
            System.out.println("Bill's payment status updated successfully.");
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void updateDocSchedule(Connection con) {
        try {
            System.out.print("Enter Doctor ID to update schedule: ");
            String docId = scStr.nextLine();
            System.out.print("Enter new Schedule: ");
            String schedule = scStr.nextLine();
            String query = "UPDATE Doctor SET Schedule = ? WHERE DocID = ?";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setString(1, schedule);
            ps.setString(2, docId);
            ps.executeUpdate();
            System.out.println("Doctor's schedule updated successfully.");
        } catch (SQLException e) {
             throw new RuntimeException(e);
        }
    }

    public void renameDocRecords(Connection con)
    {
        try {
            System.out.print("Enter current Doctor table column name to rename: ");
            String oldColumnName = scStr.nextLine();
            System.out.print("Enter new Doctor table column name: ");
            String newColumnName = scStr.nextLine();

            String query = "ALTER TABLE Doctor RENAME COLUMN " + oldColumnName + " TO " + newColumnName;
            PreparedStatement ps = con.prepareStatement(query);
            ps.executeUpdate();
            System.out.println("Doctor column renamed successfully.");
        } catch (SQLException e) {
             throw new RuntimeException(e);
        }
    }

    public void renameStaffRecords(Connection con) {
        try {
            System.out.print("Enter current Staff table column name to rename: ");
            String oldColumnName = scStr.nextLine();
            System.out.print("Enter new Staff table column name: ");
            String newColumnName = scStr.nextLine();

            String query = "ALTER TABLE Staff RENAME COLUMN " + oldColumnName + " TO " + newColumnName;
            PreparedStatement ps = con.prepareStatement(query);
            ps.executeUpdate();
            System.out.println("Staff column renamed successfully.");
        } catch (SQLException e) {
             throw new RuntimeException(e);
        }
    }

    public void renamePatientRecords(Connection con) {
        try {
            System.out.print("Enter current Patient table column name to rename: ");
            String oldColumnName = scStr.nextLine();
            System.out.print("Enter new Patient table column name: ");
            String newColumnName = scStr.nextLine();

            String query = "ALTER TABLE Patient RENAME COLUMN " + oldColumnName + " TO " + newColumnName;
            PreparedStatement ps = con.prepareStatement(query);
            ps.executeUpdate();
            System.out.println("Patient column renamed successfully.");
        } catch (SQLException e) {
             throw new RuntimeException(e);
        }
    }

    public void renameAppointmentRecords(Connection con) {
        try {
            System.out.print("Enter current Appointments column name to rename: ");
            String oldColumnName = scStr.nextLine();
            System.out.print("Enter new Appointments column name: ");
            String newColumnName = scStr.nextLine();

            String query = "ALTER TABLE Appointments RENAME COLUMN " + oldColumnName + " TO " + newColumnName;
            PreparedStatement ps = con.prepareStatement(query);
            ps.executeUpdate();
            System.out.println("Appointments column renamed successfully.");
        } catch (SQLException e) {
             throw new RuntimeException(e);
        }
    }

    public void renameBillRecords(Connection con) {
        try {
            System.out.print("Enter current Bills column name to rename: ");
            String oldColumnName = scStr.nextLine();
            System.out.print("Enter new Bills column name: ");
            String newColumnName = scStr.nextLine();

            String query = "ALTER TABLE Bills RENAME COLUMN " + oldColumnName + " TO " + newColumnName;
            PreparedStatement ps = con.prepareStatement(query);
            ps.executeUpdate();
            System.out.println("Bills column renamed successfully.");
        } catch (SQLException e) {
             throw new RuntimeException(e);
        }
    }
}