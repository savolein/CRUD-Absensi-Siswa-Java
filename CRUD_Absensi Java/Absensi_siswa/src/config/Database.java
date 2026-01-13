package config;

import java.sql.Connection;
import java.sql.DriverManager;

public class Database {
    private static Connection conn;

    public static Connection getConnection(){
        try{
            if (conn == null) {
                Class.forName("com.mysql.cj.jdbc.Driver");
                conn = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/db_absensi",
                    "root",
                    ""
                );
                System.out.println("Connection Complete");
            }
        } catch (Exception e){
            System.out.println("Connection Failed");
            e.printStackTrace();
        }
        return conn;
    }
}
