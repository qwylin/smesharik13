import java.util.Comparator;

class SortingStudentsByGPA implements Comparator<Student> {

    @Override
    public int compare(Student s1, Student s2) {
        // Сортировка по убыванию GPA
        return Double.compare(s2.getGPA(), s1.getGPA());
    }

    // Быстрая сортировка
    public void quickSort(Student[] students, int low, int high) {
        if (low < high) {
            int pi = partition(students, low, high);
            quickSort(students, low, pi - 1);
            quickSort(students, pi + 1, high);
        }
    }

    private int partition(Student[] students, int low, int high) {
        Student pivot = students[high];
        int i = low - 1;

        for (int j = low; j < high; j++) {
            if (compare(students[j], pivot) > 0) {
                i++;
                // Меняем местами
                Student temp = students[i];
                students[i] = students[j];
                students[j] = temp;
            }
        }

        // Меняем местами pivot
        Student temp = students[i + 1];
        students[i + 1] = students[high];
        students[high] = temp;

        return i + 1;
    }
}