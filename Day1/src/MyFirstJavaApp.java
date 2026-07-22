
public class MyFirstJavaApp {
    public MyFirstJavaApp() {
    }

    public static void main(String[] args) {
        area(5);
        area(7);
        area(9);
        area(13);
    }

    public static void area(int radius) {
        double area = 3.14 * (double)radius * (double)radius;
        System.out.println("Area of Circle having radius " + radius + " is " + area);
    }
}

