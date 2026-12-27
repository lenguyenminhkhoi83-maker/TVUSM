
/**
 * Write a description of class Student here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */


    
public class Student
{
    // Student information
    private String studentID;
    private String fullName;
    private String dateOfBirth;
    private String gender;
    private String phone;
    private String email;
    private String major;
    private String className;

    // Academic information
    private String academicStatus;
    private double gpa;

    // Tuition information
    private long tuitionFee;

    // Constructor
    public Student(String studentID, String fullName,
                   String dateOfBirth, String gender,
                   String phone, String email,
                   String major, String className,
                   double gpa, long tuitionFee)
    {
        if (!isValidStudentID(studentID)) {
            throw new IllegalArgumentException(
                "Invalid student ID. Must contain 9 digits."
            );
        }

        if (fullName == null || fullName.trim().isEmpty()) {
            throw new IllegalArgumentException(
                "Student name cannot be empty."
            );
        }

        if (gpa < 0 || gpa > 4) {
            throw new IllegalArgumentException(
                "GPA must be between 0 and 4."
            );
        }

        if (tuitionFee < 0) {
            throw new IllegalArgumentException(
                "Tuition fee cannot be negative."
            );
        }

        this.studentID = studentID;
        this.fullName = fullName;
        this.dateOfBirth = dateOfBirth;
        this.gender = gender;
        this.phone = phone;
        this.email = email;
        this.major = major;
        this.className = className;
        this.gpa = gpa;
        this.tuitionFee = tuitionFee;

        this.academicStatus = "Dang hoc";
    }

    // Validate student ID
    public boolean isValidStudentID(String id)
    {
        return id != null && id.matches("\\d{9}");
    }

    // Extract information from student ID
    public String getEducationLevelCode()
    {
        return studentID.substring(0, 1);
    }

    public String getStudyFormCode()
    {
        return studentID.substring(1, 2);
    }

    public String getMajorCode()
    {
        return studentID.substring(2, 4);
    }

    public int getAdmissionYear()
    {
        return 2000 + Integer.parseInt(
            studentID.substring(4, 6)
        );
    }

    public String getSequenceNumber()
    {
        return studentID.substring(6, 9);
    }

    public String getEducationLevel()
    {
        if (getEducationLevelCode().equals("1")) {
            return "Dai hoc";
        }

        return "Chua xac dinh";
    }

    public String getStudyForm()
    {
        if (getStudyFormCode().equals("1")) {
            return "Chinh quy";
        }

        return "Chua xac dinh";
    }

    // Getters
    public String getStudentID()
    {
        return studentID;
    }

    public String getFullName()
    {
        return fullName;
    }

    public String getDateOfBirth()
    {
        return dateOfBirth;
    }

    public String getGender()
    {
        return gender;
    }

    public String getPhone()
    {
        return phone;
    }

    public String getEmail()
    {
        return email;
    }

    public String getMajor()
    {
        return major;
    }

    public String getClassName()
    {
        return className;
    }

    public String getAcademicStatus()
    {
        return academicStatus;
    }

    public double getGPA()
    {
        return gpa;
    }

    public long getTuitionFee()
    {
        return tuitionFee;
    }

    // Setters
    public void setFullName(String fullName)
    {
        if (fullName != null && !fullName.trim().isEmpty()) {
            this.fullName = fullName;
        }
    }

    public void setPhone(String phone)
    {
        this.phone = phone;
    }

    public void setEmail(String email)
    {
        this.email = email;
    }

    public void setMajor(String major)
    {
        this.major = major;
    }

    public void setClassName(String className)
    {
        this.className = className;
    }

    public void setAcademicStatus(String status)
    {
        this.academicStatus = status;
    }

    public void setGPA(double gpa)
    {
        if (gpa >= 0 && gpa <= 4) {
            this.gpa = gpa;
        }
    }

    public void setTuitionFee(long tuitionFee)
    {
        if (tuitionFee >= 0) {
            this.tuitionFee = tuitionFee;
        }
    }

    // Display student information
    public void displayInfo()
    {
        System.out.println("------------------------------");
        System.out.println("Student ID: " + studentID);
        System.out.println("Full Name: " + fullName);
        System.out.println("Date of Birth: " + dateOfBirth);
        System.out.println("Gender: " + gender);
        System.out.println("Phone: " + phone);
        System.out.println("Email: " + email);
        System.out.println("Major: " + major);
        System.out.println("Class: " + className);
        System.out.println("Education: " + getEducationLevel());
        System.out.println("Study Form: " + getStudyForm());
        System.out.println("Major Code: " + getMajorCode());
        System.out.println("Admission Year: " + getAdmissionYear());
        System.out.println("GPA: " + gpa);
        System.out.println("Academic Status: " + academicStatus);
        System.out.println("Tuition Fee: " + tuitionFee + " VND");
        System.out.println("------------------------------");
    }
}