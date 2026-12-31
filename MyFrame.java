import javax.swing.*;
import java.awt.event.*;

class MyFrame implements ActionListener {

    JFrame f = new JFrame("Welcome");
    JFrame f2 = new JFrame("page 2");

    JTextField t = new JTextField();
    JButton b = new JButton("Click Me");
    JButton b2 = new JButton("hi");

    MyFrame() {

        t.setBounds(50, 50, 150, 30);
        b.setBounds(50, 100, 100, 30);

        f.add(t);
        f.add(b);

        b.addActionListener(this);

        f.setSize(300, 250);
        f.setLayout(null);
        f.setVisible(true);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    void Frame() {

        f2.setSize(300, 250);
        f2.setLayout(null);
        f2.setVisible(true);
        f2.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        b2.setBounds(50, 100, 200, 50);

        f2.add(b2);
        b2.addActionListener(this);
    }

    public void actionPerformed(ActionEvent e) {

        String name = t.getText();

        if (name.equals("guhan")) {

            JOptionPane.showMessageDialog(f, "Welcome " + name);
            Frame();

        } else {

            JOptionPane.showMessageDialog(f, "getout fool " + name);
        }

        if (e.getSource() == b2) {

            JOptionPane.showMessageDialog(f, "getout fool " + name);
        }
    }
}
// add this class to main function
