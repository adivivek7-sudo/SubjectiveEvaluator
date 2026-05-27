import java.sql.*;

public class DBConnection {

    static Connection con;

    public static Connection getConnection() {

        try {

            Class.forName("com.mysql.cj.jdbc.Driver");

            con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/subjective_evaluator",
                    "root",
                    "041024"
            );

            System.out.println("Database Connected!");

        } catch(Exception e) {

            System.out.println("DATABASE ERROR:");
            e.printStackTrace();
        }

        return con;
    }
}