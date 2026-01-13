package session;

public class UserSession {
    private static String username;

    public static void setUsername(String user){
        username = user;
    }

    public static String getUsername(){
        return username;
    }

    public static void clear(){
        username = null;
    }

    public static boolean isLogin(){
        return username != null;
    }
}
