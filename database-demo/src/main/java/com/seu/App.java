package com.seu;

import java.sql.*;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
        String URL = "jdbc:mysql://localhost:3306/test01";
        String USERNAME = "root";
        String PASSWORD = "1234";
        try {
            Connection connection = DriverManager.getConnection(URL, USERNAME, PASSWORD);
           /* String sql = "INSERT INTO students (id, name, age, department) VALUES (?, ?, ?, ?)";
            PreparedStatement preparedStatement = connection.prepareStatement(sql);

            preparedStatement.setInt(1, 2);
            preparedStatement.setString(2, "Abdur");
            preparedStatement.setInt(3, 20);
            preparedStatement.setString(4, "eee");

            preparedStatement.execute();*/

            String sql = "SELECT * FROM students where id = ?";
            PreparedStatement pst = connection.prepareStatement(sql);
            pst.setInt(1, 2);
            ResultSet resultSet = pst.executeQuery();

            while (resultSet.next()) {
                int id = resultSet.getInt("id");
                String name = resultSet.getString("name");
                int age = resultSet.getInt("age");
                String dept = resultSet.getString("department");

                System.out.println(id + "\t" + name + "\t" + age + "\t" + dept);
            }


        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
