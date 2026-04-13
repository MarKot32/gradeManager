import java.util.ArrayList;

public class GradeManager {

    private ArrayList<Student> students = new ArrayList<>();

    public GradeManager() {
        this.students = new ArrayList<>();
    }


    public void addStudent(Student student){
        students.add(student);
        System.out.println("Student \\" + student.getName() + "\\"+" has been added");
    }
    public void listAllStudents(){
        if(students.isEmpty()){
            System.out.println("No students found.");
            return;
        }
        System.out.println("\n*** All students ***");
        System.out.println("-".repeat(70));
        for(Student s : students){
            System.out.println(s);
        }
        System.out.println();
    }
    public double getClassAverage(){
        if(students.isEmpty()) return 0;

        double total = 0;
        for(Student s : students){
            total += s.getAverage();
        }
        return total/students.size();
    }
    public Student getHighestGrade(){
        if (students.isEmpty()) return null;
        Student best = students.get(0);
        for(Student s : students){
            if(s.getAverage() > best.getAverage()){
                best = s;
            }
        }
        return best;
    }
    public Student getLowestGrade(){
        if (students.isEmpty()) return null;
        Student worst = students.get(0);
        for(Student s : students){
            if(s.getAverage() < worst.getAverage()){
                worst = s;
            }
        }
        return worst;
    }
    public void printStats(){
        if(students.isEmpty()){
            System.out.println("No students to summarize.");
            return;
        }

        Student best = getHighestGrade();
        Student worst = getLowestGrade();

        System.out.println("\n*** Class Summary ***");
        System.out.printf("Total students: %d%n", students.size());
        System.out.printf("Class Average: %.2f%n", getClassAverage());
        System.out.printf("Highest avg: %s (%.2f)%n", best.getName(), best.getAverage());
        System.out.printf("Lowest avg: %s (%.2f)", worst.getName(), worst.getAverage());
        System.out.println();
    }

    public boolean studentExist(String name){
        for(Student s : students){
            if(s.getName().equals(name)) return true;
        }
        return false;
    }

    public ArrayList<Student> getStudents(){
        return students;
    }
}
