import com.example.Feline;
import com.example.Lion;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.MockitoJUnitRunner;
import java.util.List;
import static org.junit.Assert.*;

@RunWith(MockitoJUnitRunner.class)
public class LionTest {

    @Mock
    private Feline felineMock;

    // Используется фактический текст из метода
    @Test
    public void constructorRejectsInvalidSexTest() {

        try {
            new Lion("Супец", felineMock);
            fail("Ожидалось исключение на неверный пол");

        } catch (Exception e) {
            assertEquals("Используйте допустимые значения пола животного - самец или самка",
                    e.getMessage());
        }
    }

    //getKittens - разделены проверки assert и verify
    @Test
    public void getKittensTriggerFelineTest () throws Exception{

        Lion lion = new Lion("Самец", felineMock);
        lion.getKittens();
        Mockito
                .verify(felineMock)
                .getKittens();
    }
    @Test
    public void getKittensDelegatesToFelineTest() throws Exception {

        int kittens = 3;
        Mockito
                .when(felineMock.getKittens())
                .thenReturn(kittens);

        Lion lion = new Lion("Самец", felineMock);
        assertEquals(kittens, lion.getKittens());

    }

    //getFood - разделены проверки на вызов метода и на результат метода
    @Test
    public void getFoodWithCorrectArgumentTest () throws Exception {

        List<String> fakeFood = List.of("Животные", "Птицы", "Рыба");
        Mockito
                .when(felineMock.getFood("Хищник"))
                .thenReturn(fakeFood);

        Lion lion = new Lion("Самец", felineMock);

        assertEquals(fakeFood, lion.getFood());

    }
    @Test
    public void getFoodTriggerFelineTest () throws Exception {

        Lion lion = new Lion("Самец", felineMock);
        lion.getFood();
        Mockito
                .verify(felineMock)
                .getFood("Хищник");
    }

    @Test
    public void getFoodReturnsExceptionTest () throws Exception {

        String testMessage = "Неизвестный вид животного, используйте значение Травоядное или Хищник";
        Mockito
                .when(felineMock.getFood("Хищник"))
                .thenThrow(new Exception(testMessage));

        Lion lion = new Lion("Самец", felineMock);

        try {
            lion.getFood();
            fail("Ожидали исключение, не дождались");
        } catch (Exception e) {
            assertEquals(testMessage, e.getMessage());
        }
    }
}
