import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;


public class MainTest {

    @Test
    void testSonarPassed() {
        int expected = 2;
        int actual = 1 + 1;
        assertEquals(expected,actual);
    }

    @Test
    void testSonarSecondPassed() {
        String hello = "Hello";
        String sonar = "Sonar";
        assertEquals("HelloSonar",hello.concat(sonar));
    }
}
