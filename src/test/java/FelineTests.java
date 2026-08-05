import com.example.Feline;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.Mockito;
import org.mockito.Spy;
import org.mockito.junit.MockitoJUnitRunner;
import java.util.List;
import static org.junit.Assert.assertEquals;

@RunWith(MockitoJUnitRunner.class)
public class FelineTests {

    @Spy
    private Feline felineSpy;

    @Test
    public void eatMeat_returnCorrectPredatorTest () throws Exception {

        List<String> fakeFood = List.of("Несуществующая еда", "Еще какая-нибудь еда");
        Mockito
                .when(felineSpy.getFood("Хищник"))
                .thenReturn(fakeFood);

        assertEquals(fakeFood, felineSpy.eatMeat());
        Mockito
                .verify(felineSpy)
                .getFood("Хищник");
    }

    @Test
    public void getFamily_returnCorrectFamilyTest () {

        Feline feline = new Feline();
        assertEquals("Кошачьи", feline.getFamily());
    }

    @Test
    public void getKittens_withoutParamsTest () {

        int returnedKittens = 50;

        Feline feline = new Feline();

        assertEquals(returnedKittens, feline.getKittens(returnedKittens));
    }

    @Test
    public void getKittens_defaultReturnsOne() {

        Feline feline = new Feline();

        assertEquals(1, feline.getKittens());
    }
}
