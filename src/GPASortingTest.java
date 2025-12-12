public class GPASortingTest {
    public static void main(String[] args) {
        Student[] students = {
                new Student(101, "Ани Мнацаканян", 3.9),
                new Student(102, "Мария Петрова", 3.8),
                new Student(103, "Сергей Смирнов", 4.1),
                new Student(104, "Ольга Чукавина", 4.5),
                new Student(105, "Иван Иванов", 4.2)
        };

        System.out.println("До сортировки по GPA:");
        for (Student student : students) {
            System.out.println(student);
        }

        SortingStudentsByGPA sorter = new SortingStudentsByGPA();
        sorter.quickSort(students, 0, students.length - 1);

        System.out.println("\nПосле быстрой сортировки по GPA (убывание):");
        for (Student student : students) {
            System.out.println(student);
        }
    }
}