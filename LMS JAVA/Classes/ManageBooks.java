package Classes;

import javax.swing.*;

import Classes.AdminDashBoard;

import java.lang.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.awt.event.*;
import java.nio.file.*;
import java.util.*;
import java.io.*;
import static javax.swing.JOptionPane.showMessageDialog;

public class ManageBooks implements ActionListener {
    JFrame frame;
    ImageIcon i1;


    public ManageBooks(String textfield1) {

        

        frame = new JFrame("");
        frame.setSize(1370, 750);
        frame.setLayout(null);
        frame.getContentPane().setBackground(new Color(25, 118, 211));

        i1 = new ImageIcon("image/book-icon-logo-vector-2982377.jpg");
        frame.setIconImage(i1.getImage());

        JLabel titleLabel = new JLabel("Manage Books");
        titleLabel.setBounds(590, 20, 300, 50);
        titleLabel.setForeground(new Color(0, 0, 0));
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 35));
        titleLabel.setCursor(new Cursor(Cursor.HAND_CURSOR));
       
        frame.add(titleLabel);

        JButton displayBooksButton = new JButton("Books Detail");
        displayBooksButton.setBounds(400, 200, 200, 30);
        displayBooksButton.setFont(new Font("Segoe UI", Font.BOLD, 25));
        displayBooksButton.setForeground(new Color(25, 118, 211));
        displayBooksButton.setBackground(new Color(255, 255, 255));
        displayBooksButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        displayBooksButton.setFocusPainted(false);
        displayBooksButton.addActionListener(this);
        frame.add(displayBooksButton);

        JButton addBookButton = new JButton("Add Book");
        addBookButton.setBounds(400, 300, 200, 30);
        addBookButton.setFont(new Font("Segoe UI", Font.BOLD, 25));
        addBookButton.setForeground(new Color(25, 118, 211));
        addBookButton.setBackground(new Color(255, 255, 255));
        addBookButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        addBookButton.setFocusPainted(false);
        addBookButton.addActionListener(this);
        frame.add(addBookButton);

        JButton updateBookButton = new JButton("Update Book");
        updateBookButton.setBounds(790, 200, 200, 30);
        updateBookButton.setFont(new Font("Segoe UI", Font.BOLD, 25));
        updateBookButton.setForeground(new Color(25, 118, 211));
        updateBookButton.setBackground(new Color(255, 255, 255));
        updateBookButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        updateBookButton.setFocusPainted(false);
        updateBookButton.addActionListener(this);
        frame.add(updateBookButton);

        JButton searchBookButton = new JButton("Search Book");
        searchBookButton.setBounds(790, 300, 200, 30);
        searchBookButton.setFont(new Font("Segoe UI", Font.BOLD, 25));
        searchBookButton.setForeground(new Color(25, 118, 211));
        searchBookButton.setBackground(new Color(255, 255, 255));
        searchBookButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        searchBookButton.setFocusPainted(false);
        searchBookButton.addActionListener(this);
        frame.add(searchBookButton);

        JButton deleteBookButton = new JButton("Delete Book");
        deleteBookButton.setBounds(595, 400, 200, 30);
        deleteBookButton.setFont(new Font("Segoe UI", Font.BOLD, 25));
        deleteBookButton.setForeground(new Color(255, 255, 255));
        deleteBookButton.setBackground(new Color(255, 51, 51));
        deleteBookButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        deleteBookButton.setFocusPainted(false);
        deleteBookButton.addActionListener(this);
        frame.add(deleteBookButton);

        JButton backButton = new JButton("Back");
        backButton.setBounds(50, 20, 100, 30);
        backButton.setFont(new Font("Segoe UI", Font.BOLD, 13));
        backButton.setForeground(new Color(255, 255, 255));
        backButton.setBackground(new Color(0,0,0));
        backButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        backButton.setFocusPainted(false);
        backButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                frame.dispose();
                new AdminDashBoard(textfield1);
            }
        });
        frame.add(backButton);

        JButton deleteIssuedBookButton = new JButton("Delete Issued Book");
        deleteIssuedBookButton.setBounds(485, 600, 400, 30);
        deleteIssuedBookButton.setFont(new Font("Segoe UI", Font.BOLD, 25));
        deleteIssuedBookButton.setForeground(new Color(25, 118, 211));
        deleteIssuedBookButton.setBackground(Color.CYAN);
        deleteIssuedBookButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        deleteIssuedBookButton.setFocusPainted(false);
        deleteIssuedBookButton.setActionCommand("DeleteIssuedBook"); // Set action command
        deleteIssuedBookButton.addActionListener(this); // Add ActionListener
        frame.add(deleteIssuedBookButton);

        JButton viewIssuedBooksButton = new JButton("View Issued Books");
        viewIssuedBooksButton.setBounds(485, 500, 400, 30);
        viewIssuedBooksButton.setFont(new Font("Segoe UI", Font.BOLD, 25));
        viewIssuedBooksButton.setForeground(new Color(25, 118, 211));
        viewIssuedBooksButton.setBackground(Color.CYAN);
        viewIssuedBooksButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        viewIssuedBooksButton.setFocusPainted(false);
        viewIssuedBooksButton.addActionListener(this); 
        viewIssuedBooksButton.setActionCommand("ViewIssuedBooks"); 
        frame.add(viewIssuedBooksButton);
        

        JButton logoutButton = new JButton("Sign out");
        logoutButton.setBounds(1235, 20, 80, 30);
        logoutButton.setFont(new Font("Segoe UI", Font.BOLD, 11));
        logoutButton.setForeground(new Color(255, 255, 255));
        logoutButton.setBackground(new Color(0,0,0));
        logoutButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        logoutButton.setFocusPainted(false);
        logoutButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                frame.dispose();
                new Login("textField1", "textField2");
            }
        });
        frame.add(logoutButton);

        frame.setVisible(true);
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setLocationRelativeTo(null);
    }

    public void actionPerformed(ActionEvent e) {
        if (e.getSource() instanceof JButton) {
            JButton button = (JButton) e.getSource();
            if (button.getText().equals("Books Detail")) {
                displayBooks();
            } 
            if (e.getActionCommand().equals("ViewIssuedBooks")) {
                viewIssuedBooks();
            }
            if (e.getActionCommand().equals("DeleteIssuedBook")) {
                deleteIssuedBook();
            }
            else if (button.getText().equals("Add Book")) {
                new AddBook();
            } else if (button.getText().equals("Update Book")) {
                updateBook();
            } else if (button.getText().equals("Search Book")) {
                searchBook();
            } else if (button.getText().equals("Delete Book")) {
                deleteBook();
            }
        }
    }

    public void displayBooks() {
        try {
            File file = new File("Data/books.txt");
            if (!file.exists()) {
                JOptionPane.showMessageDialog(frame, "No books available!");
                return;
            }

            BufferedReader reader = new BufferedReader(new FileReader(file));
            String line;
            StringBuilder booksInfo = new StringBuilder();
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                String bookInfo = String.format("Title: %s, ISBN: %s, Author: %s, Price: $%.2f, Quantity: %s\n", parts[0], parts[1], parts[2], Double.parseDouble(parts[3]), parts[4]);
                booksInfo.append(bookInfo);
            }
            reader.close();

            JTextArea textArea = new JTextArea(booksInfo.toString());
            textArea.setEditable(false);
            JScrollPane scrollPane = new JScrollPane(textArea);
            scrollPane.setPreferredSize(new Dimension(400, 300));
            JOptionPane.showMessageDialog(frame, scrollPane, "Available Books", JOptionPane.PLAIN_MESSAGE);
        } catch (IOException ex) {
            ex.printStackTrace();
        }
    }

    private void updateBook() {
        String ISBN = JOptionPane.showInputDialog(frame, "Enter ISBN of the book to update:");
        if (ISBN == null || ISBN.isEmpty()) {
            JOptionPane.showMessageDialog(frame, "ISBN cannot be empty!");
            return;
        }
		frame.dispose();
		new UpdateBook(ISBN, new ManageBooks(""));
       
    }

    private void searchBook() {
        String ISBN = JOptionPane.showInputDialog(frame, "Enter ISBN of the book to search:");
        if (ISBN == null || ISBN.isEmpty()) {
            JOptionPane.showMessageDialog(frame, "ISBN cannot be empty!");
            return;
        }

        try {
            File file = new File("Data/books.txt");
            if (!file.exists()) {
                JOptionPane.showMessageDialog(frame, "No books available!");
                return;
            }

            BufferedReader reader = new BufferedReader(new FileReader(file));
            String line;
            StringBuilder bookInfo = new StringBuilder();
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts[1].equals(ISBN)) {
                    bookInfo.append(String.format("Title: %s, ISBN: %s, Author: %s, Price: $%.2f, Quantity: %s\n", parts[0], parts[1], parts[2], Double.parseDouble(parts[3]), parts[4]));
                    break;
                }
            }
            reader.close();

            if (bookInfo.length() > 0) {
                JOptionPane.showMessageDialog(frame, bookInfo.toString(), "Book Details", JOptionPane.PLAIN_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(frame, "Book not found!");
            }
        } catch (IOException ex) {
            ex.printStackTrace();
        }
    }

    private void viewIssuedBooks() {
        try {
            File file = new File("Data/issued_books.txt");
            if (!file.exists()) {
                JOptionPane.showMessageDialog(frame, "No books have been issued yet!");
                return;
            }
    
            BufferedReader reader = new BufferedReader(new FileReader(file));
            IssuedBook[] issuedBooks = new IssuedBook[10]; // Initial capacity
            int index = 0;
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                IssuedBook issuedBook = new IssuedBook(parts[0], parts[1], parts[2], Double.parseDouble(parts[3]), Integer.parseInt(parts[4])); // Assuming IssuedBook has appropriate fields
                issuedBooks[index] = issuedBook;
                index++;
            }
            reader.close();
    
            displayIssuedBooks(issuedBooks, index);
        } catch (IOException ex) {
            ex.printStackTrace();
        }
    }
    
    

