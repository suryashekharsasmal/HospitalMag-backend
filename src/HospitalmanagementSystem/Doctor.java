package HospitalmanagementSystem;

import java.nio.charset.StandardCharsets;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class Doctor {

    private Connection connection;
//    private Scanner scanner;

    public Doctor(Connection connection){
        this.connection=connection;
//        this.scanner=scanner;
    }
//    public void addpatient(){
//        System.out.println("enter patient name:");
//        String name = scanner.next();
//        System.out.print("enter patients age:");
//        int age = scanner.nextInt();
//        System.out.print("enter patients gender");
//        String gender = scanner.next();
//
//        try{
//            String query ="INSERT INTO patients(name,age,gender) values(?,?,?)";
//            PreparedStatement preparedStatement=connection.prepareStatement(query);
//            preparedStatement.setString(1,name);
//            preparedStatement.setInt(2,age);
//            preparedStatement.setString(3,gender);
//            int affectRows = preparedStatement.executeUpdate();
//            if(affectRows>0){
//                System.out.println("sucess");
//            }
//            else {
//                System.out.println(" not sucess");
//            }
//
//        }catch (SQLException e){
//            e.printStackTrace();
//
//        }
//    }
    public void viewDoctors(){
        String query ="select *from patients";
        try{
            PreparedStatement preparedStatement=connection.prepareStatement(query);
            ResultSet resultSet=preparedStatement.executeQuery();
            System.out.println("Doctor:");
            System.out.println("+------------+----------+---------+------------+");
            System.out.println("|Doctor Id |Name      |Age      |gender      |");
            System.out.println("+------------+----------+---------+------------+");
            while (resultSet.next()){
                int id = resultSet.getInt("id");
                String name=resultSet.getString("name");
                int age = resultSet.getInt("age");
                String gender = resultSet.getString("gender");
                System.out.printf("|%-12s|%-10s|%-9s|%-12s\n",id,name,age,gender);
                System.out.println("+------------+----------+---------+------------+");

            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    public boolean getDoctorById(int id){
        String query = "SELECT * FROM dectors WHERE id=?";
        try{
            PreparedStatement preparedStatement = connection.prepareStatement(query);
            preparedStatement.setInt(1,id);
            ResultSet resultSet = preparedStatement.executeQuery();
            if(resultSet.next()){
                return true;
            }
            else {
                return false;
            }
        }catch (SQLException e){
            e.printStackTrace();
        }
        return false;
    }
}
