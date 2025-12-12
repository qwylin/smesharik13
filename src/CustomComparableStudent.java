class CustomComparableStudent implements Comparable<CustomComparableStudent> {
    private int iDNumber;
    private String name;
    private double gpa;
    private int age;

    public CustomComparableStudent(int iDNumber, String name, double gpa, int age) {
        this.iDNumber = iDNumber;
        this.name = name;
        this.gpa = gpa;
        this.age = age;
    }

    // Собственная логика сравнения: сначала по GPA (убывание), затем по возрасту (возрастание)
    @Override
    public int compareTo(CustomComparableStudent other) {
        // Сначала сравниваем по GPA (в порядке убывания)
        int gpaComparison = Double.compare(other.gpa, this.gpa);
        if (gpaComparison != 0) {
            return gpaComparison;
        }

        // Если GPA равны, сравниваем по возрасту (в порядке возрастания)
        return Integer.compare(this.age, other.age);
    }

    @Override
    public String toString() {
        return "Student{ID=" + iDNumber + ", name='" + name +
                "', GPA=" + gpa + ", age=" + age + "}";
    }
}