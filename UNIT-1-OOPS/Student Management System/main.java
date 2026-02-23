import java.io.*;
import java.util.*;
public class Main {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter the number of students: ");
        int n= sc.nextInt();
        
        student s[] = new student[n];
        for(int i=0; i<n; i++){
            System.out.println("Enter the details of Student "+(i+1));
            System.out.println("Enter the Roll no: ");
	    System.out.println("Enter the Year: ");
	    System.out.println("Enter the DOB: ");
 	    System.out.println("Enter the Name: ");
	    System.out.println("Enter the degree: ");
	    System.out.println("Enter the Department: ");
	    int a= sc.nextInt();
	    int b= sc.nextInt();   
            sc.nextLine();
	    String c= sc.nextLine();
	    
	    String d= sc.nextLine();
	    String e= sc.nextLine();
	    String f= sc.nextLine();
            s[i]= new student(a,b,c,d,e,f);
        }
        System.out.println("Student Details");
        for(int i=0; i<n; i++){
            s[i].display();
        }
        
    }
}