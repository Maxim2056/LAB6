package L67;

public class Main {
    public static void main(String[] args) {
        Printable[] printables = new Printable[] {
                new Magazine("National Geographic"),
                new Magazine("Time"),
                new Book("To Kill a Mockingbird"),  // Assuming Book class implements Printable
                new Magazine("Vogue"),
                new Book("1984")  // Assuming Book class implements Printable
        };

        System.out.println("Список журналов:");
        Magazine.printMagazines(printables);
    }
}

