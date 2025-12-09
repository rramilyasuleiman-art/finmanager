import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        MovieManager manager = new MovieManager(scanner);

        manager.addMovie("Inception", "Christopher Nolan");
        manager.addMovie("Avatar", "James Cameron");
        manager.addMovie("Pulp Fiction", "Quentin Tarantino");

        boolean running = true;
        while (running) {
            System.out.println("\n MOVIE LIBRARY MENU");
            System.out.println("1. Add a new movie");
            System.out.println("2. Remove a movie");
            System.out.println("3. Print entire list");
            System.out.println("4. Sort by Movie Name");
            System.out.println("5. Sort by Producer");
            System.out.println("6. Filter (Search) by Movie Name");
            System.out.println("7. Filter (Search) by Producer");
            System.out.println("0. Exit");
            System.out.print("Enter choice: ");

            String choice = scanner.nextLine();

            switch (choice) {
                case "1":
                    System.out.print("Enter Movie Name: ");
                    String name = scanner.nextLine();
                    System.out.print("Enter Producer Name: ");
                    String prod = scanner.nextLine();
                    try {
                        manager.addMovie(name, prod);
                    } catch (IllegalArgumentException e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                    break;
                case "2":
                    manager.removeMovie();
                    break;
                case "3":
                    manager.printList(null);
                    break;
                case "4":
                    manager.sortByName();
                    break;
                case "5":
                    manager.sortByProducer();
                    break;
                case "6":
                    manager.filterByName();
                    break;
                case "7":
                    manager.filterByProducer();
                    break;
                case "0":
                    System.out.println("Exiting program.");
                    running = false;
                    break;
                default:
                    System.out.println("Invalid choice, please try again.");
            }
        }
        scanner.close();
    }
}
