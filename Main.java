package librarymanagement;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("====================================");
        System.out.println("     LIBRARY MANAGEMENT SYSTEM");
        System.out.println("====================================");

        while (true) {

            System.out.println("\n1. Add Book");
            System.out.println("2. View All Books");
            System.out.println("3. Search Book");
            System.out.println("4. Issue Book");
            System.out.println("5. Return Book");
            System.out.println("6. Delete Book");
            System.out.println("7. Exit");

            System.out.print("\nEnter Your Choice: ");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.println("Add Book Selected");
                    break;

                case 2:
                    System.out.println("View All Books Selected");
                    break;

                case 3:
                    System.out.println("Search Book Selected");
                    break;

                case 4:
                    System.out.println("Issue Book Selected");
                    break;

                case 5:
                    System.out.println("Return Book Selected");
                    break;

                case 6:
                    System.out.println("Delete Book Selected");
                    break;

                case 7:
                    System.out.println("Thank You for Using Library System!");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid Choice! Try Again.");
            }
        }
    }
}