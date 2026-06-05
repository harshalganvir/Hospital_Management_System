package com.binarybrains.HospitalMangement;


import java.sql.*;
import java.util.Scanner;

import static java.lang.System.exit;

public class Service {


    public static void main(String[] args) {
        String dbUrl = "jdbc:postgresql://localhost:5432/HospitalDatabase";
        String username;
        String password;
        Connection con = null;
        Scanner scan = new Scanner(System.in);

        try {
            System.out.println("Enter username");
            username= scan.nextLine();
            System.out.println("Enter password");
            password= scan.nextLine();
            con = DriverManager.getConnection(dbUrl, username, password);
        } catch (SQLException e) {

            System.out.println("Invalid credentials");

        }

        if (con != null) {
            System.out.println("_________Login Successful_______");
            System.out.println("_____@Connection Established!_____");
        }
        try {

            assert con != null;
            Statement st = con.createStatement();
            boolean flag = true;
            flag = st.execute("CREATE TABLE Doctor(DocID VARCHAR(30),Name VARCHAR(30),Specialization VARCHAR(30),Age INTEGER,Gender VARCHAR(20),Experience INTEGER,Schedule VARCHAR(30),EmailID VARCHAR(50),Contact VARCHAR(30),DocSalary INTEGER,PRIMARY KEY(DocID))");
            //System.out.println("flag " + flag);

            if(!flag)
            {
                System.out.println("******TABLE IS CREATED******");
            }
        } catch (SQLException e) {
           // throw new RuntimeException(e);
            System.out.println("Table is Already created");
        }

        try{
            Statement st = con.createStatement();
            boolean flag = true;
            flag = st.execute("CREATE TABLE Staff(TotalNurses INTEGER,NurseName VARCHAR(30),NurseDept VARCHAR(30),TotalCleaners INTEGER)");
            // System.out.println("flag " + flag);
            if(!flag)
            {
                System.out.println("******TABLE IS CREATED******");
            }

        } catch (SQLException e) {
           // throw new RuntimeException(e);
            System.out.println("Table is Already created");
        }

        try{
            Statement st = con.createStatement();
            boolean flag = true;
            flag= st.execute("CREATE TABLE Patient(PatientID VARCHAR(30),Name VARCHAR(50),Age INTEGER,Gender VARCHAR(30), Past_Surgeries VARCHAR(50), Current_Medication VARCHAR(50), AdmissionDate VARCHAR(30), DischargeDate VARCHAR(30), WardNo INTEGER, Doctor_Assigned VARCHAR(50), PRIMARY KEY(PatientID) )");
            if(!flag)
            {
                System.out.println("******TABLE IS CREATED******");
            }

        } catch (SQLException e) {
           // throw new RuntimeException(e);
            System.out.println("Table is Already created");
        }

        try{
            Statement st = con.createStatement();
            boolean flag = true;
            flag = st.execute("CREATE TABLE Appointments(AppointmentID VARCHAR(30), PatientName VARCHAR(50), DoctorID VARCHAR(30), DoctorName VARCHAR(50), Symptoms VARCHAR(50), DoctorFee INTEGER, PRIMARY KEY(AppointmentID))");
             if(!flag)
            {
                System.out.println("******TABLE IS CREATED******");
            }

        } catch (SQLException e) {
           // throw new RuntimeException(e);
            System.out.println("Table is Already created");
        }

        try{
            Statement st = con.createStatement();
            boolean flag = true;

            flag = st.execute("CREATE TABLE Beds(Beds_Available INTEGER, ICU_Available INTEGER)");
            if(!flag)
            {
                System.out.println("******TABLE IS CREATED******");
            }

        } catch (SQLException e) {
            //throw new RuntimeException(e);
            System.out.println("Table is Already created");
        }

        try{
            Statement st = con.createStatement();
            boolean flag = true;

            flag = st.execute("CREATE TABLE Bills(BillID VARCHAR(30), PatientID VARCHAR(30), Tests VARCHAR(50), Surgery VARCHAR(50), TotalCharges INTEGER, PayStatus VARCHAR(30), PayMethod VARCHAR(30), PayDate VARCHAR(20), PRIMARY KEY(BillID))");

            if(!flag)
            {
                System.out.println("******TABLE IS CREATED******");
            }

        } catch (SQLException e) {
            //throw new RuntimeException(e);
            System.out.println("Table is Already created");
        }

        Controler controler = new Controler();
        boolean flag = true;
        Scanner scInt = new Scanner(System.in);
        while(flag)
        {
            Doctor doc = new Doctor();
            Patient pat = new Patient();
            Bills bill = new Bills();
            Staff staff = new Staff();
            Bed bed = new Bed();
            Appointments appoint = new Appointments();

            System.out.println("_____________________________________________________");
            System.out.println("------------ WELCOME TO HOSPITAL DATABASE -----------");
            System.out.println("-----------------------------------------------------");

            int input;
            System.out.println("______________________________");
            System.out.println("******************************");
            System.out.println("1. ADD Records");
            System.out.println("2. PRINT DataBase ");
            System.out.println("3. SEARCH Records");
            System.out.println("4. UPDATE Column Name");
            System.out.println("5. RENAME Records");
            System.out.println("6. EXIT ");
            System.out.println("******************************");
            System.out.println("______________________________");
            System.out.println("Enter your Input:");
            input = scInt.nextInt();
            switch(input)
            {
                case 1:
                    boolean addRecords = true;
                    do {
                        System.out.println("#######################################################");
                        System.out.println("Press 1: To add records in Doctor Database");
                        System.out.println("Press 2: To add records in Staff Database");
                        System.out.println("Press 3: To add records in Bed Availability Database");
                        System.out.println("Press 4: To add records in Patient Database");
                        System.out.println("Press 5: To add records in Appointments Database ");
                        System.out.println("Press 6: To add records in Bills and Payment Database");
                        System.out.println("#######################################################");
                        System.out.println("Enter your input:");
                        input = scInt.nextInt();

                        switch (input) {
                            case 1:
                                controler.addDocRecords(doc,con);
                                break;

                            case 2:
                                controler.addStaffRecords(staff,con);
                                break;

                            case 3:
                                controler.addBedRecords(bed,con);
                                break;

                            case 4:
                                controler.addPatientRecords(pat,con);
                                break;

                            case 5 :
                                controler.addAppointmentRecords(appoint,con);
                                break;

                            case 6:
                                controler.addBillRecords(bill,con);

                            default:
                                System.out.println("Invalid choice entered");
                        }
                        System.out.println("Do you want to add another record? (1 for Yes, 0 for No):");
                        addRecords = scInt.nextInt() == 1;
                    } while (addRecords);
                    break;

                case 2:
                    boolean printRecords = true;
                    do {
                        System.out.println("#######################################################");
                        System.out.println("Press 1: To Print Doctor Database");
                        System.out.println("Press 2: To Print Staff Database");
                        System.out.println("Press 3: To Print Bed Availability Database");
                        System.out.println("Press 4: To Print Patient Database");
                        System.out.println("Press 5: To Print Appointments Database ");
                        System.out.println("Press 6: To Print Bills and Payment Database");
                        System.out.println("#######################################################");
                        System.out.println("Enter your input:");
                        input = scInt.nextInt();
                        switch (input) {
                            case 1:
                                controler.printDocRecords(con);
                                break;

                            case 2:
                                controler.printStaffRecords(con);
                                break;

                            case 3:
                                controler.printBedRecords(con);
                                break;

                            case 4:
                                controler.printPatientRecords(con);
                                break;

                            case 5 :
                                controler.printAppointmentRecords(con);
                                break;

                            case 6:
                                controler.printBillRecords(con);

                            default:
                                System.out.println("Invalid choice entered");
                        }
                        System.out.println("Do you want to add another record? (1 for Yes, 0 for No):");
                        printRecords = scInt.nextInt() == 1;

                    } while (printRecords);
                    break;

                case 3:
                    boolean searchRecords = true;
                    do {
                        System.out.println("#######################################################");
                        System.out.println("Press 1: To Search Doctor Database");
                        System.out.println("Press 2: To Search Patient Database");
                        System.out.println("Press 3: To Search Appointments Database ");
                        System.out.println("Press 4: To Search Bills and Payment Database");
                        System.out.println("#######################################################");
                        System.out.println("Enter your input:");
                        input = scInt.nextInt();
                        switch (input) {
                            case 1:
                                controler.searchDocId(con);
                                break;

                            case 2:
                                controler.searchPatientId(con);


                            case 3:
                                controler.searchAppointmentId(con);
                                break;

                            case 4:
                                controler.searchBillsId(con);
                                break;

                            default:
                                System.out.println("Invalid choice entered");
                        }

                        System.out.println("Do you want to add another record? (1 for Yes, 0 for No):");
                        searchRecords = scInt.nextInt() == 1;

                    } while (searchRecords);
                    break;

                case 4:
                    boolean updateRecords = true;
                    do {
                        System.out.println("#######################################################");
                        System.out.println("Press 1: To UPDATE Doctor Salary");
                        System.out.println("Press 2: To UPDATE Doctor Schedule");
                        System.out.println("Press 3: To UPDATE Patient Discharge Date");
                        System.out.println("Press 4: To UPDATE Bills and Payment status");
                        System.out.println("#######################################################");
                        System.out.println("Enter your input:");
                        input = scInt.nextInt();
                        switch (input) {
                            case 1:
                                controler.updateDocSalary(con);
                                break;

                            case 2:
                                controler.updateDocSchedule(con);
                                break;

                            case 3:
                                controler.updatePatientDischarge(con);
                                break;


                            case 4:
                                controler.updateBillsStatus(con);
                                break;

                            default:
                                System.out.println("Invalid choice entered");
                        }

                        System.out.println("Do you want to add another record? (1 for Yes, 0 for No):");
                        updateRecords = scInt.nextInt() == 1;

                    } while (updateRecords);
                    break;



                case 5:
                    boolean renameRecords = true;
                    do {
                        System.out.println("#######################################################");
                        System.out.println("Press 1: To Rename records in Doctor Database");
                        System.out.println("Press 2: To Rename records in Staff Database");
                        System.out.println("Press 3: To Rename records in Patient Database");
                        System.out.println("Press 4: To Rename records in Appointments Database ");
                        System.out.println("Press 5: To Rename records in Bills and Payment Database");
                        System.out.println("#######################################################");
                        System.out.println("Enter your input:");
                        input = scInt.nextInt();

                        switch (input) {
                            case 1:
                                controler.renameDocRecords(con);
                                break;

                            case 2:
                                controler.renameStaffRecords(con);
                                break;

                            case 3:
                                controler.renamePatientRecords(con);
                                break;

                            case 4 :
                                controler.renameAppointmentRecords(con);
                                break;

                            case 5:
                                controler.renameBillRecords(con);
                                break;

                            default:
                                System.out.println("Invalid choice entered");
                        }
                        System.out.println("Do you want to add another record? (1 for Yes, 0 for No):");
                        renameRecords = scInt.nextInt() == 1;
                    } while (renameRecords);
                    break;

                case 6:
                    System.out.println("EXITING from the Application");
                    exit(0);
                    break;

                default:
                    System.out.println("####INVALID INPUT ENTERED####, PLease enter correct Input Only");


            }


        }

    }
}

