import java.util.ArrayList;
import java.util.Scanner;

public class StudentManagementApp {

    public static void main(String[] args) {

        ArrayList<Student> students = new ArrayList<>();

        Scanner sc = new Scanner(System.in);

        System.out.println("How many Students you want: ");
        int count = Integer.parseInt(sc.nextLine());

        for(int i=0; i<count; i++) {

            System.out.println("Enter Student' Id: ");
            int id = Integer.parseInt(sc.nextLine());

            System.out.println("Enter Student' Name:");
            String name = sc.nextLine();

            System.out.println("Enter Student' Course: ");
            String course = sc.nextLine();

            System.out.println("Enter Student' Cgpa: ");
            double cgpa = Double.parseDouble(sc.nextLine());

            students.add(new Student(id, name, course, cgpa));

        }

        for(Student s : students){
            if(s.getCgpa() > 8.0){
                System.out.println(s);
            }

        }

        sc.close();
    }
}