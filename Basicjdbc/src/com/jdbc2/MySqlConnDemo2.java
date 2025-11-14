package com.jdbc2;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class MySqlConnDemo2 {
    public static void main(String[] args) {
        // नोट: local dev साठी useSSL=false वापरतो. production मध्ये SSL चालू ठेवा आणि truststore configure करा.
        String url = "jdbc:mysql://localhost:3306/college?useSSL=false&serverTimezone=UTC";
        String user = "root";
        String pass = "root";

        String qry = "INSERT INTO student (id, name) VALUES (?, ?)";

        // try-with-resources वापरल्याने resources auto-close होतील आणि clean disconnect होईल
        try {
            Class.forName("com.mysql.cj.jdbc.Driver"); // optional for JDBC4+, पण ठेवल्याने स्पष्टता होते

            try (Connection conn = DriverManager.getConnection(url, user, pass);
                 PreparedStatement ps = conn.prepareStatement(qry)) {

                ps.setInt(1, 3); // unique id वापरा
                ps.setString(2, "Sneha_from_Java");
                int rows = ps.executeUpdate();
                System.out.println("Inserted rows: " + rows);
            } // conn आणि ps इथे auto-close होतील
        } catch (ClassNotFoundException e) {
            System.err.println("Driver not found. Add MySQL connector jar to classpath.");
            e.printStackTrace();
        } catch (SQLException e) {
            System.err.println("SQL Error:");
            e.printStackTrace();
        }
    }
}
