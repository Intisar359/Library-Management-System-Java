package Classes;


import javax.swing.*;
import java.lang.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.awt.event.*;
import java.nio.file.*;
import java.util.*;
import java.io.*;
import static javax.swing.JOptionPane.showMessageDialog;

public class UpdateBook {
    JFrame frame;
    JTextField titleField, isbnField, authorField, unitPriceField, quantityField;
    String isbn;
    ManageBooks manageBooks;
    JPanel p1;
    ImageIcon i1;

    public UpdateBook(String isbn, ManageBooks manageBooks) {
        this.isbn = isbn;
        this.manageBooks = manageBooks;
        initialize();
    }

    private void initialize() {


        frame = new JFrame("Update Book");
        frame.setSize(1370, 750);
        frame.setUndecorated(true);
        frame.setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);

        // Set background color of the frame's content pane
        frame.getContentPane().setBackground(new Color(25, 118, 211));
        Font font = new Font(Font.SANS_SERIF, Font.PLAIN, 33);

        i1 = new ImageIcon("image/book-icon-logo-vector-2982377.jpg");
        frame.setIconImage(i1.getImage());

        

        JLabel titleLabel = new JLabel("Title:");
        titleLabel.setFont(font);
        gbc.gridx = 0;
        gbc.gridy = 0;
        frame.add(titleLabel, gbc);

        titleField = new JTextField(20);
        titleField.setFont(font);
        gbc.gridx = 1;
        gbc.gridy = 0;
        frame.add(titleField, gbc);

        JLabel isbnLabel = new JLabel("ISBN:");
        isbnLabel.setFont(font);
        gbc.gridx = 0;
        gbc.gridy = 1;
        frame.add(isbnLabel, gbc);

        isbnField = new JTextField(20);
        isbnField.setFont(font);
        isbnField.setEditable(false);
        gbc.gridx = 1;
        gbc.gridy = 1;
        frame.add(isbnField, gbc);

        JLabel authorLabel = new JLabel("Author:");
        authorLabel.setFont(font);
        gbc.gridx = 0;
        gbc.gridy = 2;
        frame.add(authorLabel, gbc);

        authorField = new JTextField(20);
        authorField.setFont(font);
        gbc.gridx = 1;
        gbc.gridy = 2;
        frame.add(authorField, gbc);

        JLabel unitPriceLabel = new JLabel("Unit Price:");
        unitPriceLabel.setFont(font);
        gbc.gridx = 0;
        gbc.gridy = 3;
        frame.add(unitPriceLabel, gbc);

        unitPriceField = new JTextField(20);
        unitPriceField.setFont(font);
        gbc.gridx = 1;
        gbc.gridy = 3;
        frame.add(unitPriceField, gbc);

        JLabel quantityLabel = new JLabel("Quantity:");
        quantityLabel.setFont(font);
        gbc.gridx = 0;
        gbc.gridy = 4;
        frame.add(quantityLabel, gbc);

        quantityField = new JTextField(20);
        quantityField.setFont(font);
        gbc.gridx = 1;
        gbc.gridy = 4;
        frame.add(quantityField, gbc);

        JButton updateButton = new JButton("Update");
        updateButton.setFont(font);
        updateButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                updateBook();
            }
        });
        gbc.gridx = 1;
        gbc.gridy = 5;
        gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;
        frame.add(updateButton, gbc);

        JButton backButton = new JButton("Back");
        backButton.setFont(font);
        backButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                frame.dispose();
            }
        });
        gbc.gridx = 1;
        gbc.gridy = 6;
        gbc.gridwidth = 1;
        gbc.anchor = GridBagConstraints.WEST;
        frame.add(backButton, gbc);

        JButton logoutButton = new JButton("Logout");
        logoutButton.setFont(font);
        logoutButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                frame.dispose();
                new Login("textField1", "textField2");
            }
        });
        gbc.gridx = 1;
        gbc.gridy = 6;
        gbc.anchor = GridBagConstraints.EAST;
        frame.add(logoutButton, gbc);

        frame.setVisible(true);
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setLocationRelativeTo(null);

        loadBookData();
    }

    private void loadBookData() {
        try {
            File file = new File("Data/books.txt");
            if (!file.exists()) {
                JOptionPane.showMessageDialog(frame, "No books registered yet!");
                return;
            }

            BufferedReader reader = new BufferedReader(new FileReader(file));
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts[1].equals(isbn)) {
                    titleField.setText(parts[0]);
                    isbnField.setText(parts[1]);
                    authorField.setText(parts[2]);
                    unitPriceField.setText(parts[3]);
                    quantityField.setText(parts[4]);
                    break;
                }
            }
            reader.close();
        } catch (IOException ex) {
            ex.printStackTrace();
        }
    }

    private void updateBook() {
        String title = titleField.getText();
        String isbn = isbnField.getText();
        String author = authorField.getText();
        double unitPrice = Double.parseDouble(unitPriceField.getText());
        int quantity = Integer.parseInt(quantityField.getText());

        if (title.isEmpty() || author.isEmpty()) {
            JOptionPane.showMessageDialog(frame, "Please fill all required fields!");
            return;
        }

        try {
            File file = new File("Data/books.txt");
            if (!file.exists()) {
                JOptionPane.showMessageDialog(frame, "No books registered yet!");
                return;
            }

            BufferedReader reader = new BufferedReader(new FileReader(file));
            StringBuilder updatedData = new StringBuilder();
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts[1].equals(isbn)) {
                    updatedData.append(String.join(",", title, isbn, author, String.valueOf(unitPrice), String.valueOf(quantity))).append("\n");
                } else {
                    updatedData.append(line).append("\n");
                }
            }
            reader.close();

            FileWriter writer = new FileWriter(file);
            writer.write(updatedData.toString());
            writer.close();

            JOptionPane.showMessageDialog(frame, "Book information updated successfully!");
            frame.dispose();
        
        } catch (IOException ex) {
            ex.printStackTrace();
        }
    }


    
}
