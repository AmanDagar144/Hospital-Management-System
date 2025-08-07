package HospiitalManagementSystem;

import java.sql.*;
import java.util.Scanner;
public class HospiitalManagementSystem {
    private static final String url = "jdbc:mysql://localhost:3306/hospiital";
    private static final String username = "root";
    private static final String password = "1528";
    public static void main(String[] args) {
        try{
            Class.forName("com.mysql.cj.jdbc.Driver");
        }catch(ClassNotFoundException e){
            e.printStackTrace();
        }
        Scanner scanner=new Scanner(System.in);
        try{
            Connection connection = DriverManager.getConnection(url, username, password);
            Patient patient = new Patient(connection, scanner);
            Doctor doctor = new Doctor(connection);
            while(true){
                System.out.println("HOSPITAL MANAGEMENT SYSTEM");
                System.out.println("1. Add Patient");
                System.out.println("2. View Patient");
                System.out.println("3. View Doctor");
                System.out.println("4. Book Appointment");
                System.out.println("5. Exit");
                System.out.println("Enter your choice");
                int choice=scanner.nextInt();
                switch(choice){
                    case 1:
                        //Add Patient
                        patient.addPatient();
                        break;
                    case 2:
                        //View Patient
                        patient.viewPatient();
                        break;

                    case 3:
                        //View Doctors
                        doctor.viewDoctors();
                        break;

                    case 4:
                        //Book Appointment
                        bookAppointment(patient,doctor,connection,scanner);
                        System.out.println();
                        break;

                    case 5:
                        System.out.println("THANK YOU! FOR USING HOSPITAL MANAGEMENT SYSTEM");
                        return;
                    default:
                        System.out.println("Invalid choice!!!!");
                        break;

                }
            }
        }catch(SQLException e){
            e.printStackTrace();
        }
    }
    public static void bookAppointment(Patient patient, Doctor doctor,Connection connection,Scanner scanner){
        System.out.println("Enter Patient ID");
        int patientID=scanner.nextInt();
        System.out.println("Enter Doctor ID");
        int doctorID=scanner.nextInt();
        System.out.println("Enter Appointment Date(YYYY-MM-DD)");
        String appointmentDate=scanner.next();
        if(patient.getPatientById(patientID) && doctor.getDoctorById(doctorID)){
            if(checkDoctorAvailability(doctorID, appointmentDate,connection)){
                String appointmentQuerry = "INSERT INTO appointments (patient_ID, doctor_ID, appointment_Date) VALUES (?,?,?) ";
                try{
                    PreparedStatement preparedStatement = connection.prepareStatement(appointmentQuerry);
                    preparedStatement.setInt(1, patientID);
                    preparedStatement.setInt(2, doctorID);
                    preparedStatement.setString(3, appointmentDate);
                    int rowsAffected = preparedStatement.executeUpdate();
                    if(rowsAffected>0){
                        System.out.println("Appointment Booked Successfully!!!");
                    }else{
                        System.out.println("Appointment Booking Failed!!!");
                    }
                }catch(SQLException e){
                    e.printStackTrace();
                }
            }else{
                System.out.println("Doctor not available on this date!!!");
            }
        }else{
            System.out.println("Either doctor or patient does not exist!!!");
        }
    }
    public static boolean checkDoctorAvailability(int doctorID, String appointmentDate,Connection connection){
        String querry = "SELECT COUNT(*) FROM appointments WHERE doctor_ID = ? AND appointment_Date = ?";
    try{
        PreparedStatement preparedStatement = connection.prepareStatement(querry);
        preparedStatement.setInt(1, doctorID);
        preparedStatement.setString(2, appointmentDate);
        ResultSet resultSet = preparedStatement.executeQuery();
        if(resultSet.next()){
            int count = resultSet.getInt(1);
            if(count == 0){
                return true;

            }else{
                return false;
            }
        }
    }catch(SQLException e){
        e.printStackTrace();
    }
    return false;
    }

}
