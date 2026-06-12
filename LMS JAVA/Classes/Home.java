package Classes;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

import static javax.swing.JOptionPane.showMessageDialog;

public class Home extends JFrame {
    JFrame f1;
    JLabel l1, l2, l3, l4, l5, l6, l7, l8, l9, l10, l11, l12;
    JTextField tf1;
    JPasswordField pf1;
    JButton b1, b2, b3, b4, b5, b6, b7;
    JCheckBox c1;
    ImageIcon i1;

    public Home() {

        f1 = new JFrame();
        f1.setUndecorated(true);
        f1.setBounds(0, 0, 200, 200);

        i1 = new ImageIcon("image/book-icon-logo-vector-2982377.jpg");
        f1.setIconImage(i1.getImage());

        l1 = new JLabel();
        l1.setIcon(new ImageIcon("image/janko-ferlic-sfL_QOnmy00-unsplash.jpg"));
        Dimension size = l1.getPreferredSize();
        l1.setBounds(0, 0, size.width, size.height);

        l2 = new JLabel("LIBRARY MANAGEMENT SYSTEM");
        l2.setBounds(435, 50, 700, 40);
        l2.setForeground(Color.WHITE);
        l2.setFont(new Font("Segoe UI", Font.BOLD, 30));


        b1 = new JButton("X");
        b1.setBounds(1320, 4, 30, 40);
        b1.setForeground(Color.WHITE);
        b1.setFont(new Font("Segoe UI", Font.BOLD, 25));
        b1.setCursor(new Cursor(Cursor.HAND_CURSOR));
        b1.setFocusPainted(false);
        b1.setBorder(BorderFactory.createEmptyBorder(4, 4, 4, 4));
        b1.setContentAreaFilled(false);

        b2 = new JButton("-");
        b2.setBounds(1290, 4, 25, 30);
        b2.setForeground(Color.WHITE);
        b2.setFont(new Font("Segoe UI", Font.BOLD, 40));
        b2.setCursor(new Cursor(Cursor.HAND_CURSOR));
        b2.setFocusPainted(false);
        b2.setBorder(BorderFactory.createEmptyBorder(4, 4, 4, 4));
        b2.setContentAreaFilled(false);

        b3 = new JButton("Lets Start");
        b3.setBounds(150, 370, 400, 40);
        b3.setFont(new Font("Segoe UI", Font.BOLD, 25));
        b3.setForeground(new Color(255, 255, 255));
        b3.setBackground(new Color(255, 102, 102));
        b3.setCursor(new Cursor(Cursor.HAND_CURSOR));
        b3.setFocusPainted(false);

        
        b5 = new JButton("Contribution");
        b5.setBounds(150, 430, 400, 40);
        b5.setFont(new Font("Segoe UI", Font.BOLD, 25));
        b5.setForeground(new Color(255, 255, 255));
        b5.setBackground(new Color(255, 102, 102));
        b5.setCursor(new Cursor(Cursor.HAND_CURSOR));
        b5.setFocusPainted(false);

        f1.add(l2);
        f1.add(b1);
        f1.add(b2);
        f1.add(b3);
        f1.add(b5);
        f1.add(l1);
        

        f1.setSize(1366, 768);
        f1.setLocationRelativeTo(null);
        f1.setLayout(null);
        f1.setVisible(true);
        f1.setResizable(false);
        f1.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        b1.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {

                if (e.getSource() == b1) {
                    f1.setVisible(false);
                }
            }
        });

        b2.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {

                if (e.getSource() == b2) {
                    f1.setState(Frame.ICONIFIED);
                }
            }
        });

        b3.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {

                if (e.getSource() == b3) {
                    new Login("textField1", "textField2");
                    f1.setVisible(false);

                }
            }
        });

        b5.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {

                if (e.getSource() == b5) {
                    new Contribution();
                    f1.setVisible(false);
                }
            }
        });

    }

}
