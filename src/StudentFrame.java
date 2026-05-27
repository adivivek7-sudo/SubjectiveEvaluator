import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.*;
import java.sql.*;

public class StudentFrame extends JFrame {

    JTextArea[] answerAreas = new JTextArea[10];
    ArrayList<Integer> questionIds = new ArrayList<>();

    String studentId;

    public StudentFrame(String studentId) {

        this.studentId = studentId;

        setTitle("Student Exam Panel");
        setSize(700, 700);
        setLayout(new BorderLayout());

        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));

        try {

            Connection con = DBConnection.getConnection();

            Statement st = con.createStatement();

            ResultSet rs =
                    st.executeQuery("select * from questions");

            int i = 0;

            while(rs.next() && i < 10) {

                int qid = rs.getInt("id");

                String question =
                        rs.getString("question");

                questionIds.add(qid);

                JLabel qLabel =
                        new JLabel("Q" + (i+1) + ": " + question);

                qLabel.setFont(
                        new Font("Arial", Font.BOLD, 16));

                JTextArea ansArea = new JTextArea(4,40);

                ansArea.setLineWrap(true);
                ansArea.setWrapStyleWord(true);

                JScrollPane scroll =
                        new JScrollPane(ansArea);

                answerAreas[i] = ansArea;

                mainPanel.add(Box.createVerticalStrut(10));
                mainPanel.add(qLabel);
                mainPanel.add(scroll);

                i++;
            }

        } catch(Exception e) {
            e.printStackTrace();
        }

        JScrollPane mainScroll =
                new JScrollPane(mainPanel);

        JButton submitBtn =
                new JButton("Submit Exam");

        submitBtn.setFont(
                new Font("Arial", Font.BOLD, 18));

        submitBtn.addActionListener(e -> evaluateExam());

        add(mainScroll, BorderLayout.CENTER);
        add(submitBtn, BorderLayout.SOUTH);

        setVisible(true);
    }

    void evaluateExam() {

        int totalMarks = 0;

        try {

            Connection con =
                    DBConnection.getConnection();

            for(int i=0;i<questionIds.size();i++) {

                int qid = questionIds.get(i);

                String studentAnswer =
                        answerAreas[i].getText().trim();

                PreparedStatement ps =
                        con.prepareStatement(
                                "select answer from questions where id=?"
                        );

                ps.setInt(1,qid);

                ResultSet rs = ps.executeQuery();

                if(rs.next()) {

                    String correctAnswer =
                            rs.getString("answer");

                    int marks =
                            Evaluator.calculateMarks(
                                    studentAnswer,
                                    correctAnswer
                            );

                    totalMarks += marks;
                }
            }

            PreparedStatement ps2 =
                    con.prepareStatement(
                            "insert into results values(?,?)"
                    );

            ps2.setString(1,studentId);
            ps2.setInt(2,totalMarks);

            ps2.executeUpdate();

            JOptionPane.showMessageDialog(
                    this,
                    "Marks Obtained: "
                            + totalMarks +
                            " / 50"
            );

        } catch(Exception e) {
            e.printStackTrace();
        }
    }
}