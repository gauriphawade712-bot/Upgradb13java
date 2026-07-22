import java.util.Scanner;

public class distance1{
    public distance1() {
    }

    public static void main(String[] args) {

        meters();
    }

    public static void meters() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter km");
        int km = sc.nextInt();
         int meters = km*100;
        System.out.println("final ans is  " +meters);
    }
}