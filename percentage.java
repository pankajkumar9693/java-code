import java.util.Scanner;

public class percentage {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);

        System.out.println("Enter marks for 5 subjects (out of 100):");

        System.out.print("Subject 1: ");
        int m1 = s.nextInt();

        System.out.print("Subject 2: ");
        int m2 = s.nextInt();

        System.out.print("Subject 3: ");
        int m3 = s.nextInt();

        System.out.print("Subject 4: ");
        int m4 = s.nextInt();

        System.out.print("Subject 5: ");
        int m5 = s.nextInt();

        // Calculate total and percentage
        int totalMarks = m1 + m2 + m3 + m4 + m5;
        float percentage = (totalMarks / 500.0f) * 100;

        System.out.println("Total Marks: " + totalMarks + " / 500");
        System.out.println("Percentage: " + percentage + "%");

        s.close();
    }
}

//short code
/*import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.println("Enter 5 marks:");

        int total = s.nextInt() + s.nextInt() + s.nextInt() + s.nextInt() + s.nextInt();
        float per = total / 5.0f;

        System.out.println("Total: " + total);
        System.out.println("Percentage: " + per + "%");
    }
}  */