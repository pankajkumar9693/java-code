import java.util.Scanner;
public class questionpractice {
    public static void main( String[] args) {
//question 1
       // int a = 2;
       // int b = 3;
    //    int sum = a + b;
       // System.out.println(sum);

//question 2
        //float marka = 80;
        //float markb = 75;
        //float markc = 95;
       // float cgp = (marka + markb + markc)/30;
       // System.out.println(cgp);
//question 3
        //System.out.println("what is your name");
        //Scanner sc = new Scanner(System.in);
       // String name = sc.next();
        //System.out.println("hello" + "have a good day!");
// question 5
       /* System.out.println("Enter your number");
        Scanner sc = new Scanner(System.in);
        System.out.println(sc.hasNext()); */

        //question 4

        /*import java.util.Scanner;

        public class Main {
            public static void main(String[] args) { */
                Scanner sc = new Scanner(System.in);

                System.out.print("Enter distance in kilometers: ");
                double kilometers = sc.nextDouble();

                double miles = kilometers * 0.621371;

                System.out.println(kilometers + " km = " + miles + " miles");

                sc.close();

    }
}
