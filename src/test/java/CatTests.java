import com.example.Cat;
import com.example.Feline;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.MockitoJUnitRunner;
import java.util.List;
import static org.junit.Assert.*;


@RunWith(MockitoJUnitRunner.class)
public class CatTests {

    @Mock
    private Feline felineMock;

    @Test
    public void getSound_returnsCorrectSoundTest () {

        Cat cat = new Cat(felineMock);
        assertEquals("Мяу", cat.getSound());
    }

    @Test
    public void getFood_returnsMeatFromFelineTest () throws Exception{

        List<String> expectedFood = List.of("Еда1", "Еда2", "Еда3");
        Mockito
                .when(felineMock.eatMeat())
                .thenReturn(expectedFood);

        Cat cat = new Cat(felineMock);

        assertEquals(expectedFood, cat.getFood());
        Mockito
                .verify(felineMock)
                .eatMeat();
    }

    @Test
    public void getFood_returnsExceptionTest() throws Exception {

        String testMessage = "Ошибка кошачьей еды";
        Mockito
                .when(felineMock.eatMeat())
                .thenThrow(new Exception(testMessage));

        Cat cat = new Cat(felineMock);

        try {
            cat.getFood();
            fail("Ожидали исключение, не дождались");
        } catch (Exception e) {
            assertEquals(testMessage, e.getMessage());
        }
    }
}
