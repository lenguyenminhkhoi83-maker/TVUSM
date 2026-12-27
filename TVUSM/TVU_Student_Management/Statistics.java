
/**
 * Write a description of class Statistics here.
 *
 * @author 
 * @version (a version number or a date)
 */
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/**
 * Class Statistics - Bao cao thong ke sinh vien va hoc phi
 */
public class Statistics
{
    private StudentManager studentManager;
    private TuitionManager tuitionManager;

    public Statistics(StudentManager studentManager, TuitionManager tuitionManager)
    {
        this.studentManager = studentManager;
        this.tuitionManager = tuitionManager;
    }

    // Lay danh sach tat ca sinh vien thong qua ham co san cua StudentManager (khong sua code cu)
    private ArrayList<Student> getStudents()
    {
        return studentManager.filterByGPA(0.0, 4.0);
    }

    // 1. Thong ke tong quan sinh vien va GPA
    public void displayStudentOverview()
    {
        ArrayList<Student> list = getStudents();
        System.out.println("===== STUDENT STATISTICS =====");

        if (list.isEmpty()) {
            System.out.println("No students available for statistics!");
            return;
        }

        double totalGPA = 0;
        double maxGPA = list.get(0).getGPA();
        double minGPA = list.get(0).getGPA();
        Student topStudent = list.get(0);

        for (Student s : list) {
            double gpa = s.getGPA();
            totalGPA += gpa;
            if (gpa > maxGPA) {
                maxGPA = gpa;
                topStudent = s;
            }
            if (gpa < minGPA) {
                minGPA = gpa;
            }
        }

        double avgGPA = totalGPA / list.size();

        System.out.println("Total Students: " + list.size());
        System.out.printf("Average GPA: %.2f%n", avgGPA);
        System.out.printf("Highest GPA: %.2f (%s - %s)%n",
                maxGPA, topStudent.getFullName(), topStudent.getStudentID());
        System.out.printf("Lowest GPA: %.2f%n", minGPA);
    }

    // 2. Thong ke xep loai hoc luc theo GPA (thang diem 4.0)
    public void displayAcademicRankStatistics()
    {
        ArrayList<Student> list = getStudents();
        System.out.println("===== ACADEMIC RANK STATISTICS =====");

        if (list.isEmpty()) {
            System.out.println("No students available!");
            return;
        }

        int excellent = 0; // >= 3.6
        int good = 0;      // 3.2 - 3.59
        int fair = 0;      // 2.5 - 3.19
        int average = 0;   // 2.0 - 2.49
        int weak = 0;      // < 2.0

        for (Student s : list) {
            double gpa = s.getGPA();
            if (gpa >= 3.6) {
                excellent++;
            } else if (gpa >= 3.2) {
                good++;
            } else if (gpa >= 2.5) {
                fair++;
            } else if (gpa >= 2.0) {
                average++;
            } else {
                weak++;
            }
        }

        System.out.println("Xuat sac (>= 3.6): " + excellent);
        System.out.println("Gioi (3.2 - 3.59): " + good);
        System.out.println("Kha (2.5 - 3.19): " + fair);
        System.out.println("Trung binh (2.0 - 2.49): " + average);
        System.out.println("Yeu (< 2.0): " + weak);
    }

    // 3. Thong ke so luong sinh vien theo nganh
    public void displayMajorStatistics()
    {
        ArrayList<Student> list = getStudents();
        System.out.println("===== STUDENTS BY MAJOR =====");

        if (list.isEmpty()) {
            System.out.println("No students available!");
            return;
        }

        HashMap<String, Integer> countByMajor = new HashMap<String, Integer>();
        for (Student s : list) {
            String major = s.getMajor();
            countByMajor.put(major, countByMajor.getOrDefault(major, 0) + 1);
        }

        for (Map.Entry<String, Integer> entry : countByMajor.entrySet()) {
            System.out.println(entry.getKey() + ": " + entry.getValue() + " student(s)");
        }
    }

    // 4. Thong ke hoc phi
    public void displayTuitionStatistics()
    {
        ArrayList<Student> list = getStudents();
        System.out.println("===== TUITION STATISTICS =====");

        if (list.isEmpty()) {
            System.out.println("No students available!");
            return;
        }

        long totalExpected = 0;
        long totalPaid = 0;
        long totalRemaining = 0;
        int fullyPaidCount = 0;
        int owingCount = 0;

        for (Student s : list) {
            String id = s.getStudentID();
            long fee = s.getTuitionFee();
            long paid = tuitionManager.getTotalPaid(id);
            long remaining = Math.max(fee - paid, 0);

            totalExpected += fee;
            totalPaid += paid;
            totalRemaining += remaining;

            if (remaining == 0) {
                fullyPaidCount++;
            } else {
                owingCount++;
            }
        }

        System.out.println("Total Expected Tuition: " + totalExpected + " VND");
        System.out.println("Total Collected Tuition: " + totalPaid + " VND");
        System.out.println("Total Remaining Debt: " + totalRemaining + " VND");
        System.out.println("Fully Paid Students: " + fullyPaidCount);
        System.out.println("Students Owing Tuition: " + owingCount);
    }

    // 5. In bao cao tong hop
    public void displayFullReport()
    {
        displayStudentOverview();
        System.out.println();
        displayAcademicRankStatistics();
        System.out.println();
        displayMajorStatistics();
        System.out.println();
        displayTuitionStatistics();
    }
}