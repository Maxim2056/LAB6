package L64;

public class MathFunc implements MathCalculable {

    @Override
    public double pow(double base, double exponent) {
        return Math.pow(base, exponent);
    }

    @Override
    public double modulus(double real, double imaginary) {
        return Math.sqrt(real * real + imaginary * imaginary);
    }

    // Метод для вычисления длины окружности
    public double circumference(double radius) {
        return 2 * PI * radius;
    }
}

