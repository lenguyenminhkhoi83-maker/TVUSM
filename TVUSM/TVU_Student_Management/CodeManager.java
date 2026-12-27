import java.util.HashMap;
import java.util.Map;
import java.text.Normalizer;
/**
 * Write a description of class CodeManager here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */



public class CodeManager
{
    private HashMap<String, String> educationCodes;
    private HashMap<String, String> studyFormCodes;
    private HashMap<String, String> majorCodes;

    // Constructor
    public CodeManager()
    {
        educationCodes = new HashMap<String, String>();
        studyFormCodes = new HashMap<String, String>();
        majorCodes = new HashMap<String, String>();

        initializeEducationCodes();
        initializeStudyFormCodes();
        initializeMajorCodes();
    }

    // Normalize input
    
    private String normalize(String value)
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


    // Initialize education
    private void initializeEducationCodes()
    {
        educationCodes.put("dai hoc", "1");
        educationCodes.put("cao dang", "2");
    }

    // Initialize study form
    private void initializeStudyFormCodes()
    {
        studyFormCodes.put("chinh quy", "1");
        studyFormCodes.put("lien thong", "2");
        studyFormCodes.put("vua lam vua hoc", "3");
        studyFormCodes.put("dao tao tu xa", "4");
    }

    // Initialize majors
    private void initializeMajorCodes()
    {
        majorCodes.put("cong nghe thong tin", "01");
        majorCodes.put("quan tri kinh doanh", "02");
        majorCodes.put("ke toan", "03");
        majorCodes.put("ngon ngu anh", "04");
        majorCodes.put("marketing", "05");
        majorCodes.put("thiet ke do hoa", "06");
    }

    // Convert education to code
    public String getEducationCode(String education)
    {
        return educationCodes.get(normalize(education));
    }

    // Convert study form to code
    public String getStudyFormCode(String studyForm)
    {
        return studyFormCodes.get(normalize(studyForm));
    }

    // Convert major to code
    public String getMajorCode(String major)
    {
        return majorCodes.get(normalize(major));
    }

    // Add a new major
    public boolean addMajor(String major, String code)
    {
        if (major == null || major.trim().isEmpty()) {
            return false;
        }

        if (code == null || !code.matches("\\d{2}")) {
            return false;
        }

        String normalizedMajor = normalize(major);

        if (majorCodes.containsKey(normalizedMajor)) {
            System.out.println("Major already exists!");
            return false;
        }

        if (majorCodes.containsValue(code)) {
            System.out.println("Major code already exists!");
            return false;
        }

        majorCodes.put(normalizedMajor, code);

        System.out.println("Major added successfully!");
        return true;
    }

    // Display major list
    public void displayMajors()
    {
        System.out.println("===== MAJOR LIST =====");

        for (Map.Entry<String, String> entry
             : majorCodes.entrySet()) {

            System.out.println(
                entry.getValue() + " - " + entry.getKey()
            );
        }
    }
}
