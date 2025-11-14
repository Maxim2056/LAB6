package L63;

public class Main {
    public static void main(String[] args) {
        Point point1 = new Point(1.0, 2.0, 5.0);
        Point point2 = new Point(3.0, 4.0, 5.0);
        Point point3 = new Point(5.0, 6.0, 4.0);

        System.out.println(point1);
        System.out.println(point2);
        System.out.println(point3);

        // Проверка скоростей
        if (point1.SpeedTest(point2)) {
            System.out.println("Точки 1 и 2 имеют одинаковую скорость.");
        } else {
            System.out.println("Точки 1 и 2 имеют разные скорости.");
        }

        if (point1.SpeedTest(point3)) {
            System.out.println("Точки 1 и 3 имеют одинаковую скорость.");
        } else {
            System.out.println("Точки 1 и 3 имеют разные скорости.");
        }
    }
}

