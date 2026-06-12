package Classes;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.*;

import static javax.swing.JOptionPane.showMessageDialog;

public class UserDashBoard implements ActionListener {
    JFrame frame;
    
    ImageIcon i1;
    JComboBox<String> categoryComboBox;
    private static final double FINE_RATE_PER_DAY = 0.5;



    public UserDashBoard(String textfield1) {
        

        frame = new JFrame("User Dashboard");
        frame.setSize(1370, 750);
        frame.setLayout(null);
        frame.getContentPane().setBackground(new Color(25, 118, 211));

        i1 = new ImageIcon("image/book-icon-logo-vector-2982377.jpg");
        frame.setIconImage(i1.getImage());


        JLabel welcomeLabel = new JLabel("Welcome to User Dashboard " /*+ user.getName()*/ + "!");
        welcomeLabel.setBounds(440, 130, 1000, 30);
        welcomeLabel.setForeground(new Color(0, 0, 0));
        welcomeLabel.setFont(new Font("Segoe UI", Font.BOLD, 35));
        welcomeLabel.setCursor(new Cursor(Cursor.HAND_CURSOR));

        frame.add(welcomeLabel);

        

        

        JButton viewBooksButton = new JButton("View Available Books");
        viewBooksButton.setBounds(485, 240, 400, 30);
        viewBooksButton.setFont(new Font("Segoe UI", Font.BOLD, 25));
        viewBooksButton.setForeground(new Color(25, 118, 211));
        viewBooksButton.setBackground(Color.CYAN);
        viewBooksButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        viewBooksButton.setFocusPainted(false);
        viewBooksButton.addActionListener(this);
        frame.add(viewBooksButton);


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
                new Login("textField1", "textField2");
            }
        });
        frame.add(backButton);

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

        JButton issueBookButton = new JButton("Issue Book");
        issueBookButton.setBounds(485, 320, 400, 30);
        issueBookButton.setFont(new Font("Segoe UI", Font.BOLD, 25));
        issueBookButton.setForeground(new Color(25, 118, 211));
        issueBookButton.setBackground(Color.CYAN);
        issueBookButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        issueBookButton.setFocusPainted(false);
        issueBookButton.setActionCommand("IssueBook"); 
        issueBookButton.addActionListener(this); 
        frame.add(issueBookButton);

        

        frame.setVisible(true);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);

        JButton viewIssuedBooksButton = new JButton("View Issued Books");
        viewIssuedBooksButton.setBounds(485, 390, 400, 30);
        viewIssuedBooksButton.setFont(new Font("Segoe UI", Font.BOLD, 25));
        viewIssuedBooksButton.setForeground(new Color(25, 118, 211));
        viewIssuedBooksButton.setBackground(Color.CYAN);
        viewIssuedBooksButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        viewIssuedBooksButton.setFocusPainted(false);
        viewIssuedBooksButton.addActionListener(this); 
        viewIssuedBooksButton.setActionCommand("ViewIssuedBooks"); 
        frame.add(viewIssuedBooksButton);

        JButton printIssuedBooksButton = new JButton("Print Issued Books");
        printIssuedBooksButton.setBounds(485, 530, 400, 30);
        printIssuedBooksButton.setFont(new Font("Segoe UI", Font.BOLD, 25));
        printIssuedBooksButton.setForeground(new Color(25, 118, 211));
        printIssuedBooksButton.setBackground(Color.CYAN);
        printIssuedBooksButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        printIssuedBooksButton.setFocusPainted(false);
        printIssuedBooksButton.addActionListener(this);
        frame.add(printIssuedBooksButton);

        JButton deleteIssuedBookButton = new JButton("Delete Issued Book");
        deleteIssuedBookButton.setBounds(485, 460, 400, 30);
        deleteIssuedBookButton.setFont(new Font("Segoe UI", Font.BOLD, 25));
        deleteIssuedBookButton.setForeground(new Color(25, 118, 211));
        deleteIssuedBookButton.setBackground(Color.CYAN);
        deleteIssuedBookButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        deleteIssuedBookButton.setFocusPainted(false);
        deleteIssuedBookButton.setActionCommand("DeleteIssuedBook"); 
        deleteIssuedBookButton.addActionListener(this); 
        frame.add(deleteIssuedBookButton);

        JButton returnBookButton = new JButton("Return Book");
        returnBookButton.setBounds(485, 600, 400, 30);
        returnBookButton.setFont(new Font("Segoe UI", Font.BOLD, 25));
        returnBookButton.setForeground(new Color(25, 118, 211));
        returnBookButton.setBackground(Color.CYAN);
        returnBookButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        returnBookButton.setFocusPainted(false);
        returnBookButton.setActionCommand("ReturnBook"); 
        returnBookButton.addActionListener(this); 
        frame.add(returnBookButton);
    

    }

    

    public void actionPerformed(ActionEvent e) {
        
         if (e.getActionCommand().equals("View Available Books")) {
            
            String[] categories = {"FANTASY NOVEL", "TEXT BOOK"}; 
            String selectedCategory = (String) JOptionPane.showInputDialog(frame, "Select a category:", "Category Selection", JOptionPane.PLAIN_MESSAGE, null, categories, categories[0]);

            if (selectedCategory != null) {
                viewAvailableBooks(selectedCategory);
            }
        }
    
        if (e.getActionCommand().equals("IssueBook")) { 
            issueBook(); 
        }
        if (e.getActionCommand().equals("ViewIssuedBooks")) {
            viewIssuedBooks();
        }
        if (e.getActionCommand().equals("Print Issued Books")) {
            printIssuedBooks();
        }
        if (e.getActionCommand().equals("DeleteIssuedBook")) {
            deleteIssuedBook();
        }
        if (e.getActionCommand().equals("ReturnBook")) {
            returnBook();
        }
        
    }

   

    

    private void issueBook() {
        String bookTitle = JOptionPane.showInputDialog(frame, "Enter the title of the book you want to issue:");

        File booksFile = new File("Data/books.txt");
        File issuedBooksFile = new File("Data/issued_books.txt");
        
        try {
            BufferedReader reader = new BufferedReader(new FileReader(booksFile));
            BufferedWriter writer = new BufferedWriter(new FileWriter(issuedBooksFile, true)); // Append mode

            String line;
            boolean bookFound = false;

            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                String title = parts[0];

                if (title.equalsIgnoreCase(bookTitle)) {
                    int availableCopies = Integer.parseInt(parts[4]);
                    if (availableCopies > 0) {
                        
                        availableCopies--;
                        parts[4] = String.valueOf(availableCopies);
                        
                        
                        writer.write(line + "\n");
                        bookFound = true;
                        showMessageDialog(frame, "Book '" + title + "' issued successfully!");
                        break; 
                    } else {
                        showMessageDialog(frame, "Sorry, the book '" + title + "' is not available at the moment.");
                        break; 
                    }
                }
            }

            reader.close();
            writer.close();

            if (!bookFound) {
                showMessageDialog(frame, "Sorry, the book '" + bookTitle + "' was not found.");
            }
        } catch (IOException e) {
            e.printStackTrace();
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

   
private void viewAvailableBooks(String category) {
    try {
        File file = new File("Data/books.txt");
        if (!file.exists()) {
            JOptionPane.showMessageDialog(frame, "No books available!");
            return;
        }

        BufferedReader reader = new BufferedReader(new FileReader(file));
        Book[] books = new Book[10]; 
        int index = 0;
        String line;
        while ((line = reader.readLine()) != null) {
            String[] parts = line.split(",");
            if (parts.length >= 6 && parts[5].equals(category)) { 
                Book book = new Book(parts[0], parts[1], parts[2], Double.parseDouble(parts[3]), Integer.parseInt(parts[4]), parts[5]);
                books[index] = book;
                index++;
            }
        }
        reader.close();

        displayBooks(books, index);
    } catch (IOException ex) {
        ex.printStackTrace();
    }
}

    private void displayBooks(Book[] books, int size) {
        JPanel panel = new JPanel(new GridLayout(size, 1));
        for (int i = 0; i < size; i++) {
            JButton button = new JButton(books[i].getTitle());
            final int index = i;
            button.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    showBookDetails(books[index]);
                }
            });
            panel.add(button);
        }
        JScrollPane scrollPane = new JScrollPane(panel);
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);
        JOptionPane.showMessageDialog(frame, scrollPane, "Available Books", JOptionPane.PLAIN_MESSAGE);
    }
    private void showBookDetails(Book book) {
        JOptionPane.showMessageDialog(frame, book.toString(), "Book Details", JOptionPane.PLAIN_MESSAGE);
    }

    private void printIssuedBooks() {
        try {
            File file = new File("issued_books_printout.txt");
            BufferedWriter writer = new BufferedWriter(new FileWriter(file));
    
            
            writer.write("Issued Books Details:\n");
    
            
            File issuedBooksFile = new File("Data/issued_books.txt");
            BufferedReader reader = new BufferedReader(new FileReader(issuedBooksFile));
    
            
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                
                String title = parts[0];
                String author = parts[1];
                String publisher = parts[2];
                double price = Double.parseDouble(parts[3]);
                int copies = Integer.parseInt(parts[4]);
                String category = parts[5];
    
                
                writer.write("Title: " + title + "\n");
                writer.write("Author: " + author + "\n");
                writer.write("Publisher: " + publisher + "\n");
                writer.write("Price: $" + price + "\n");
                writer.write("Category: " + category + "\n\n");
            }
    
            
            reader.close();
            writer.close();
    
            showMessageDialog(frame, "Issued books details printed successfully to 'issued_books_printout.txt'!");
        } catch (IOException ex) {
            ex.printStackTrace();
            showMessageDialog(frame, "Error printing issued books details!");
        }
    }

    private synchronized void deleteIssuedBook() {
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

    private synchronized void returnBook() {
    String bookTitle = JOptionPane.showInputDialog(frame, "Enter the title of the book you want to return:");

    File issuedBooksFile = new File("Data/issued_books.txt");

    try {
        BufferedReader reader = new BufferedReader(new FileReader(issuedBooksFile));
        File tempFile = new File("Data/temp_issued_books.txt");
        BufferedWriter writer = new BufferedWriter(new FileWriter(tempFile));

        String line;
        boolean bookFound = false;

        while ((line = reader.readLine()) != null) {
            String[] parts = line.split(",");
            String title = parts[0];

            if (title.equalsIgnoreCase(bookTitle)) {
                bookFound = true;
                String returnDateStr = parts[2];
                double fine = calculateFine(returnDateStr);
                if (fine == 0) {
                    showMessageDialog(frame, "Book '" + title + "' returned on time. No fines.");
                } else {
                    showMessageDialog(frame, "Book '" + title + "' returned. Fine: $" + fine + ". Please return it physically within 24 hours.");
                }
            } else {
                writer.write(line + "\n");
            }
        }

        reader.close();
        writer.close();

        if (!bookFound) {
            showMessageDialog(frame, "Book '" + bookTitle + "' not found in the issued books list.");
        } else {
            if (!issuedBooksFile.delete()) {
                showMessageDialog(frame, "Error occurred while deleting the issued books file.");
                return;
            }
            if (!tempFile.renameTo(issuedBooksFile)) {
                showMessageDialog(frame, "Error occurred while updating the issued books list.");
                return;
            }
        }
    } catch (IOException ex) {
        ex.printStackTrace();
        showMessageDialog(frame, "An error occurred: " + ex.getMessage());
    }
}

private double calculateFine(String returnDateStr) {
    SimpleDateFormat dateFormat = new SimpleDateFormat("dd-MM-yyyy");
    Date returnDate;
    try {
        returnDate = dateFormat.parse(returnDateStr);
    } catch (ParseException e) {
        e.printStackTrace();
        return 0;
    }

    Calendar cal = Calendar.getInstance();
    cal.setTime(returnDate);
    cal.add(Calendar.DATE, 10); 

    Date dueDate = cal.getTime();
    Date currentDate = new Date();

    if (currentDate.before(dueDate)) {
        return 0; 
    } else {
        long diffInMillies = Math.abs(currentDate.getTime() - dueDate.getTime());
        long diffInDays = diffInMillies / (1000 * 60 * 60 * 24); 
        return diffInDays * FINE_RATE_PER_DAY; 
    }
}


    
    
    


}