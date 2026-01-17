//package HospitalmanagementSystem;
//
//import java.sql.*;
//import java.util.Scanner;
//
//import static java.lang.Class.forName;
//
//public class hospitalmag {
//    private static final String url = "";
//    private static final String username = "root";
//    private static final String password = "surya2005";
//
//    public static void main(String[] args) {
//        try {
//            Class.forName("com.mysql.cj.jdbc.Driver");
//
//        } catch (ClassNotFoundException e) {
//            e.printStackTrace();
//        }
//        Scanner Scanner = new Scanner(System.in);
//        try {
//            Connection connection = DriverManager.getConnection(url, username, password);
//            patient patient = new patient(connection, Scanner);
//            Doctor doctor = new Doctor(connection);
//
//            while (true) {
//                System.out.println("hospital mag system");
//                System.out.println("1.add patient");
//                System.out.println("2.view patients");
//                System.out.println("3.view doctor");
//                System.out.println("4. Book Appointment");
//                System.out.println("5. exit");
//                System.out.println("enter your choice");
//                int choice = Scanner.nextInt();
//
//                switch (choice) {
//                    case 1:
//                        //add patients
//                        patient.addpatient();
//                    case 2:
//                        //view patients
//                        patient.viewpatients();
//                    case 3:
//                        //view doctor
//                        doctor.viewDoctors();
//                    case 4:
//                        //book appointment
//                    case 5:
//                        return;
//                    default:
//                        System.out.println("enter valid choice!!!");
//                }
//            }
//        } catch (SQLException e) {
//            e.printStackTrace();
//        }
//    }
//
//    public static void bookAppointment(patient patient, Doctor doctor, Connection connection, Scanner scanner) {
//        System.out.print("enter patient id");
//
//        int patientid = scanner.nextInt();
//        System.out.print("enter Doctor id:");
//        int doctorId = scanner.nextInt();
//        System.out.print("enter appointment date(yyyy-mm-dd):");
//        String appointmentDate = scanner.next();
//        if (patient.getpatientById(patientid) && doctor.getDoctorById(doctorId)) {
//
//
//            if (checkDoctorAvaliablity(doctorId, appointmentDate,connection)) {
//                String appointmentquery = "INSERT INTO APPOINTMENTS(patient_id, doctor_id, appointment_date value=(?,?,?)"
//                try {
//                    PreparedStatement preparedStatement = connection.prepareStatement(appointmentquery);
//                    preparedStatement.setInt(1, patientid);
//                    preparedStatement.setInt(2, doctorId);
//                    preparedStatement.setString(3, appointmentDate);
//
//                    if (rowsaffected > 0) {
//                        System.out.println("book appointment");
//                    } else {
//                        System.out.println("fail book");
//
//                    }
//
//                } catch (SQLException e) {
//                    e.printStackTrace();
//                }
//            } else {
//                System.out.println("doctor not avilable");
//            }
//        } else {
//            System.out.println("doctor or patients doesnot exit");
//        }
//
//
//        public static boolean checkDoctorAvaliablity ( int doctorId, String appointmentDate, Connection connection){
//            String query = "Select count(*) from appointments where doctor_id =? AND appointment_date = ?";
//            try {
//                PreparedStatement preparedStatement = connection.prepareStatement(query);
//                preparedStatement.setInt(1, doctorId);
//                preparedStatement.setString(2, appointmentDate);
//                ResultSet resultSet = preparedStatement.executeQuery();
//                if (resultSet.next()) {
//                    int count = resultSet.getInt(1);
//                    if (count == 0) {
//                        return true;
//                    } else {
//                        return false;
//                    }
//                }
//            } catch (SQLException e) {
//                e.printStackTrace();
//            }
//            return false;
//        }
//    }
//}

package HospitalmanagementSystem;

import java.sql.*;
import java.util.Scanner;

public class hospitalmag {

    private static final String url = "jdbc:mysql://localhost:3306/hospital";
    private static final String username = "root";
    private static final String password = "surya2005";

    public static void main(String[] args) {

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            System.out.println("Driver loaded successfully");


        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        }

        Scanner scanner = new Scanner(System.in);

        try {
            Connection connection = DriverManager.getConnection(url, username, password);
            System.out.println("Connection established");

            patient patient = new patient(connection, scanner);
            Doctor doctor = new Doctor(connection);

            while (true) {
                System.out.println("\n---- Hospital Management System ----");
                System.out.println("1. Add Patient");
                System.out.println("2. View Patients");
                System.out.println("3. View Doctors");
                System.out.println("4. Book Appointment");
                System.out.println("5. Exit");
                System.out.print("Enter your choice: ");

                int choice = scanner.nextInt();

                switch (choice) {
                    case 1:
                        patient.addpatient();
                        break;

                    case 2:
                        patient.viewpatients();
                        break;

                    case 3:
                        doctor.viewDoctors();
                        break;

                    case 4:
                        bookAppointment(patient, doctor, connection, scanner);
                        break;

                    case 5:
                        return;

                    default:
                        System.out.println("Enter a valid choice!");
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // BOOK APPOINTMENT METHOD
    public static void bookAppointment(patient patient, Doctor doctor, Connection connection, Scanner scanner) {

        System.out.print("Enter patient ID: ");
        int patientId = scanner.nextInt();

        System.out.print("Enter doctor ID: ");
        int doctorId = scanner.nextInt();

        System.out.print("Enter appointment date (yyyy-mm-dd): ");
        String appointmentDate = scanner.next();

        if (patient.getpatientById(patientId) && doctor.getDoctorById(doctorId)) {

            if (checkDoctorAvaliablity(doctorId, appointmentDate, connection)) {

                String appointmentQuery =
                        "INSERT INTO appointments (patient_id, doctor_id, appointment_date) VALUES (?, ?, ?)";

                try {
                    PreparedStatement preparedStatement = connection.prepareStatement(appointmentQuery);
                    preparedStatement.setInt(1, patientId);
                    preparedStatement.setInt(2, doctorId);
                    preparedStatement.setString(3, appointmentDate);

                    int rowsaffected = preparedStatement.executeUpdate();

                    if (rowsaffected > 0) {
                        System.out.println("Appointment booked successfully!");
                    } else {
                        System.out.println("Failed to book appointment!");
                    }

                } catch (SQLException e) {
                    e.printStackTrace();
                }

            } else {
                System.out.println("Doctor is not available on this date.");
            }

        } else {
            System.out.println("Patient or Doctor does not exist!");
        }
    }

    // CHECK DOCTOR AVAILABILITY
    public static boolean checkDoctorAvaliablity(int doctorId, String appointmentDate, Connection connection) {

        String query = "SELECT COUNT(*) FROM appointments WHERE doctor_id = ? AND appointment_date = ?";

        try {
            PreparedStatement preparedStatement = connection.prepareStatement(query);
            preparedStatement.setInt(1, doctorId);
            preparedStatement.setString(2, appointmentDate);

            ResultSet resultSet = preparedStatement.executeQuery();

            if (resultSet.next()) {
                int count = resultSet.getInt(1);
                return count == 0; // 0 means available
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }
}
