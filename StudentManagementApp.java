import java.util.ArrayList;
import java.util.Scanner;

public class StudentManagementApp {

    public static void main(String[] args) {

        ArrayList<Student> students = new ArrayList<>();
        Scanner sc = new Scanner(System.in);
        int choice = 0;

        do {
            try {
            System.out.println("\n---Student Management System---");
            System.out.println("1. Add student into database");
            System.out.println("2. View All students");
            System.out.println("3. Search student by Id");
            System.out.println("4. Update student Data");
            System.out.println("5. Delete student from database");
            System.out.println("6. Exit from database");

            choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1:
                    System.out.println("Enter Student Id:");
                    int id = Integer.parseInt(sc.nextLine());
                    if (id <= 0) {
                        System.out.println("Id must be greater than 0");
                    } else {
                        boolean isexist = false;
                        for (Student s : students) {
                            if (s.getId() == id) {
                                System.out.println("Id already exists.");
                                isexist = true;
                                break;
                            }
                        }
                        if (!isexist) {
                            System.out.println("Enter Student Name: ");
                            String name = sc.nextLine();

                            System.out.println("Enter Student Course");
                            String course = sc.nextLine();

                            double cgpa = 0.0;
                            while (true) {
                                System.out.println("Enter Student Cgpa: ");
                                cgpa = Double.parseDouble(sc.nextLine());
                                if (cgpa >= 0.0 && cgpa <= 10.0) {
                                    break;
                                }
                                System.out.println("Invalid Cgpa! Must be between 0.0 and 10.0");
                            }

                            students.add(new Student(id, name, course, cgpa));
                        }
                    }
                    break;

                case 2:
                    if (students.isEmpty()) {
                        System.out.println("No Student Found");
                    } else {
                        for (Student s : students) {
                            System.out.println(s);
                        }
                    }
                    break;

                case 3:
                    System.out.println("Enter Student Id:");
                    int searchId = Integer.parseInt(sc.nextLine());

                    boolean isexist = false;
                    for (Student s : students) {
                        if (s.getId() == searchId) {
                            System.out.println(s);
                            isexist = true;
                            break;
                        }
                    }
                    if (!isexist) {
                        System.out.println("Student not found.");
                    }
                    break;

                case 4 : System.out.println("Enter Student Id:");
                int choose = Integer.parseInt(sc.nextLine());

                boolean ischoose = false;
                for(Student s : students){
                    if(s.getId() == choose){
                        System.out.println("What you want to change");
                        System.out.println("1. Name, 2. Course, 3. Cgpa");
                        int fieldchoice = Integer.parseInt(sc.nextLine());
                        switch(fieldchoice){
                            case 1 : System.out.println("Enter Student Name: ");
                            String upname = sc.nextLine();
                            System.out.println("Name updated");
                            s.setName(upname);
                            break;

                            case 2 : System.out.println("Enter Student Course: ");
                            String upcourse = sc.nextLine();
                            System.out.println("Course updated");
                            s.setCourse(upcourse);
                            break;

                            case 3 : double upcgpa = 0.0;
                            while(true){
                                System.out.println("Enter Student Cgpa: ");
                                upcgpa = Double.parseDouble(sc.nextLine());
                                if(upcgpa >= 0.0 && upcgpa <= 10.0){
                                    break;
                                }
                                System.out.println("Invalid Cgpa! Must be between 0.0 and 10.0");
                            }
                            s.setCgpa(upcgpa);
                            System.out.println("Cgpa updated");
                            break;

                            default : System.out.println("Invalid update choice!");
                        }
                        ischoose = true;
                        break;
                }
            }
            if(!ischoose){
                System.out.println("Student id not found.");
            }

            break;

            case 5 : System.out.println("Enter Student Id: ");
            int delId = Integer.parseInt(sc.nextLine());
            boolean removed = students.removeIf(s-> s.getId() == delId);
            if(removed){
                System.out.println("Student deleted succesfully.");
            } else {
                System.out.println("Student Id not found.");
            }
            break;

            case 6 : System.out.println("Exiting Student Management System....");
            break;
            default : System.out.println("Invalid choice! Please choose 1 to 6");
            }
        } catch (NumberFormatException e){
            System.out.println("Invalid input! Please enter valid numeric values.");
        }
        } while (choice != 6);
    
        sc.close();
    }
}
