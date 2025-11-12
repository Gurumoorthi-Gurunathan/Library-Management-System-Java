package LibPackage;

import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;

public class MyLibrary {
    private ArrayList<Book> books = new ArrayList<>();
    private ArrayList<Student> students = new ArrayList<>();
    private Scanner sc = new Scanner(System.in);

    private int nextBookId = 1;
    private int nextStudentId = 1;

    // Add new book
    public void addBook() {
        try {
            System.out.print("Enter Book Title: ");
            String title = sc.nextLine();

            System.out.print("Enter Author Name: ");
            String author = sc.nextLine();

            System.out.print("Enter Quantity: ");
            int quantity = sc.nextInt();
            sc.nextLine(); // consume newline

            Book book = new Book(nextBookId++, title, author, quantity);
            books.add(book);
            System.out.println("✅ Book added successfully!\n");
        } catch (InputMismatchException e) {
            System.out.println("❌ Invalid input! Please enter correct values.\n");
            sc.nextLine(); // clear invalid input
        }
    }

    // View all books
    public void viewBooks() {
        if (books.isEmpty()) {
            System.out.println("No books available.\n");
        } else {
            System.out.println("\n📚 List of Books:");
            for (Book b : books) {
                b.displayBookInfo();
            }
            System.out.println();
        }
    }

    // Add new student
    public void addStudent() {
        System.out.print("Enter Student Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Course: ");
        String course = sc.nextLine();

        Student student = new Student(nextStudentId++, name, course);
        students.add(student);
        System.out.println("✅ Student added successfully!\n");
    }

    // View all students
    public void viewStudents() {
        if (students.isEmpty()) {
            System.out.println("No students registered.\n");
        } else {
            System.out.println("\n🎓 List of Students:");
            for (Student s : students) {
                s.displayInfo();
            }
            System.out.println();
        }
    }

    // Issue book to student
    public void issueBook() {
        try {
            System.out.print("Enter Book ID to issue: ");
            int bookId = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter Student ID: ");
            int studentId = sc.nextInt();
            sc.nextLine();

            Book foundBook = null;
            for (Book b : books) {
                if (b.getId() == bookId) {
                    foundBook = b;
                    break;
                }
            }

            Student foundStudent = null;
            for (Student s : students) {
                if (s.id == studentId) {
                    foundStudent = s;
                    break;
                }
            }

            if (foundBook == null || foundStudent == null) {
                System.out.println("❌ Invalid Book ID or Student ID.\n");
                return;
            }

            if (foundBook.getQuantity() > 0) {
                foundBook.setQuantity(foundBook.getQuantity() - 1);
                System.out.println("✅ Book '" + foundBook.getTitle() + "' issued to " + foundStudent.name + ".\n");
            } else {
                System.out.println("❌ Book is out of stock!\n");
            }
        } catch (InputMismatchException e) {
            System.out.println("❌ Please enter valid numbers.\n");
            sc.nextLine();
        }
    }

    // Return a book
    public void returnBook() {
        try {
            System.out.print("Enter Book ID to return: ");
            int bookId = sc.nextInt();
            sc.nextLine();

            Book foundBook = null;
            for (Book b : books) {
                if (b.getId() == bookId) {
                    foundBook = b;
                    break;
                }
            }

            if (foundBook != null) {
                foundBook.setQuantity(foundBook.getQuantity() + 1);
                System.out.println("✅ Book returned successfully!\n");
            } else {
                System.out.println("❌ Book ID not found!\n");
            }
        } catch (InputMismatchException e) {
            System.out.println("❌ Invalid input.\n");
            sc.nextLine();
        }
    }

    // Delete book
    public void deleteBook() {
        try {
            System.out.print("Enter Book ID to delete: ");
            int bookId = sc.nextInt();
            sc.nextLine();

            Book bookToRemove = null;
            for (Book b : books) {
                if (b.getId() == bookId) {
                    bookToRemove = b;
                    break;
                }
            }

            if (bookToRemove != null) {
                books.remove(bookToRemove);
                System.out.println("✅ Book deleted successfully!\n");
            } else {
                System.out.println("❌ Book not found.\n");
            }
        } catch (InputMismatchException e) {
            System.out.println("❌ Invalid input.\n");
            sc.nextLine();
        }
    }
}
