import java.util.Scanner;

public class elseifv18 {
    public static void main(String[] args) {
        int age;
        System.out.println("Enter your age");
        Scanner sc = new Scanner(System.in);
        age = sc.nextInt();
        switch(age){
            case 18:
                System.out.println("you are going to become an adult!");
                break;
            case 23:
                System.out.println("you are going join a job!");
                break;
            case 68:
                System.out.println("you are going to get retired!");
                break;
            default:
                System.out.println("Enjoy your life");
        }
        System.out.println("thanks for using my java code!");

       /*
       if (age>56) {
       System.out.println("you are experienced");
   }
   else if(age>64) {

           System.out.println("you are semi-exprienced!");
       }
   else if(age>36) {

        System.out.println("you are semi exprienced");
     }
   else{

           System.out.println("you are not experienced");
        }
        */
    }
}