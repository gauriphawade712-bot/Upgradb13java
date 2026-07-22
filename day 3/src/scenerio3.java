import java.util.Scanner;

public class scenerio3 {
    public scenerio3() {
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter celcius");
        double celcius = sc.nextInt();
        double temp = fahreneit(celcius);
        System.out.println("final temperature is " + temp);
    }

    public static double fahreneit( double celcius) {
        double faherneit = (celcius*1.8)+32;
        return faherneit;
    }
}
