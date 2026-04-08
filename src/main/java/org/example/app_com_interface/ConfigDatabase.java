package org.example.app_com_interface;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
public class ConfigDatabase {
    public static  Connection getConnection() throws SQLException {
        String url = "jdbc:mysql://localhost:3307/login";
        String user = "root" ;
        String password = "senac";

        return DriverManager.getConnection(url,user,password);
    }
}
