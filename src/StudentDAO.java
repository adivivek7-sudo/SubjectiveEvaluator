import java.sql.*;

public class StudentDAO {

    public static boolean login(String id) {

        try {

            Connection con = DBConnection.getConnection();

            PreparedStatement ps =
                    con.prepareStatement(
                            "select * from students where student_id=?"
                    );

            ps.setString(1,id);

            ResultSet rs = ps.executeQuery();

            return rs.next();

        } catch(Exception e) {
            e.printStackTrace();
        }

        return false;
    }
}
