
/**
 * Write a description of class TuitionTransaction here.
 *
 * @author 
 * @version (a version number or a date)
 */
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

/**
 * Class TuitionTransaction - Luu thong tin mot giao dich dong hoc phi
 */
public class TuitionTransaction
{
    private String transactionID;
    private String studentID;
    private long amount;
    private String paymentDate;
    private String paymentMethod;
    private String note;

    public TuitionTransaction(String transactionID, String studentID,
                              long amount, String paymentDate,
                              String paymentMethod, String note)
    {
        if (transactionID == null || transactionID.trim().isEmpty()) {
            throw new IllegalArgumentException("Transaction ID cannot be empty.");
        }
        if (studentID == null || !studentID.matches("\\d{9}")) {
            throw new IllegalArgumentException("Invalid student ID. Must contain 9 digits.");
        }
        if (amount <= 0) {
            throw new IllegalArgumentException("Payment amount must be greater than 0.");
        }

        this.transactionID = transactionID.trim();
        this.studentID = studentID.trim();
        this.amount = amount;
        this.paymentDate = (paymentDate == null || paymentDate.trim().isEmpty())
                ? LocalDate.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy"))
                : paymentDate.trim();
        this.paymentMethod = (paymentMethod == null || paymentMethod.trim().isEmpty())
                ? "Tien mat"
                : paymentMethod.trim();
        this.note = (note == null) ? "" : note.trim();
    }

    // Getters
    public String getTransactionID()
    {
        return transactionID;
    }

    public String getStudentID()
    {
        return studentID;
    }

    public long getAmount()
    {
        return amount;
    }

    public String getPaymentDate()
    {
        return paymentDate;
    }

    public String getPaymentMethod()
    {
        return paymentMethod;
    }

    public String getNote()
    {
        return note;
    }

    // Hien thi thong tin giao dich
    public void displayInfo()
    {
        System.out.println("------------------------------");
        System.out.println("Transaction ID: " + transactionID);
        System.out.println("Student ID: " + studentID);
        System.out.println("Amount: " + amount + " VND");
        System.out.println("Payment Date: " + paymentDate);
        System.out.println("Payment Method: " + paymentMethod);
        System.out.println("Note: " + note);
        System.out.println("------------------------------");
    }
}