import java.util.ArrayList;

public class Student {
    private String name;
    private ArrayList<Double> grades;



    Student(String name) {
        this.name = name;
        this.grades = new ArrayList<>();
    }


    public void addGrade(double grade) {
        if (grade < 1 || grade > 5) {
            System.out.println("Invalid grade. Please enter a value between 1 and 5.");
            return;
        }
        grades.add(grade);
    }

    public double getAverage() {
        if (grades.isEmpty()) {
            return 0;
        }
        double sum = 0;
        for (double grade : grades) {
            sum += grade;
        }
        return sum / grades.size();
    }

    public String getName() {
        return name;
    }

    @Override
    public String toString() {
        return String.format("%s | Grades: %s | Avg: %.2f |",
                name,
                grades.toString(),
                getAverage());
    }
}

