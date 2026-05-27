import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class TeacherFrame extends JFrame {

    JTextField questionField;
    JTextField answerField;

    JButton addBtn;

    public TeacherFrame() {

        setTitle("Teacher Panel");

        setSize(500,300);

        setLayout(new GridLayout(5,1));

        JLabel qLabel =
                new JLabel("Enter Question");

        questionField =
                new JTextField();

        JLabel aLabel =
                new JLabel("Enter Correct Answer");

        answerField =
                new JTextField();

        addBtn =
                new JButton("Add Question");

        add(qLabel);
        add(questionField);

        add(aLabel);
        add(answerField);

        add(addBtn);

        addBtn.addActionListener(e -> {

            String q =
                    questionField.getText();

            String a =
                    answerField.getText();

            QuestionDAO.addQuestion(q,a);

            JOptionPane.showMessageDialog(
                    this,
                    "Question Added Successfully"
            );

            questionField.setText("");
            answerField.setText("");
        });

        setVisible(true);
    }
}