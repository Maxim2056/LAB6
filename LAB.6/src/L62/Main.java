package L62;

public class Main {
    public static void main(String[] args) {
        MovablePoint topLeft = new MovablePoint(0, 10, 1, 1);
        MovablePoint bottomRight = new MovablePoint(5, 0, 1, 1);
        MovableRectangle rectangle = new MovableRectangle(topLeft, bottomRight);

        System.out.println("Initial position: " + rectangle);

        rectangle.moveUp();
        System.out.println("After moving up: " + rectangle);

        rectangle.moveDown();
        rectangle.moveDown();
        System.out.println("After moving down twice: " + rectangle);

        rectangle.moveLeft();
        System.out.println("After moving left: " + rectangle);

        rectangle.moveRight();
        rectangle.moveRight();
        System.out.println("After moving right twice: " + rectangle);
    }
}

