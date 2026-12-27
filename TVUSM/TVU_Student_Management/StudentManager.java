import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.text.Normalizer;
/**
 * Write a description of class StudentManager here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */


public class StudentManager
{
    private ArrayList<Student> students;

    // Constructor
    private CodeManager codeManager;

    public StudentManager()
    {
        students = new ArrayList<Student>();
        codeManager = new CodeManager();
    }

    // Generate automatic student ID
    private String generateStudentID(
        String educationCode,
        String studyFormCode,
        String majorCode,
        int admissionYear)
    {
        String prefix = educationCode
                      + studyFormCode
                      + majorCode
                      + String.format("%02d", admissionYear % 100);

        int maxSequence = 0;

        // Find the highest existing sequence number
        for (Student student : students) {

            String id = student.getStudentID();

            if (id.startsWith(prefix)) {

                int sequence = Integer.parseInt(
                    id.substring(6, 9)
                );

                if (sequence > maxSequence) {
                    maxSequence = sequence;
                }
            }
        }

        int nextSequence = maxSequence + 1;

        if (nextSequence > 999) {
            return null;
        }

        return prefix + String.format("%03d", nextSequence);
    }

    // ADD STUDENT WITH AUTOMATIC ID
    
    public boolean addStudent(
        String education,
        String studyForm,
        int admissionYear,
        String fullName,
        String dateOfBirth,
        String gender,
        String phone,
        String major,
        String className,
        double gpa,
        long tuitionFee)
    {
        String educationCode =
            codeManager.getEducationCode(education);

        String studyFormCode =
            codeManager.getStudyFormCode(studyForm);

        String majorCode =
            codeManager.getMajorCode(major);

        if (educationCode == null) {
            System.out.println("Invalid education!");
            return false;
        }

        if (studyFormCode == null) {
            System.out.println("Invalid study form!");
            return false;
        }

        if (majorCode == null) {
            System.out.println("Major does not exist!");
            return false;
        }

        if (admissionYear < 2000 || admissionYear > 2099) {
            System.out.println("Invalid admission year!");
            return false;
        }

        String studentID = generateStudentID(
            educationCode,
            studyFormCode,
            majorCode,
            admissionYear
        );

        if (studentID == null) {
            System.out.println("Student ID limit reached!");
            return false;
        }

        // Automatically generate student email
        String email = studentID + "@st.tvu.edu.vn";

        Student student = new Student(
            studentID,
            fullName,
            dateOfBirth,
            gender,
            phone,
            email,
            major,
            className,
            gpa,
            tuitionFee
        );

        students.add(student);

        System.out.println("Student added successfully!");
        System.out.println("Generated Student ID: " + studentID);
        System.out.println("Generated Email: " + email);

        return true;
    }


    // DISPLAY ALL STUDENTS
    public void displayAllStudents()
    {
        if (students.isEmpty()) {
            System.out.println("Student list is empty!");
            return;
        }

        System.out.println("===== STUDENT LIST =====");

        for (Student student : students) {
            student.displayInfo();
        }

        System.out.println("Total students: " + students.size());
    }

    // FIND STUDENT BY ID
    public Student findStudentByID(String studentID)
    {
        for (Student student : students) {

            if (student.getStudentID().equals(studentID)) {
                return student;
            }
        }

        return null;
    }
    
    // Normalize text for searching
    private String normalizeText(String value)
    {
        if (value == null) {
            return "";
        }

        String result = value.trim().toLowerCase();

        result = Normalizer.normalize(
            result,
            Normalizer.Form.NFD
        );

        result = result.replaceAll("\\p{M}", "");
        result = result.replace('đ', 'd');

        return result;
    }
    
    // Search students by ID
    public ArrayList<Student> searchStudentsByID(String keyword)
    {
        ArrayList<Student> result = new ArrayList<Student>();

        if (keyword == null || keyword.trim().isEmpty()) {
            return result;
        }

        for (Student student : students) {

            if (student.getStudentID().contains(keyword.trim())) {
                result.add(student);
            }
        }

        return result;
    }
    
    // Search students by name
    public ArrayList<Student> searchStudentsByName(String keyword)
    {
        ArrayList<Student> result = new ArrayList<Student>();

        if (keyword == null || keyword.trim().isEmpty()) {
            return result;
        }

        String searchKey = normalizeText(keyword);

        for (Student student : students) {

            String studentName = normalizeText(
                student.getFullName()
            );

            if (studentName.contains(searchKey)) {
                result.add(student);
            }
        }

        return result;
    }
    
    // Filter students by major
    public ArrayList<Student> filterByMajor(String major)
    {
        ArrayList<Student> result = new ArrayList<Student>();

        String searchMajor = normalizeText(major);

        for (Student student : students) {

            if (normalizeText(student.getMajor()).equals(searchMajor)) {
                result.add(student);
            }
        }
    
        return result;
    }
    
