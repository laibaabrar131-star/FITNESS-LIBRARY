import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

//TASK 01: Interface 
interface LibraryService {
    void borrowBook();
    double calculateFine();
}

//TASK 02: Inheritance 
abstract class Member {
    String memberName;
    int borrowedBooks;

    public Member(String name, int books) {
        this.memberName = name;
        this.borrowedBooks = books;
    }
}

class StudentMember extends Member implements LibraryService {
    public StudentMember(String name, int books) { super(name, books); }
    public void borrowBook() { System.out.println("Student borrowing book..."); }
    
    @Override
    public double calculateFine() {
        return borrowedBooks * 2.0; // $2 per book
    }
}

class TeacherMember extends Member implements LibraryService {
    public TeacherMember(String name, int books) { super(name, books); }
    public void borrowBook() { System.out.println("Teacher borrowing book..."); }
    
    @Override
    public double calculateFine() {
        return borrowedBooks * 1.0; // $1 per book
    }
}

class GuestMember extends Member implements LibraryService {
    public GuestMember(String name, int books) { super(name, books); }
    public void borrowBook() { System.out.println("Guest borrowing book..."); }
    
    @Override
    public double calculateFine() {
        return borrowedBooks * 5.0; // $5 per book
    }
}
//TASK 03: GUI Application
public class LibraryApp extends JFrame {
    private JTextField nameField, bookField;
    private JComboBox<String> typeBox;
    private JTextArea outputArea;

    public LibraryApp() {
        // Frame Settings
        setTitle("Library Management System");
        setSize(450, 450);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        // 1. Input Panel
        JPanel inputPanel = new JPanel(new GridLayout(3, 2, 10, 10));
        inputPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        inputPanel.add(new JLabel("Member Name:"));
        nameField = new JTextField();
        inputPanel.add(nameField);

        inputPanel.add(new JLabel("Books Borrowed:"));
        bookField = new JTextField();
        inputPanel.add(bookField);

        inputPanel.add(new JLabel("Member Type:"));
        typeBox = new JComboBox<>(new String[]{"Student", "Teacher", "Guest"});
        inputPanel.add(typeBox);

        // 2. Button Panel
        JPanel buttonPanel = new JPanel();
        JButton processBtn = new JButton("Calculate Fine & Process");
        buttonPanel.add(processBtn);

        // 3. Output Panel
        outputArea = new JTextArea(10, 30);
        outputArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(outputArea);
        
        // Add to Frame
        add(inputPanel, BorderLayout.NORTH);
        add(buttonPanel, BorderLayout.CENTER);
        add(scrollPane, BorderLayout.SOUTH);

        // Button Action
        processBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                processData();
            }
        });

        setVisible(true);
    }

    private void processData() {
        try {
            String name = nameField.getText();
            int books = Integer.parseInt(bookField.getText());
            String type = (String) typeBox.getSelectedItem();

            // Polymorphism using Interface Reference
            LibraryService service;

            if (type.equals("Student")) {
                service = new StudentMember(name, books);
            } else if (type.equals("Teacher")) {
                service = new TeacherMember(name, books);
            } else {
                service = new GuestMember(name, books);
            }

            service.borrowBook(); // Interface method
            double fine = service.calculateFine(); // Interface method

            // Display Output
            outputArea.setText(" RECEIPT \n");
            outputArea.append("Name: " + name + "\n");
            outputArea.append("Member Type: " + type + "\n");
            outputArea.append("Books: " + books + "\n");
            outputArea.append("Total Fine: $" + fine + "\n");
            outputArea.append("------------------");

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Please enter a valid number for books!");
        }
    }

    public static void main(String[] args) {
        new LibraryApp();
    }
}