import java.util.Arrays;
import java.util.List;

public class MergeSortTest {
    public static void main(String[] args) {
        // Первый список студентов
        List<Student> list1 = Arrays.asList(
                new Student(101, "Мария Карьева", 3.9),
                new Student(103, "Дана Хабалова", 4.1),
                new Student(105, "Иван Иванов", 4.2)
        );

        // Второй список студентов
        List<Student> list2 = Arrays.asList(
                new Student(102, "Петр Петров", 3.8),
                new Student(104, "Екатерина Агеева", 4.5),
                new Student(106, "Екатерина Волкова", 4.3)
        );

        System.out.println("Первый список:");
        for (Student student : list1) {
            System.out.println(student);
        }

        System.out.println("\nВторой список:");
        for (Student student : list2) {
            System.out.println(student);
        }

        // Сортируем каждый список
        List<Student> sorted1 = MergeSorter.mergeSort(list1);
        List<Student> sorted2 = MergeSorter.mergeSort(list2);

        // Объединяем отсортированные списки
        List<Student> merged = MergeSorter.mergeSortedLists(sorted1, sorted2);

        System.out.println("\nОбъединенный отсортированный список:");
        for (Student student : merged) {
            System.out.println(student);
        }
    }
}