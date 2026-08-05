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


    @Test
    public void constructor_rejectsInvalidSexTest() {
        try {
            new Lion("Супец", felineMock);
            fail("Ожидалось исключение на неверный пол");

        } catch (Exception e) {
            String expectedMessage =
                    "Используйте допустимые значения пола животного - самец или самка";
            assertEquals(expectedMessage, e.getMessage());
        }
    }

    //getKittens
    @Test
    public void getKittens_delegatesToFelineTest() throws Exception {

        int kittens = 3;
        Mockito
                .when(felineMock.getKittens())
                .thenReturn(kittens);

        Lion lion = new Lion("Самец", felineMock);

        assertEquals(kittens, lion.getKittens());
        Mockito
                .verify(felineMock)
                .getKittens();
    }

    //getFood
    @Test
    public void getFood_withCorrectArgumentTest () throws Exception {

        List<String> fakeFood = List.of("Несуществующая еда", "Еще какая-нибудь еда");
        Mockito
                .when(felineMock.getFood("Хищник"))
                .thenReturn(fakeFood);

        Lion lion = new Lion("Самец", felineMock);

        assertEquals(fakeFood, lion.getFood());
        Mockito
                .verify(felineMock)
                .getFood("Хищник");
    }
    @Test
    public void getFood_returnsExceptionTest () throws Exception {

        String testMessage = "Еды нет, уходите";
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