private void displayIssuedBooks(IssuedBook[] issuedBooks, int size) {
    JPanel panel = new JPanel(new GridLayout(size, 1));
    for (int i = 0; i < size; i++) {
        JButton button = new JButton(issuedBooks[i].getTitle());
        final int index = i;
        button.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                showIssuedBookDetails(issuedBooks[index]);
            }
        });
        panel.add(button);
    }
    JScrollPane scrollPane = new JScrollPane(panel);
    scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);
    JOptionPane.showMessageDialog(frame, scrollPane, "Issued Books", JOptionPane.PLAIN_MESSAGE);
}

private void showIssuedBookDetails(IssuedBook issuedBook) {
    JOptionPane.showMessageDialog(frame, issuedBook.toString(), "Issued Book Details", JOptionPane.PLAIN_MESSAGE);
}

    private void deleteBook() {
        String ISBN = JOptionPane.showInputDialog(frame, "Enter ISBN of the book to delete:");
        if (ISBN == null || ISBN.isEmpty()) {
            JOptionPane.showMessageDialog(frame, "ISBN cannot be empty!");
            return;
        }

        String[] lines = new String[100]; 
        int count = 0;

        try {
            File file = new File("Data/books.txt");
            if (!file.exists()) {
                JOptionPane.showMessageDialog(frame, "No books available!");
                return;
            }

            BufferedReader reader = new BufferedReader(new FileReader(file));
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (!parts[1].equals(ISBN)) {
                    lines[count++] = line;
                }
            }
            reader.close();

            FileWriter writer = new FileWriter(file);
            for (int i = 0; i < count; i++) {
                writer.write(lines[i] + "\n");
            }
            writer.close();

            JOptionPane.showMessageDialog(frame, "Book deleted successfully!");
        } catch (IOException ex) {
            ex.printStackTrace();
        }
    }


    private void deleteIssuedBook() {
        String bookTitle = JOptionPane.showInputDialog(frame, "Enter the title of the book you want to delete from issued books:");
    
        try {
            File issuedBooksFile = new File("Data/issued_books.txt");
            File tempFile = new File("Data/temp_issued_books.txt");
    
            BufferedReader reader = new BufferedReader(new FileReader(issuedBooksFile));
            BufferedWriter writer = new BufferedWriter(new FileWriter(tempFile));
    
            String lineToRemove = bookTitle;
            String currentLine;
    
            boolean found = false;
    
            while ((currentLine = reader.readLine()) != null) {
                // Check if the current line contains the book title
                if (currentLine.startsWith(bookTitle)) {
                    found = true;
                    continue;
                }
                writer.write(currentLine + System.getProperty("line.separator"));
            }
    
            writer.close();
            reader.close();
    
            if (!found) {
                showMessageDialog(frame, "Book '" + bookTitle + "' was not found in the issued books list.");
            } else {
                // Rename the temporary file to the original file
                if (!issuedBooksFile.delete()) {
                    showMessageDialog(frame, "Error occurred while deleting the issued books file.");
                    return;
                }
                if (!tempFile.renameTo(issuedBooksFile)) {
                    showMessageDialog(frame, "Error occurred while updating the issued books list.");
                    return;
                }
                showMessageDialog(frame, "Book '" + bookTitle + "' has been successfully deleted from the issued books list.");
            }
        } catch (IOException e) {
            showMessageDialog(frame, "An error occurred: " + e.getMessage());
        }
    }

   

    

}

