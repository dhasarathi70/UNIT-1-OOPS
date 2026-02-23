import java.io.*;
import java.util.*;

    public class Main {
    public static void main(String[] args) {
        Scanner s= new Scanner(System.in);
        System.out.println("Enter the number of books : ");
        int n= s.nextInt();
        
        Library[] l  = new Library[n];
        for(int i =0;i<n;i++){
            System.out.println("Enter the details of the Book "+(i+1));
            System.out.println("Enter the Book ID : ");
	    System.out.println("Enter the Book Name : ");
	    System.out.println("Enter the Author : ");
 	    System.out.println("Enter the Book's Category: ");
	    System.out.println("Book's Staus: ");
            int a = s.nextInt();
            s.nextLine();
            String b = s.nextLine();
            String c = s.nextLine();
            String d = s.nextLine();	
            l[i] = new Library (a,b,c,d);    
       }
       for(int i = 0;i<n;i++){
        l[i].display();
       }
   }
}
