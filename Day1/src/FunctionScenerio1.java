import java.util.Scanner;

public class FunctionScenerio1 {
    public FunctionScenerio1() {
    }

    public static void main(String[] args) {

        areaRect();
    }

    public static void areaRect() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Length of Rectangle");
        int length = sc.nextInt();
        System.out.println("Enter Breadth of Rectangle");
        int breadth = sc.nextInt();
        int area = length * breadth;
        System.out.println("Area of Rectangle is " + area);
    }
}
