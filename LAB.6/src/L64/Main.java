package L64;

public class Main {
    public static void main(String[] args) {
        MathCalculable mc = new MathFunc(); // Правильно

        double base = 2.0;
        double exponent = 3.0;
        double resultPow = mc.pow(base, exponent);
        System.out.printf("Число %.2f в степени %.2f равно %.2f%n", base, exponent, resultPow);

        double real = 3.0;
        double imaginary = 4.0;
        double resultModulus = mc.modulus(real, imaginary);
        System.out.printf("Модуль комплексного числа (%.2f + %.2fi) равен %.2f%n", real, imaginary, resultModulus);

        double radius = 5.0;
        double resultCircumference = ((MathFunc) mc).circumference(radius);
        System.out.printf("Длина окружности с радиусом %.2f равна %.2f%n", radius, resultCircumference);

        // Ошибка: нельзя создать экземпляр интерфейса
        // MathCalculable mc2 = new MathCalculable(); // Неверно
    }
}

