import org.junit.jupiter.api.Test;
import java.util.Scanner;
import static org.junit.jupiter.api.Assertions.*;

class SafeInputObjTest {

    @Test
    void getNonZeroLenString() {
        Scanner fakeInput = new Scanner("Hello\n");
        SafeInputObj safeInputObj = new SafeInputObj(fakeInput);

        String result = safeInputObj.getNonZeroLenString("Enter string");
        assertEquals("Hello", result);
    }

    @Test
    void getRangedInt() {
        Scanner fakeInput = new Scanner("5\n");
        SafeInputObj safeInputObj = new SafeInputObj(fakeInput);

        int result = safeInputObj.getRangedInt("Enter number", 1, 10);
        assertEquals(5, result);
    }

    @Test
    void getInt() {
        Scanner fakeInput = new Scanner("42\n");
        SafeInputObj safeInputObj = new SafeInputObj(fakeInput);

        int result = safeInputObj.getInt("Enter int");
        assertEquals(42, result);
    }

    @Test
    void getRangedDouble() {
        Scanner fakeInput = new Scanner("7.5\n");
        SafeInputObj safeInputObj = new SafeInputObj(fakeInput);

        double result = safeInputObj.getRangedDouble("Enter double", 5, 10);
        assertEquals(7.5, result, 0.0001);
    }

    @Test
    void getDouble() {
        Scanner fakeInput = new Scanner("3.14\n");
        SafeInputObj safeInputObj = new SafeInputObj(fakeInput);

        double result = safeInputObj.getDouble("Enter double");
        assertEquals(3.14, result, 0.0001);
    }

    @Test
    void getYNConfirmYes() {
        Scanner fakeInput = new Scanner("Y\n");
        SafeInputObj safeInputObj = new SafeInputObj(fakeInput);

        boolean result = safeInputObj.getYNConfirm("Continue?");
        assertTrue(result);
    }

    @Test
    void getYNConfirmNo() {
        Scanner fakeInput = new Scanner("N\n");
        SafeInputObj safeInputObj = new SafeInputObj(fakeInput);

        boolean result = safeInputObj.getYNConfirm("Continue?");
        assertFalse(result);
    }

    @Test
    void getRegExString() {
        Scanner fakeInput = new Scanner("abc123\n");
        SafeInputObj safeInputObj = new SafeInputObj(fakeInput);

        String result = safeInputObj.getRegExString("Enter alphanumeric", "[a-zA-Z0-9]+");
        assertEquals("abc123", result);
    }

    @Test
    void getChoice() {
        Scanner fakeInput = new Scanner("yes\n");
        SafeInputObj safeInputObj = new SafeInputObj(fakeInput);

        String result = safeInputObj.getChoice("Enter choice", new String[]{"YES", "NO"});
        assertEquals("YES", result); // normalized to uppercase
    }

    // Example of simulating invalid inputs before a valid one
    @Test
    void getRangedIntWithInvalidInputs() {
        Scanner fakeInput = new Scanner("abc\n12\n7\n");
        SafeInputObj safeInputObj = new SafeInputObj(fakeInput);

        int result = safeInputObj.getRangedInt("Enter number", 1, 10);
        assertEquals(7, result); // skips invalid and out-of-range inputs
    }
}
