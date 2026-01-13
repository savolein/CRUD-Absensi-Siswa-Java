package controller;

import config.Database;
import session.UserSession;

import java.sql.*;

public class LoginController {
    public boolean login(String username, String password){
        try{
            Connection conn = Database.getConnection();
            PreparedStatement ps = conn.prepareStatement(
                "SELECT * FROM admin WHERE username=? AND password=?"
            );
            ps.setString(1, username);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();
            if(rs.next()){
                UserSession.setUsername(username);
                return true;
            }
        } catch (Exception e){
            e.printStackTrace();
        }
        return false;
    }
}
