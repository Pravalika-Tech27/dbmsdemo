package java_programs;
import java.util.Scanner;
public class read_input {
        public static void main(String []argus){
            Scanner sc =new Scanner(System.in);
            System.out.println("Enter your sub1 marks");
            int sub1=sc.nextInt();
            System.out.println("Enter your sub2 marks");
            double sub2=sc.nextDouble();
            System.out.println("Enter your sub3 marks");
            double sub3=sc.nextDouble();
            double Total_marks = sub1+sub2+sub3;
            System.out.println(Total_marks);
        }
    }

