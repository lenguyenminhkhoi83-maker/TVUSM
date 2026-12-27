
/**
 * Write a description of class TuitionManager here.
 *
 * @author 
 * @version (a version number or a date)
 */
import java.util.ArrayList;

/**
 * Class TuitionManager - Quan ly cac giao dich dong hoc phi
 */
public class TuitionManager
{
    private ArrayList<TuitionTransaction> transactions;
    private StudentManager studentManager;

    public TuitionManager(StudentManager studentManager)
    {
        this.transactions = new ArrayList<TuitionTransaction>();
        this.studentManager = studentManager;
    }

    // Tu dong sinh ma giao dich: TXN001, TXN002, ...
    private String generateTransactionID()
    {
        int nextNumber = transactions.size() + 1;
        return String.format("TXN%03d", nextNumber);
    }

    // Tinh tong so tien da dong cua 1 sinh vien
    public long getTotalPaid(String studentID)
    {
        long total = 0;
        for (TuitionTransaction t : transactions) {
            if (t.getStudentID().equals(studentID)) {
                total += t.getAmount();
            }
        }
        return total;
    }

    // Tinh so tien hoc phi con no cua 1 sinh vien
    public long getRemainingTuition(String studentID)
    {
        Student student = studentManager.findStudentByID(studentID);
        if (student == null) {
            return -1;
        }
        long remaining = student.getTuitionFee() - getTotalPaid(studentID);
        return Math.max(remaining, 0);
    }

    // Kiem tra sinh vien da dong du hoc phi chua
    public boolean isFullyPaid(String studentID)
    {
        Student student = studentManager.findStudentByID(studentID);
        if (student == null) {
            return false;
        }
        return getTotalPaid(studentID) >= student.getTuitionFee();
    }

    // Them giao dich dong hoc phi moi
    public boolean addPayment(String studentID, long amount,
                              String paymentDate, String paymentMethod,
                              String note)
    {
        Student student = studentManager.findStudentByID(studentID);
        if (student == null) {
            System.out.println("Student not found!");
            return false;
        }

        if (amount <= 0) {
            System.out.println("Payment amount must be greater than 0!");
            return false;
        }

        long remaining = getRemainingTuition(studentID);
        if (remaining == 0) {
            System.out.println("This student has already fully paid tuition fee!");
            return false;
        }

        if (amount > remaining) {
            System.out.println("Payment exceeds remaining tuition! Remaining: " + remaining + " VND");
            return false;
        }

        String txnID = generateTransactionID();
        TuitionTransaction transaction = new TuitionTransaction(
            txnID, studentID, amount, paymentDate, paymentMethod, note
        );
        transactions.add(transaction);

        System.out.println("Payment recorded successfully!");
        System.out.println("Transaction ID: " + txnID);
        System.out.println("Remaining Tuition: " + (remaining - amount) + " VND");
        return true;
    }

    // Lay danh sach giao dich cua 1 sinh vien
    public ArrayList<TuitionTransaction> getTransactionsByStudent(String studentID)
    {
        ArrayList<TuitionTransaction> result = new ArrayList<TuitionTransaction>();
        for (TuitionTransaction t : transactions) {
            if (t.getStudentID().equals(studentID)) {
                result.add(t);
            }
        }
        return result;
    }

    // Lay toan bo danh sach giao dich (dung cho Statistics va FileManager sau nay)
    public ArrayList<TuitionTransaction> getAllTransactions()
    {
        return new ArrayList<TuitionTransaction>(transactions);
    }

    // Hien thi tinh trang hoc phi cua 1 sinh vien
    public void displayStudentTuitionStatus(String studentID)
    {
        Student student = studentManager.findStudentByID(studentID);
        if (student == null) {
            System.out.println("Student not found!");
            return;
        }

        long totalFee = student.getTuitionFee();
        long paid = getTotalPaid(studentID);
        long remaining = Math.max(totalFee - paid, 0);

        System.out.println("===== TUITION STATUS =====");
        System.out.println("Student ID: " + studentID);
        System.out.println("Full Name: " + student.getFullName());
        System.out.println("Total Tuition Fee: " + totalFee + " VND");
        System.out.println("Total Paid: " + paid + " VND");
        System.out.println("Remaining: " + remaining + " VND");
        System.out.println("Status: " + (remaining == 0 ? "Hoan thanh" : "Con no"));
    }

    // Hien thi tat ca giao dich
    public void displayAllTransactions()
    {
        if (transactions.isEmpty()) {
            System.out.println("No transactions found!");
            return;
        }

        System.out.println("===== TRANSACTION LIST =====");
        for (TuitionTransaction t : transactions) {
            t.displayInfo();
        }
        System.out.println("Total transactions: " + transactions.size());
    }

    // Hien thi lich su giao dich cua 1 sinh vien
    public void displayTransactionsByStudent(String studentID)
    {
        ArrayList<TuitionTransaction> list = getTransactionsByStudent(studentID);
        if (list.isEmpty()) {
            System.out.println("No transactions found for student: " + studentID);
            return;
        }

        System.out.println("===== TRANSACTION HISTORY: " + studentID + " =====");
        for (TuitionTransaction t : list) {
            t.displayInfo();
        }
        System.out.println("Total transactions: " + list.size());
    }

    // Tinh tong doanh thu hoc phi da thu
    public long getTotalCollectedTuition()
    {
        long sum = 0;
        for (TuitionTransaction t : transactions) {
            sum += t.getAmount();
        }
        return sum;
    }
}