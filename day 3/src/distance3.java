
import java.util.Scanner;

public class distance3 {
    public distance3() {
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter km");
        int km= sc.nextInt();
        int temp = metres(km);
        System.out.println("final temperature is " + temp);
    }

    public static int metres( int km) {
        int metres = km*100;
        return metres;
    }
}
