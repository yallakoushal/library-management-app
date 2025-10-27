import javax.swing.*;
import java.awt.event.*;
import java.util.ArrayList;

class Book {
    String title, author;
    Book(String title, String author) {
        this.title = title;
        this.author = author;
    }
}

public class LibraryApp extends JFrame {
    ArrayList<Book> books = new ArrayList<>();
    JTextField titleField, authorField, searchField;
    JTextArea displayArea;

    public LibraryApp() {
        setTitle("Library Management System");
        setSize(480, 420);
        setLayout(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JLabel titleLbl = new JLabel("Book Title:");
        titleLbl.setBounds(30, 30, 100, 25);
        add(titleLbl);
        titleField = new JTextField();
        titleField.setBounds(140, 30, 200, 25);
        add(titleField);

        JLabel authorLbl = new JLabel("Author:");
        authorLbl.setBounds(30, 70, 100, 25);
        add(authorLbl);
        authorField = new JTextField();
        authorField.setBounds(140, 70, 200, 25);
        add(authorField);

        JButton addBtn = new JButton("Add Book");
        addBtn.setBounds(360, 50, 90, 30);
        add(addBtn);

        JButton viewBtn = new JButton("View All");
        viewBtn.setBounds(50, 120, 100, 30);
        add(viewBtn);

        JLabel searchLbl = new JLabel("Search Title:");
        searchLbl.setBounds(180, 120, 100, 25);
        add(searchLbl);
        searchField = new JTextField();
        searchField.setBounds(270, 120, 120, 25);
        add(searchField);
        JButton searchBtn = new JButton("Search");
        searchBtn.setBounds(400, 120, 80, 25);
        add(searchBtn);

        displayArea = new JTextArea();
        JScrollPane scroll = new JScrollPane(displayArea);
        scroll.setBounds(30, 170, 420, 180);
        add(scroll);

        // Button actions
        addBtn.addActionListener(e -> {
            String title = titleField.getText();
            String author = authorField.getText();
            if (title.isEmpty() || author.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please fill in all fields!");
                return;
            }
            books.add(new Book(title, author));
            titleField.setText("");
            authorField.setText("");
            JOptionPane.showMessageDialog(this, "Book added successfully!");
        });

        viewBtn.addActionListener(e -> {
            displayArea.setText("");
            if (books.isEmpty()) {
                displayArea.setText("No books available.");
            } else {
                for (Book b : books) {
                    displayArea.append(b.title + " by " + b.author + "\n");
                }
            }
        });

        searchBtn.addActionListener(e -> {
            String search = searchField.getText().toLowerCase();
            displayArea.setText("");
            boolean found = false;
            for (Book b : books) {
                if (b.title.toLowerCase().contains(search)) {
                    displayArea.append("Found: " + b.title + " by " + b.author + "\n");
                    found = true;
                }
            }
            if (!found) displayArea.setText("Book not found!");
        });

        setVisible(true);
    }

    public static void main(String[] args) {
        new LibraryApp();
    }
}
