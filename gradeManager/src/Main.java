import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

    Scanner scanner = new Scanner(System.in);
    GradeManager manager = new GradeManager();
    int choice = -1;

        System.out.println("============================");
        System.out.println("   Student Grade Manager    ");
        System.out.println("============================");

        while (choice != 5) {
            System.out.println("1. Add Student");
            System.out.println("2. Show All Students");
            System.out.println("3. Class average");
            System.out.println("4. Class overview");
            System.out.println("5. Quit");

            System.out.println("Enter your choice: ");
            if (!scanner.hasNextInt()) {
                System.out.println("Please enter a number between 1 and 5.");
                scanner.nextLine();
                continue;
            }
            choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1 -> addStudent(scanner,manager);
                case 2 -> manager.listAllStudents();
                case 3 -> System.out.printf("Class average is %.2f%n",manager.getClassAverage());
                case 4 -> manager.printStats();
                case 5 -> System.out.println("Goodbye!");
                default -> System.out.println("Invalid choice. Please enter 1-5");
            }
        }

        scanner.close();


    }
    static void addStudent(Scanner scanner,GradeManager manager){
        System.out.println("Enter Student Name: ");
        String name = scanner.nextLine().trim();

        if(name.isEmpty()){
            System.out.println("Name cannot be empty.");
            return;
        }
        if(manager.studentExist(name)) {
            System.out.println("A student named \"" + name + "\" already exists.");
            return;
        }

        Student student = new Student(name);

        System.out.println("How many grades to enter?");
        if (!scanner.hasNextInt()) {
            System.out.println("Invalid number.");
            scanner.nextLine();
            return;
        }

        int count = scanner.nextInt();
        scanner.nextLine();

        if (count <= 0) {
            System.out.println("Please enter at least one grade");
            return;
        }

        for (double i = 0; i < count; i++) {
            System.out.printf("Grade %.0f: ", i+1);
            if (!scanner.hasNextDouble()) {
                System.out.println("Invalid grade - skipping.");
                scanner.nextLine();
                continue;
            }
            double grade = scanner.nextDouble();
            scanner.nextLine();
            student.addGrade(grade);
        }

        manager.addStudent(student);
    }
}