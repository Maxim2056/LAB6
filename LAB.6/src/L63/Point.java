package L63;

public class Point {
    private double x; // Координаты точки
    private double y; // Координаты точки
    private double speed; // Скорость точки

    // Параметризованный конструктор
    public Point(double x, double y, double speed) {
        this.x = x;
        this.y = y;
        this.speed = speed;
    }

    // Метод для преобразования числовых значений в строку
    public String toString() {
        return String.format("Point[x=%.2f, y=%.2f, speed=%.2f]", x, y, speed);
    }

    // Методы получения значений
    public double getSpeed() {
        return speed;
    }

    // Метод для проверки равенства скоростей
    public boolean SpeedTest(Point other) {
        return this.speed == other.getSpeed();
    }
}

