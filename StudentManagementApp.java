import java.util.ArrayList;
import java.util.Scanner;

public class StudentManagementApp {

    public static void main(String[] args) {

        ArrayList<Student> students = new ArrayList<>();

        Scanner sc = new Scanner(System.in);

        System.out.println("How many Students you want: ");
        int count = Integer.parseInt(sc.nextLine());

        for(int i=0; i<count; i++) {

            System.out.println("Enter Student Id: ");
            int id = Integer.parseInt(sc.nextLine());

            System.out.println("Enter Student Name:");
            String name = sc.nextLine();

            System.out.println("Enter Student Course: ");
            String course = sc.nextLine();

            System.out.println("Enter Student Cgpa: ");
            double cgpa = Double.parseDouble(sc.nextLine());

            students.add(new Student(id, name, course, cgpa));

        }

        System.out.println("Enter Student SearchId: ");
        int searchId = Integer.parseInt(sc.nextLine());

        boolean found = false;

        for(Student s : students){
            if(s.getId() == searchId) {
                System.out.println(s);
                found = true;
                break;
            }
        }
        if(!found){
            System.out.println("Student id not found.");
        }

        System.out.println("Enter Id that you want to delete: ");
        int deleteId = Integer.parseInt(sc.nextLine());

        boolean removed = students.removeIf(s -> s.getId() == deleteId);

        if(removed){
            System.out.println(students);
            System.out.println("Deleted Successfully.");
        } else {
            System.out.println("Student Id not found.");
        }
        sc.close();
    }
}