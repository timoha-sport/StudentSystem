public class Student extends Person {
    private static int cntStudent = 0;
    private int[] grades;

    public Student(String name, int age, int[] grades) {
        super(name, age);
        this.grades = grades;
        cntStudent++;
    }

    public double calculateAverageGrade() {
        double sum = 0;
        for (int grade : grades) {
            sum += grade;
        }
        return sum / grades.length;
    }

    public static int getCntStudent() {
        return cntStudent;
    }
}
