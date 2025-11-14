package L68;

public class Main {
    public static void main(String[] args) {
        Printable[] printables = new Printable[] {
                new Magazine("National Geographic"),
                new Magazine("Time"),
                new Book("To Kill a Mockingbird"),
                new Magazine("Vogue"),
                new Book("1984")
        };

        System.out.println("Список журналов:");
        Magazine.printMagazines(printables);

        System.out.println("\nСписок книг:");
        Book.printBooks(printables);
    }
}


