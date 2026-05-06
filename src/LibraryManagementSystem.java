import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.List;

class Book {
    int id;
    String title;
    String author;
    boolean isBorrowed;

    public Book(int id, String title, String author, boolean isBorrowed) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.isBorrowed = isBorrowed;
    }
}

class Borrower {
    String name;
    int bookId;

    public Borrower(String name, int bookId) {
        this.name = name;
        this.bookId = bookId;
    }
}

public class LibraryManagementSystem extends JFrame {
    private List<Book> books = new ArrayList<>();
    private List<Borrower> borrowers = new ArrayList<>();
    private JTextArea textArea;
    private JTable table;
    private DefaultTableModel tableModel;

    public LibraryManagementSystem() {
        initializeBooks();
        createUI();
    }

    private void initializeBooks() {
        books.add(new Book(101, "Cinderella", "Charles Perrault", false));
        books.add(new Book(102, "Spongebob Squarepants", "Stephen Hillenburg", false));
        books.add(new Book(103, "The Very Hungry Caterpillar", "Eric Carle", false));
        books.add(new Book(104, "Goodnight Moon", "Margaret Wise Brown", false));
        books.add(new Book(105, "Where the Wild Things Are", "Maurice Sendak", false));
        books.add(new Book(106, "Green Eggs and Ham", "Dr. Seuss", false));
        books.add(new Book(107, "The Cat in the Hat", "Dr. Seuss", false));
        books.add(new Book(108, "Charlotte's Web", "E.B. White", false));
        books.add(new Book(109, "Harry Potter and the Sorcerer's Stone", "J.K. Rowling", false));
        books.add(new Book(110, "The Giving Tree", "Shel Silverstein", false));
        books.add(new Book(111, "Brown Bear, Brown Bear, What Do You See?", "Bill Martin Jr.", false));
        books.add(new Book(112, "The Snowy Day", "Ezra Jack Keats", false));
        books.add(new Book(113, "Don't Let the Pigeon Drive the Bus!", "Mo Willems", false));
        books.add(new Book(114, "The Tale of Peter Rabbit", "Beatrix Potter", false));
        books.add(new Book(115, "Curious George", "H.A. Rey", false));
        books.add(new Book(116, "The Polar Express", "Chris Van Allsburg", false));
        books.add(new Book(117, "If You Give a Mouse a Cookie", "Laura Numeroff", false));
        books.add(new Book(118, "The Little Engine That Could", "Watty Piper", false));
        books.add(new Book(119, "Madeline", "Ludwig Bemelmans", false));
        books.add(new Book(120, "Where's Spot?", "Eric Hill", false));
    }

