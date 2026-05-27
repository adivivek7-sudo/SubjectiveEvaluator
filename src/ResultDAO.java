import java.sql.*;

public class ResultDAO {

    public static void saveResult(String id,int marks) {

        try {

            Connection con = DBConnection.getConnection();

            PreparedStatement ps =
                    con.prepareStatement(
                            "insert into results values(?,?)"
                    );

            ps.setString(1,id);
            ps.setInt(2,marks);

            ps.executeUpdate();

        } catch(Exception e) {
            e.printStackTrace();
        }
    }
}
