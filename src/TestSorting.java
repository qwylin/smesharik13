public class TestSorting {

    // Сортировка вставками для массива студентов по iDNumber
    public static void insertionSort(Student[] students) {
        for (int i = 1; i < students.length; i++) {
            Student current = students[i];
            int j = i - 1;

            // Сдвигаем элементы, которые больше текущего
            while (j >= 0 && students[j].getIDNumber() > current.getIDNumber()) {
                students[j + 1] = students[j];
                j--;
            }
            students[j + 1] = current;
        }
    }

    public static void main(String[] args) {
        // Создаем массив студентов
        Student[] students = {
                new Student(105, "Ани Мнацаканян", 4.2),
                new Student(102, "Мария Девичева", 3.8),
                new Student(107, "Петр Сидоров", 4.8),
                new Student(101, "Юлия Чукавина", 3.9),
                new Student(103, "Сергей Смирнов", 4.1)
        };

        System.out.println("До сортировки:");
        for (Student student : students) {
            System.out.println(student);
        }

        // Сортируем массив
        insertionSort(students);

        System.out.println("\nПосле сортировки вставками по ID:");
        for (Student student : students) {
            System.out.println(student);
        }
    }
}