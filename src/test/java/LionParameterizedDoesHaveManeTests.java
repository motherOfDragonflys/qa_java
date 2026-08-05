import com.example.Feline;
import com.example.Lion;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;
import static org.junit.Assert.*;
import static org.mockito.Mockito.mock;

@RunWith(Parameterized.class)
public class LionParameterizedDoesHaveManeTests {

    private final String sex;
    private final boolean expectedHasMane;
    private Lion lion;

    public LionParameterizedDoesHaveManeTests(String sex, boolean expectedHasMane) {
        this.sex = sex;
        this.expectedHasMane = expectedHasMane;
    }

    @Parameterized.Parameters(name = "sex={0}, hasMane={1}")
    public static Object[][] data() {
        return new Object[][]{
                {"Самец", true},
                {"Самка", false}
        };
    }

    @Before
    public void setUp() {
        Feline felineMock = mock(Feline.class);
        try {
            lion = new Lion(sex, felineMock);
        } catch (Exception ignored) {
        }
    }

    @Test
    public void doesHaveMane_returnsExpectedValue() {
        assertEquals(expectedHasMane, lion.doesHaveMane());
    }

}
