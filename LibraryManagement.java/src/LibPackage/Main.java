package LibPackage;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        MyLibrary library = new MyLibrary();
        int choice;

        System.out.println("========= 📖 Welcome to Library Management System 📖 =========\n");

        do {
            System.out.println("1. Add Book");
            System.out.println("2. View Books");
            System.out.println("3. Add Student");
            System.out.println("4. View Students");
            System.out.println("5. Issue Book");
            System.out.println("6. Return Book");
            System.out.println("7. Delete Book");
            System.out.println("8. Exit");
            System.out.print("Enter your choice: ");

            try {
                choice = sc.nextInt();
                sc.nextLine(); // consume newline

                switch (choice) {
                    case 1 -> library.addBook();
                    case 2 -> library.viewBooks();
                    case 3 -> library.addStudent();
                    case 4 -> library.viewStudents();
                    case 5 -> library.issueBook();
                    case 6 -> library.returnBook();
                    case 7 -> library.deleteBook();
                    case 8 -> System.out.println("👋 Exiting... Thank you!");
                    default -> System.out.println("❌ Invalid choice! Try again.\n");
                }

            } catch (Exception e) {
                System.out.println("❌ Please enter a valid number.\n");
                sc.nextLine();
                choice = 0;
            }

        } while (choice != 8);

        sc.close();
    }
}
