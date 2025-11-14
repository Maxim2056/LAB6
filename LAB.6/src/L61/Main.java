package L61;

public class Main {
    public static void main(String[] args) {
        MovableRectangle rectangle = new MovableRectangle(0, 0, 10, 5);
        System.out.println("Initial Position: " + rectangle);

        rectangle.moveUp();
        rectangle.moveRight();
        System.out.println("After Moving Up and Right: " + rectangle);

        rectangle.moveDown();
        rectangle.moveLeft();
        System.out.println("After Moving Down and Left: " + rectangle);
    }
}

