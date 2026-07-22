import java.util.Scanner;

public class scenerio2 {
    public scenerio2() {
    }

    public static void main(String[] args) {
        double temp = fahreniet();
        System.out.println("final temperture is " + temp);
    }

    public static double fahreniet() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter celcius");
        double celcius = sc.nextInt();
        double fahreneit = (celcius*1.8)+32;
        return fahreneit;
    }
}
