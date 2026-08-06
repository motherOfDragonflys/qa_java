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
    public void getSoundReturnsCorrectSoundTest () {

        Cat cat = new Cat(felineMock);
        assertEquals("Мяу", cat.getSound());
    }

    // Используется фактический список из метода
    // getFood - разделены проверки assert и verify
    @Test
    public void getFoodCatTriggerFelineTest () throws Exception {

        Cat cat = new Cat(felineMock);

        cat.getFood();
        Mockito
                .verify(felineMock)
                .eatMeat();
    }
    @Test
    public void getFoodReturnsMeatFromFelineTest () throws Exception {

        List<String> expectedFood = List.of("Животные", "Птицы", "Рыба");
        Mockito
                .when(felineMock.eatMeat())
                .thenReturn(expectedFood);

        Cat cat = new Cat(felineMock);
        assertEquals(expectedFood, cat.getFood());
    }

    @Test
    public void getFoodReturnsExceptionTest() throws Exception {

        String testMessage = "Неизвестный вид животного, используйте значение Травоядное или Хищник";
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
