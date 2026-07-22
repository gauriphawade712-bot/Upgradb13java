import java.util.Scanner;
public class simpleinterest1 {
    public static void main(String[] args){
        int base=10;
        int height =20;
      double ans= area(base,height);
      System.out.println("area of triangle"+ans);

    }
        public static double area(int base ,int height){
       double area=0.5*(base*height);
       return area;
        }

}
