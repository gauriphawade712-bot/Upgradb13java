import java.util.Scanner;

public class scenerio1{
    public scenerio1() {
    }

    public static void main(String[] args) {

        fahrenheit();
    }

    public static void fahrenheit() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter celcius");
        double celcius = sc.nextInt();
        double fahrenheit = (celcius*1.8)+32;
        System.out.println("final ans is  " +fahrenheit);
    }
}
