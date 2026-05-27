import java.sql.*;

public class QuestionDAO {

    public static void addQuestion(
            String question,
            String answer
    ) {

        try {

            Connection con =
                    DBConnection.getConnection();

            PreparedStatement ps =
                    con.prepareStatement(
                            "insert into questions(question,answer) values(?,?)"
                    );

            ps.setString(1,question);
            ps.setString(2,answer);

            ps.executeUpdate();

        } catch(Exception e) {
            e.printStackTrace();
        }
    }
}