import javax.swing.*;
import java.awt.*;

public class ResultFrame extends JFrame {

    public ResultFrame(int marks) {

        setTitle("Result");

        setSize(300,200);

        setLayout(new FlowLayout());

        JLabel l =
                new JLabel(
                        "Marks Obtained : "
                                + marks +
                                " / 50"
                );

        add(l);

        setVisible(true);
    }
}
