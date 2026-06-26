package org.example.part9;

import org.example.part9.config.JdbcConfig;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class StudentRepository {

    String insertSql = "INSERT INTO students(name,email,age) VALUES (?, ?, ?)";

    public void save(Student student) {
        try (Connection connection = JdbcConfig.getConnection()) {
            PreparedStatement preparedStatement = connection.prepareStatement(insertSql);
            preparedStatement.setString(1, student.getName());
            preparedStatement.setString(2, student.getEmail());
            preparedStatement.setInt(3, student.getAge());
            int rowCount = preparedStatement.executeUpdate();
            if (rowCount > 0) {
                System.out.println("Student is saved successfully");
            } else {
                System.out.println("Failed to save student");
            }
        } catch (Exception ex) {
            System.out.println(ex.getMessage());
        }

    }

    String findByIdSql = "SELECT * FROM students WHERE id = ?";

    public Student findById(int id) {
        Student student = new Student();
        try (Connection connection = JdbcConfig.getConnection()) {
            PreparedStatement preparedStatement = connection.prepareStatement(findByIdSql);
            preparedStatement.setInt(1, id);
            ResultSet resultSet = preparedStatement.executeQuery();
            if (resultSet.next()) {
                student.setName(resultSet.getString("name"));
                student.setEmail(resultSet.getString("email"));
                student.setAge(resultSet.getInt("age"));
            }

        } catch (Exception ex) {
            System.out.println(ex.getMessage());
        }
        return student;
    }


    String finAllSql = "SELECT * FROM students";

    public List<Student> findAll() {
        List<Student> students = new ArrayList<>();
        try (Connection connection = JdbcConfig.getConnection()) {
            PreparedStatement preparedStatement = connection.prepareStatement(finAllSql);
            ResultSet resultSet = preparedStatement.executeQuery();
            while(resultSet.next()) {
                Student student = new Student();
                student.setName(resultSet.getString("name"));
                student.setEmail(resultSet.getString("email"));
                student.setAge(resultSet.getInt("age"));
                students.add(student);
            }
        } catch (Exception ex) {
            System.out.println(ex.getMessage());
        }
        return students;
    }

    String updateSqlQuery = "UPDATE students set name = ?, email = ?, age = ? WHERE id = ?";

    public void update(int id, Student student) {
        try(Connection connection = JdbcConfig.getConnection()){
            PreparedStatement preparedStatement = connection.prepareStatement(updateSqlQuery);
            preparedStatement.setString(1, student.getName());
            preparedStatement.setString(2, student.getEmail());
            preparedStatement.setInt(3, student.getAge());
            preparedStatement.setInt(4, id);
            int rowCount = preparedStatement.executeUpdate();
            if (rowCount > 0) {
                System.out.println("Student is updated successfully");
            }else  {
                System.out.println("Failed to update student");
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }


    String deleteSqlQuery = "DELETE FROM students WHERE id = ?";

    public void deleteById(int id) {
        try(Connection connection = JdbcConfig.getConnection()){
            PreparedStatement preparedStatement = connection.prepareStatement(deleteSqlQuery);
            preparedStatement.setInt(1, id);
            int rowCount = preparedStatement.executeUpdate();
            if (rowCount > 0) {
                System.out.println("Student is deleted successfully");
            }else   {
                System.out.println("Failed to delete student");
            }
        }catch (Exception ex){
            System.out.println(ex.getMessage());
        }
    }


}