    // Filter students by education level
    public ArrayList<Student> filterByEducation(String education)
    {
        ArrayList<Student> result = new ArrayList<Student>();

        String educationCode = codeManager.getEducationCode(education);

        if (educationCode == null) {
            return result;
        }

        for (Student student : students) {

            if (student.getEducationLevelCode().equals(educationCode)) {
                result.add(student);
            }
        }

        return result;
    }
    
    // Filter students by study form
    public ArrayList<Student> filterByStudyForm(String studyForm)
    {
        ArrayList<Student> result = new ArrayList<Student>();

        String studyFormCode = codeManager.getStudyFormCode(studyForm);

        if (studyFormCode == null) {
            return result;
        }

        for (Student student : students) {

            if (student.getStudyFormCode().equals(studyFormCode)) {
                result.add(student);
            }
        }

        return result;
    }
    
    // Filter students by academic status
    public ArrayList<Student> filterByAcademicStatus(String status)
    {
        ArrayList<Student> result = new ArrayList<Student>();

        String searchStatus = normalizeText(status);

        for (Student student : students) {

            if (normalizeText(student.getAcademicStatus()).equals(searchStatus)) {
                result.add(student);
            }
        }

        return result;
    }
    
    // Filter students by GPA range
    public ArrayList<Student> filterByGPA(double minGPA, double maxGPA)
    {
        ArrayList<Student> result = new ArrayList<Student>();

        if (minGPA < 0 || maxGPA > 4 || minGPA > maxGPA) {
            System.out.println("Invalid GPA range!");
            return result;
        }

        for (Student student : students) {

            double gpa = student.getGPA();

            if (gpa >= minGPA && gpa <= maxGPA) {
                result.add(student);
            }
        }

        return result;
    }
    
    // Sort students
    public ArrayList<Student> getSortedStudents(
        String sortBy,
        boolean ascending)
    {
        ArrayList<Student> result =
            new ArrayList<Student>(students);

        if (!sortBy.equalsIgnoreCase("name") &&
            !sortBy.equalsIgnoreCase("gpa") &&
            !sortBy.equalsIgnoreCase("id")) {

            System.out.println("Invalid sorting option!");
            return result;
        }

        Collections.sort(result, new Comparator<Student>() {

            public int compare(Student s1, Student s2)
            {
                int comparison = 0;

                if (sortBy.equalsIgnoreCase("name")) {

                    String name1 = normalizeText(s1.getFullName());
                    String name2 = normalizeText(s2.getFullName());

                    comparison = name1.compareTo(name2);
                }

                else if (sortBy.equalsIgnoreCase("gpa")) {

                    comparison = Double.compare(
                        s1.getGPA(),
                        s2.getGPA()
                    );
                }

                else if (sortBy.equalsIgnoreCase("id")) {

                    comparison = s1.getStudentID().compareTo(
                        s2.getStudentID()
                    );
                }

                return ascending
                    ? comparison
                    : -Integer.signum(comparison);
            }
        });

        return result;
    }
    
    // Display search or filter results
    public void displayStudentList(ArrayList<Student> list)
    {
        if (list == null || list.isEmpty()) {
            System.out.println("No students found!");
            return;
        }

        System.out.println("===== STUDENT RESULTS =====");

        for (Student student : list) {
            student.displayInfo();
        }

        System.out.println("Total results: " + list.size());
    }

    // UPDATE STUDENT
    public boolean updateStudent(
        String studentID,
        String fullName,
        String phone,
        String className,
        double gpa)
    {
        Student student = findStudentByID(studentID);

        if (student == null) {
            System.out.println("Student not found!");
            return false;
        }

        if (fullName == null || fullName.trim().isEmpty()) {
            System.out.println("Invalid student name!");
            return false;
        }

        if (gpa < 0 || gpa > 4) {
            System.out.println("Invalid GPA!");
            return false;
        }

        student.setFullName(fullName);
        student.setPhone(phone);
        student.setClassName(className);
        student.setGPA(gpa);

        System.out.println("Student updated successfully!");
        return true;
    }

    // DELETE STUDENT
    public boolean deleteStudent(String studentID)
    {
        Student student = findStudentByID(studentID);

        if (student == null) {
            System.out.println("Student not found!");
            return false;
        }

        students.remove(student);

        System.out.println("Student deleted successfully!");
        return true;
    }

    // GET STUDENT COUNT
    public int getStudentCount()
    {
        return students.size();
    }

    // CHECK STUDENT EXISTS
    public boolean studentExists(String studentID)
    {
        return findStudentByID(studentID) != null;
    }
    
    public boolean addMajor(String major, String code)
    {
        return codeManager.addMajor(major, code);
    }

    public void displayMajors()
    {
        codeManager.displayMajors();
    }
}