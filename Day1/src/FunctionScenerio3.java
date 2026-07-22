import java.util.Scanner;

public class FunctionScenerio3 {
    public FunctionScenerio3() {
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Length of Rectangle");
        int length = sc.nextInt();
        System.out.println("Enter Breadth of Rectangle");
        int breadth = sc.nextInt();
        int ans = areaRect(length, breadth);
        System.out.println("Area of Rectangle is " + ans);
    }

    public static int areaRect(int length, int breadth) {
        int area = length * breadth;
        return area;
    }
}
