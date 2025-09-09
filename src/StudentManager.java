import java.util.Arrays;

public class StudentManager {
    private Student[] students;

    public int getStudents() {
        return Student.getCntStudent();
    }
    
    public Student getTopAverageGrade() {
        Student st = null;
        double max = 2;
        for (Student student : students) {
            double averageGrade = student.calculateAverageGrade();
            if (max < averageGrade) {
                max = averageGrade;
                st = student;
            }
        }
        return st;
    }
    public Student getBottomAverageGrade() {
        Student st = null;
        double min = 5;
        for (Student student : students) {
            double averageGrade = student.calculateAverageGrade();
            if (min < averageGrade) {
                min = averageGrade;
                st = student;
            }

        }
        return st;
    }
    public double getAllAverageGrade() {
        int cnt = 0;
        double amountPoint = 0;
        for (Student student : students) {
            amountPoint += student.calculateAverageGrade();
            cnt++;
        }
        return amountPoint / cnt;
    }

    public Student[] getSuitableStudent(double threshold) {
        int cnt = 0;
        Student[] arr = new Student[Student.getCntStudent()];
        for (Student student : students) {
            if (student.calculateAverageGrade() >= threshold) {
                arr[cnt] = student;
                cnt++;
            }
        }
        return Arrays.copyOfRange(arr, 0, cnt);
    }

    public Student[] getSortedArrayStudent() {
        Student[] arrStudent = new Student[Student.getCntStudent()];
        for (int i = 0; i < arrStudent.length - 1; i++) {
            int minIndex = i;
            for (int j = i + 1; j < arrStudent.length; j++) {
                if (arrStudent[j].calculateAverageGrade() < arrStudent[minIndex].calculateAverageGrade()) {
                    minIndex = j;
                }
            }
            if (minIndex != i) {
                Student temp = arrStudent[minIndex];
                arrStudent[minIndex] = arrStudent[i];
                arrStudent[i] = temp;
            }
        }
        return arrStudent;
    }
}
