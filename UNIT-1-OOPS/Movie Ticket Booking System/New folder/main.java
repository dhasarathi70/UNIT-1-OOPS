import java.util.*;


public class Main {
    public static void main(String[] args) {

        Scanner s = new Scanner(System.in);

        System.out.print("Enter number of movies : ");
        int n = s.nextInt();
        s.nextLine();

        Movie[] m = new Movie[n];

        
        for (int i = 0; i < n; i++) {
            System.out.println("Enter details of Movie " + (i + 1));

            System.out.print("Enter Movie ID : ");
            int a = s.nextInt();
            s.nextLine();

            System.out.print("Enter Movie Name : ");
            String b = s.nextLine();

            System.out.print("Enter Show Time : ");
            String c = s.nextLine();

            System.out.print("Enter Ticket Price : ");
            int d = s.nextInt();
            s.nextLine();

            m[i] = new Movie(a,b,c,d);
        }
        System.out.println("Movie Details");
        for (int i = 0; i < n; i++) {
            m[i].display();
        }
    }
}
