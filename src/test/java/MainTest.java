import org.junit.jupiter.api.Test;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class MainTest {
    @Test
    void testMainMethodOutput() {
        // Capture System.out
        ByteArrayOutputStream outContent = new ByteArrayOutputStream();
        PrintStream originalOut = System.out;
        System.setOut(new PrintStream(outContent));
        try {
            org.example.Main.main(new String[]{});
        } finally {
            System.setOut(originalOut);
        }
        String output = outContent.toString();
        // Check for expected output
        assertTrue(output.contains("Hello and welcome!"));
        for (int i = 1; i <= 5; i++) {
            assertTrue(output.contains("i = " + i));
        }
    }
    @Test
    void dummyTest() {
        // A simple test to ensure the test framework is working
        assertTrue(true);
    }
}
