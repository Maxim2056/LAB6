package L66;

public class ProcessStrings implements StringManipulator {

    @Override
    public int countCharacters(String s) {
        return s.length();
    }

    @Override
    public String getOddPositionCharacters(String s) {
        StringBuilder oddChars = new StringBuilder();
        for (int i = 0; i < s.length(); i++) {
            if (i % 2 == 0) { // Индексы 0, 2, 4 — это нечетные позиции в терминах пользователя
                oddChars.append(s.charAt(i));
            }
        }
        return oddChars.toString();
    }

    @Override
    public String invertString(String s) {
        return new StringBuilder(s).reverse().toString();
    }
}

