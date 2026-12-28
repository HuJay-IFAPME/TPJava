import java.sql.*;

public final class Connexion {
    private final static String DBUrl="jdbc:mysql://localhost:3306/gestion_commandes";
    private final static String user="hugo";
    private final static String password="479221";
    private static Connection conn = null;

    private Connexion(){

    }

    public static Connection getConnexion() {
        try {
            if(conn == null || conn.isClosed())
                conn = DriverManager.getConnection(DBUrl, user, password);

        }
        catch (SQLException e){
            System.out.println("Erreur de connexion "+e.getMessage());
        }
        return conn;
    }
}
