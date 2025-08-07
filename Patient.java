package HospiitalManagementSystem;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class Patient {

    private Connection connection;

    private Scanner scanner;


    public Patient(Connection connection, Scanner scanner) {
        this.connection = connection;
        this.scanner = scanner;
    }

    public void addPatient() {
        System.out.print("Enter Patient Name: ");
        String name = scanner.next();
        System.out.print("Enter Patient Age: ");
        int age =  scanner.nextInt();
        System.out.print("Enter Patient Gender: ");
        String gender =  scanner.next();
        try{
            String query = "INSERT INTO patients (name, age, gender) VALUES (?, ?, ?)";
            PreparedStatement preparedStatement= connection.prepareStatement(query);
            preparedStatement.setString(1, name);
            preparedStatement.setInt(2, age);
            preparedStatement.setString(3, gender);
            int affectedRows = preparedStatement.executeUpdate();
            if(affectedRows>0){
                System.out.println("Patient Added Successfully");
            }else{
                System.out.println("Patient Not Added Successfully");
            }

        }catch(SQLException e){
            e.printStackTrace();
        }

    }
    public void viewPatient(){
        String query = "select * from patients";
        try{
            PreparedStatement preparedStatement = connection.prepareStatement(query);
            ResultSet resultSet = preparedStatement.executeQuery();
            System.out.println("Patient: ");
            System.out.println("+-------------+---------------------+-----------+-----------------+");
            System.out.println("| Patient Id  | Name                | Age       | Gender          |");
            System.out.println("+-------------+---------------------+-----------+-----------------+");
            while(resultSet.next()){
                int Id = resultSet.getInt("id");
                String Name = resultSet.getString("name");
                int Age = resultSet.getInt("age");
                String Gender = resultSet.getString("gender");

                System.out.printf("|%-13s|%-21s|%-11s|%-17s|\n",Id,Name,Age,Gender );
                System.out.println("+-------------+---------------------+-----------+-----------------+");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    public boolean getPatientById(int id){
        String query = "SELECT * FROM PATIENTS WHERE id = ?";
        try{
            PreparedStatement preparedStatement = connection.prepareStatement(query);
            preparedStatement.setInt(1, id);
            ResultSet resultSet = preparedStatement.executeQuery();
            if(resultSet.next()){
                return true;
            }else{
                return false;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }
}
