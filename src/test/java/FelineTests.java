import com.example.Feline;
import org.junit.Test;
import java.util.List;
import static org.junit.Assert.assertEquals;

public class FelineTests {


    @Test
    public void eatMeatReturnCorrectFoodTest () throws Exception {

        Feline feline = new Feline();
        assertEquals(List.of("Животные", "Птицы", "Рыба"), feline.eatMeat());
    }


    @Test
    public void getFamilyReturnCorrectFamilyTest () {

        Feline feline = new Feline();
        assertEquals("Кошачьи", feline.getFamily());
    }

    @Test
    public void getKittensWithoutParamsTest () {

        int returnedKittens = 50;

        Feline feline = new Feline();

        assertEquals(returnedKittens, feline.getKittens(returnedKittens));
    }

    @Test
    public void getKittensDefaultReturnsOne() {

        Feline feline = new Feline();

        assertEquals(1, feline.getKittens());
    }
}
