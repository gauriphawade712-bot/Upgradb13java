/*package Day13;

import java.util.Scanner;

public class Nestedwhile {
    public static void main(String [] args){
        int i=1;
        while(i<=3){
            int j=1;
            while(j<=4){
                System.out.println("sheep"+i+j);
                j++;
            }
            i++;
        }
    }


}*/


//sum of digits till it reduces to a single digit

import java.util.Scanner;

public class Nestedwhile {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter a number");
        int n = sc.nextInt();
        while (n > 9) {
        int sum = 0;
        int rem;
        while (n > 0) {
            rem = n % 10;
            sum = sum + rem;//sum+=rem
            n = n / 10;
        }
        n = sum;
    }
        System.out.println("sum of all digits is " +n);
    }

}