import java.util.Scanner;
public class IfConditionDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter your HSC percentge");
        double per=sc.nextDouble();
        if(per>=35.0)
        {
            System.out.println("congratulations");
            System.out.println("Pass");

        }
    }
}
