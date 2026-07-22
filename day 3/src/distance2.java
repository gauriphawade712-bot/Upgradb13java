import java.util.Scanner;

public class distance2 {
    public distance2() {
    }

    public static void main(String[] args) {
        int dis = meters();
        System.out.println("distance is" + dis);
    }

    public static int meters() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter km");
        int km = sc.nextInt();
        int meters = km*100;
        return meters;
    }
}