    private void createUI() {
        setTitle("Children's Library Management System");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(800, 600);
        setLayout(new BorderLayout());

        JPanel buttonPanel = new JPanel(new GridLayout(1, 6, 5, 5));

        JButton addButton = new JButton("Add Book");
        JButton displayButton = new JButton("Display Books");
        JButton borrowButton = new JButton("Borrow Book");
        JButton returnButton = new JButton("Return Book");
        JButton searchButton = new JButton("Search Book");
        JButton exitButton = new JButton("Exit");

        buttonPanel.add(addButton);
        buttonPanel.add(displayButton);
        buttonPanel.add(borrowButton);
        buttonPanel.add(returnButton);
        buttonPanel.add(searchButton);
        buttonPanel.add(exitButton);

        textArea = new JTextArea();
        textArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(textArea);

        String[] columns = {"ID", "Title", "Author", "Status"};
        tableModel = new DefaultTableModel(columns, 0);
        table = new JTable(tableModel);
        JScrollPane tableScrollPane = new JScrollPane(table);

        JTabbedPane tabbedPane = new JTabbedPane();
        tabbedPane.addTab("Text View", scrollPane);
        tabbedPane.addTab("Table View", tableScrollPane);

        add(buttonPanel, BorderLayout.NORTH);
        add(tabbedPane, BorderLayout.CENTER);

        addButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                addBook();
            }
        });

        displayButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                displayBooks();
            }
        });

        borrowButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                borrowBook();
            }
        });

        returnButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                returnBook();
            }
        });

        searchButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                searchBook();
            }
        });

        exitButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                System.exit(0);
            }
        });
    }

    private void addBook() {
        JTextField idField = new JTextField();
        JTextField titleField = new JTextField();
        JTextField authorField = new JTextField();

        Object[] message = {
                "Book ID:", idField,
                "Title:", titleField,
                "Author:", authorField
        };

        int option = JOptionPane.showConfirmDialog(this, message, "Add Book", JOptionPane.OK_CANCEL_OPTION);
        if (option == JOptionPane.OK_OPTION) {
            try {
                int id = Integer.parseInt(idField.getText());
                String title = titleField.getText();
                String author = authorField.getText();

                if (title.isEmpty() || author.isEmpty()) {
                    JOptionPane.showMessageDialog(this, "Title and author cannot be empty!");
                    return;
                }

                books.add(new Book(id, title, author, false));
                textArea.append("Book added successfully!\n");
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Invalid ID format!");
            }
        }
    }

    private void displayBooks() {
        textArea.setText("");
        tableModel.setRowCount(0);

        if (books.isEmpty()) {
            textArea.setText("No books in the library.\n");
            return;
        }

        StringBuilder sb = new StringBuilder();
        sb.append(String.format("%-5s %-45s %-25s %-12s\n", "ID", "Title", "Author", "Status"));

        for (Book book : books) {
            String status = book.isBorrowed ? "Borrowed" : "Available";
            sb.append(String.format("%-5d %-45s %-25s %-12s\n",
                    book.id, book.title, book.author, status));

            tableModel.addRow(new Object[]{book.id, book.title, book.author, status});
        }
        textArea.setText(sb.toString());
    }

    private void borrowBook() {
        String bookIdStr = JOptionPane.showInputDialog(this, "Enter book ID to borrow:");
        if (bookIdStr == null) return;

        try {
            int bookId = Integer.parseInt(bookIdStr);
            Book foundBook = null;

            for (Book book : books) {
                if (book.id == bookId) {
                    foundBook = book;
                    break;
                }
            }

            if (foundBook == null) {
                JOptionPane.showMessageDialog(this, "Book not found!");
                return;
            }

            if (foundBook.isBorrowed) {
                JOptionPane.showMessageDialog(this, "Book is already borrowed!");
                return;
            }

            String borrowerName = JOptionPane.showInputDialog(this, "Enter borrower name:");
            if (borrowerName == null || borrowerName.isEmpty()) return;

            foundBook.isBorrowed = true;
            borrowers.add(new Borrower(borrowerName, bookId));
            textArea.append("Book borrowed successfully!\n");
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Invalid book ID!");
        }
    }

    private void returnBook() {
        String bookIdStr = JOptionPane.showInputDialog(this, "Enter book ID to return:");
        if (bookIdStr == null) return;

        try {
            int bookId = Integer.parseInt(bookIdStr);
            Book foundBook = null;

            for (Book book : books) {
                if (book.id == bookId) {
                    foundBook = book;
                    break;
                }
            }

            if (foundBook == null) {
                JOptionPane.showMessageDialog(this, "Book not found!");
                return;
            }

            if (!foundBook.isBorrowed) {
                JOptionPane.showMessageDialog(this, "Book was not borrowed!");
                return;
            }

            foundBook.isBorrowed = false;
            Borrower borrowerToRemove = null;

            for (Borrower borrower : borrowers) {
                if (borrower.bookId == bookId) {
                    borrowerToRemove = borrower;
                    break;
                }
            }

            if (borrowerToRemove != null) {
                borrowers.remove(borrowerToRemove);
            }

            textArea.append("Book returned successfully!\n");
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Invalid book ID!");
        }
    }

    private void searchBook() {
        String searchTerm = JOptionPane.showInputDialog(this, "Enter title or author to search:");
        if (searchTerm == null || searchTerm.isEmpty()) return;

        textArea.setText("");
        tableModel.setRowCount(0);

        boolean found = false;
        StringBuilder sb = new StringBuilder();

        for (Book book : books) {
            if (book.title.toLowerCase().contains(searchTerm.toLowerCase()) ||
                    book.author.toLowerCase().contains(searchTerm.toLowerCase())) {

                if (!found) {
                    sb.append(String.format("%-5s %-45s %-25s %-12s\n", "ID", "Title", "Author", "Status"));
                    found = true;
                }

                String status = book.isBorrowed ? "Borrowed" : "Available";
                sb.append(String.format("%-5d %-45s %-25s %-12s\n",
                        book.id, book.title, book.author, status));

                tableModel.addRow(new Object[]{book.id, book.title, book.author, status});
            }
        }

        if (!found) {
            textArea.setText("No books found with that title or author.\n");
        } else {
            textArea.setText(sb.toString());
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                new LibraryManagementSystem().setVisible(true);
            }
        });
    }
}