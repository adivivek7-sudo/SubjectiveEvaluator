import javax.swing.*;
import java.awt.*;

public class LoginFrame extends JFrame {

    JTextField idField;

    public LoginFrame() {

        setTitle("Login");

        setSize(400,200);

        setLayout(new FlowLayout());

        JButton teacher =
                new JButton("Teacher");

        JButton student =
                new JButton("Student");

        idField = new JTextField(20);

        add(new JLabel("Student ID"));

        add(idField);

        add(student);

        add(teacher);

        student.addActionListener(e->{

            String id = idField.getText();

            if(StudentDAO.login(id)) {

                new StudentFrame(id);

                dispose();

            } else {

                JOptionPane.showMessageDialog(this,
                        "Invalid ID");
            }
        });

        teacher.addActionListener(e->{

            new TeacherFrame();

            dispose();
        });

        setVisible(true);

        setDefaultCloseOperation(EXIT_ON_CLOSE);
    }
}
