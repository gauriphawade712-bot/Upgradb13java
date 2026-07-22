import java.util.Scanner;
public class Salary {
    public static void main(String[] args){
      Scanner sc=new Scanner(System.in);
      System.out.println("salary of employee");
      int salary =sc.nextInt();
      if (salary>=100000){
          System.out.println("Excellent");
      }
      else if (salary >= 75000) {
          System.out.println("very good");
      }
      else if (salary >= 50000) {
          System.out.println("good");
      }
      else if (salary >= 25000) {
          System.out.println("acceptable");
      }
      else{
          System.out.println("poor");
      }
    }
}
