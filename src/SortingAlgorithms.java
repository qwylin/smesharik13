public class SortingAlgorithms {

    // Обобщенная сортировка выбором
    public static void selectionSort(Comparable[] list) {
        int min;
        Comparable temp;

        for (int index = 0; index < list.length - 1; index++) {
            min = index;
            for (int scan = index + 1; scan < list.length; scan++) {
                if (list[scan].compareTo(list[min]) < 0) {
                    min = scan;
                }
            }
            // Обмен элементов
            temp = list[min];
            list[min] = list[index];
            list[index] = temp;
        }
    }

    // Тестирование обобщенной сортировки
    public static void main(String[] args) {
        Student[] students = {
                new Student(105, "Лунтик", 4.2),
                new Student(102, "Кузя", 3.8),
                new Student(101, "Совунья", 4.5)
        };

        System.out.println("До обобщенной сортировки:");
        for (Student student : students) {
            System.out.println(student);
        }

        selectionSort(students);

        System.out.println("\nПосле обобщенной сортировки выбором:");
        for (Student student : students) {
            System.out.println(student);
        }
    }
}