import java.util.*;
import java.util.stream.*;

class Student {
    private String name;
    private int grade;

    public Student(String name, int grade) {
        this.name = name;
        this.grade = grade;
    }

    public String getName() { return name; }

    public int getGrade() { return grade; }
}

public class GroupStudentsByGrade {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<Student> students = new ArrayList<>();

        System.out.print("Сколько студентов?: ");
        int n = sc.nextInt();
        sc.nextLine();

        for (int i = 0; i < n; i++) {
            System.out.print("Имя студента #" + (i + 1) + ": ");
            String name = sc.nextLine();
            System.out.print("Оценка (целое число): ");
            int grade = sc.nextInt();
            sc.nextLine();
            students.add(new Student(name, grade));
        }

        Map<Integer, List<Student>> byGrade =
                students.stream()
                        .collect(Collectors.groupingBy(Student::getGrade));

        for (Map.Entry<Integer, List<Student>> entry : byGrade.entrySet()) {
            System.out.println("\nОценка: " + entry.getKey());
            System.out.println("Студенты:");
            for (Student s : entry.getValue()) {
                System.out.println(" - " + s.getName());
            }
        }
    }
}
