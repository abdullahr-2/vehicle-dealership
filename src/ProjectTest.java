import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ProjectTest {
    @Test
    void testTrue() {
        assertTrue(true, "Should be true");
    }

    @Test
    void testFalse() {
        assertFalse(false, "Should be false");
    }
}
