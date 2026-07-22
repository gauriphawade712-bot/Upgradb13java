import java.util.Scanner;

public class FunctionScenerio2 {
    public FunctionScenerio2() {
    }

    public static void main(String[] args) {
        int ans = areaRect();
        System.out.println("Area of Rectangle is " + ans);
    }

    public static int areaRect() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Length of Rectangle");
        int length = sc.nextInt();
        System.out.println("Enter Breadth of Rectangle");
        int breadth = sc.nextInt();
        int area = length * breadth;
        return area;
    }
}
