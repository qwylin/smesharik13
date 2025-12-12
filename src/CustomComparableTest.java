import java.util.Arrays;

public class CustomComparableTest {
    public static void main(String[] args) {
        CustomComparableStudent[] students = {
                new CustomComparableStudent(101, "Анна", 4.2, 20),
                new CustomComparableStudent(102, "Петр", 4.2, 19),
                new CustomComparableStudent(103, "Мария", 4.5, 21),
                new CustomComparableStudent(104, "Иван", 3.9, 22),
                new CustomComparableStudent(105, "Ольга", 4.5, 20)
        };

        System.out.println("До сортировки:");
        for (CustomComparableStudent student : students) {
            System.out.println(student);
        }

        // Используем стандартную сортировку Arrays.sort(), которая использует compareTo()
        Arrays.sort(students);

        System.out.println("\nПосле сортировки (сначала по GPA убывание, затем по возрасту возрастание):");
        for (CustomComparableStudent student : students) {
            System.out.println(student);
        }
    }
}