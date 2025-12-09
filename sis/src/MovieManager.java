import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;

public class MovieManager {
    private ArrayList<Movie<?>> movies;
    private int nextId;
    private Scanner scanner;

    public MovieManager(Scanner scanner) {
        this.movies = new ArrayList<>();
        this.nextId = 1;
        this.scanner = scanner;
        loadMoviesFromFile("movies.txt");
    }

    public void loadMoviesFromFile(String filename) {
        try (BufferedReader br = new BufferedReader(new FileReader(filename))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",", 2);
                if (parts.length >= 2) {
                    String name = parts[0].trim();
                    String producer = parts[1].trim();
                    // Assuming name is String for file loading
                    addMovie(name, producer);
                }
            }
            System.out.println("Movies loaded from file.");
        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }
    }

    public void addMovie(String name, String producer) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Movie name cannot be empty");
        }
        Movie<String> newMovie = new Movie<>(nextId++, name, producer);
        movies.add(newMovie);
        System.out.println("Successfully added: " + name);
    }

    // Overloaded method to support Integer names if needed
    public void addMovie(Integer name, String producer) {
        Movie<Integer> newMovie = new Movie<>(nextId++, name, producer);
        movies.add(newMovie);
        System.out.println("Successfully added: " + name);
    }

    private void renumberMovies() {
        for (int i = 0; i < movies.size(); i++) {
            movies.get(i).setId(i + 1);
        }
        nextId = movies.size() + 1;
    }

    public void removeMovie() {
        if (movies.isEmpty()) {
            System.out.println("The list is empty.");
            return;
        }

        System.out.println("\n Remove Options");
        System.out.println("1. Delete by ID");
        System.out.println("2. Delete by Movie Name");
        System.out.println("3. Delete by Producer");
        System.out.print("Select an option (1-3): ");

        String choice = scanner.nextLine();
        Movie<?> movieToRemove = null;

        if (choice.equals("1")) {
            System.out.print("Enter ID to delete: ");
            try {
                int searchId = Integer.parseInt(scanner.nextLine());
                movieToRemove = movies.stream()
                        .filter(m -> m.getId() == searchId)
                        .findFirst()
                        .orElse(null);
            } catch (NumberFormatException e) {
                System.out.println("Invalid ID format.");
                return;
            }
        } else if (choice.equals("2")) {
            System.out.print("Enter Movie Name to delete: ");
            String searchName = scanner.nextLine();
            movieToRemove = movies.stream()
                    .filter(m -> String.valueOf(m.getName()).equalsIgnoreCase(searchName))
                    .findFirst()
                    .orElse(null);
        } else if (choice.equals("3")) {
            System.out.print("Enter Producer to delete: ");
            String searchProducer = scanner.nextLine();
            movieToRemove = movies.stream()
                    .filter(m -> m.getProducer().equalsIgnoreCase(searchProducer))
                    .findFirst()
                    .orElse(null);
        } else {
            System.out.println("Invalid option.");
            return;
        }

        if (movieToRemove != null) {
            movies.remove(movieToRemove);
            System.out.println("Removed: " + movieToRemove.getName());

            renumberMovies();
            System.out.println("IDs have been reordered.");

        } else {
            System.out.println("Movie not found.");
        }
    }

    public void printList(List<Movie<?>> listToPrint) {
        List<Movie<?>> data = (listToPrint != null) ? listToPrint : this.movies;

        if (data.isEmpty()) {
            System.out.println("No movies found.");
        } else {
            System.out.println("\nMovie List (" + data.size() + " items)");
            for (Movie<?> m : data) {
                System.out.println(m);
            }
        }
    }

    public void sortByName() {
        List<Movie<?>> sortedList = new ArrayList<>(movies);
        sortedList.sort((m1, m2) -> String.valueOf(m1.getName()).compareToIgnoreCase(String.valueOf(m2.getName())));
        System.out.println("\n[Sorted by Name]");
        printList(sortedList);
    }

    public void sortByProducer() {
        List<Movie<?>> sortedList = new ArrayList<>(movies);
        sortedList.sort((m1, m2) -> m1.getProducer().compareToIgnoreCase(m2.getProducer()));
        System.out.println("\n[Sorted by Producer]");
        printList(sortedList);
    }

    public void filterByName() {
        System.out.print("Enter name (or part) to search: ");
        String query = scanner.nextLine().toLowerCase();
        List<Movie<?>> filtered = movies.stream()
                .filter(m -> String.valueOf(m.getName()).toLowerCase().contains(query))
                .collect(Collectors.toList());
        System.out.println("\n[Filtered by Name: '" + query + "']");
        printList(filtered);
    }

    public void filterByProducer() {
        System.out.print("Enter producer (or part) to search: ");
        String query = scanner.nextLine().toLowerCase();
        List<Movie<?>> filtered = movies.stream()
                .filter(m -> m.getProducer().toLowerCase().contains(query))
                .collect(Collectors.toList());
        System.out.println("\n[Filtered by Producer: '" + query + "']");
        printList(filtered);
    }
}
