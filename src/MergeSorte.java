import java.util.ArrayList;
import java.util.List;

class MergeSorter {

    // Метод для объединения двух отсортированных списков
    public static List<Student> mergeSortedLists(List<Student> list1, List<Student> list2) {
        List<Student> merged = new ArrayList<>();
        int i = 0, j = 0;

        // Сливаем два отсортированных списка
        while (i < list1.size() && j < list2.size()) {
            if (list1.get(i).compareTo(list2.get(j)) < 0) {
                merged.add(list1.get(i));
                i++;
            } else {
                merged.add(list2.get(j));
                j++;
            }
        }

        // Добавляем оставшиеся элементы
        while (i < list1.size()) {
            merged.add(list1.get(i));
            i++;
        }

        while (j < list2.size()) {
            merged.add(list2.get(j));
            j++;
        }

        return merged;
    }

    // Полная сортировка слиянием для одного списка
    public static List<Student> mergeSort(List<Student> students) {
        if (students.size() <= 1) {
            return students;
        }

        int mid = students.size() / 2;
        List<Student> left = mergeSort(students.subList(0, mid));
        List<Student> right = mergeSort(students.subList(mid, students.size()));

        return mergeSortedLists(left, right);
    }
}