package L65;

public class Main {
    public static void main(String[] args) {
        StringManipulator manipulator = new StringManipulatorImpl();

        String testString = "Hello, World!";

        int characterCount = manipulator.countCharacters(testString);
        String oddPositionChars = manipulator.getOddPositionCharacters(testString);
        String invertedString = manipulator.invertString(testString);

        System.out.println("Количество символов: " + characterCount);
        System.out.println("Символы на нечетных позициях: " + oddPositionChars);
        System.out.println("Инвертированная строка: " + invertedString);
    }
}

