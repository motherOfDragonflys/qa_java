import com.example.Feline;
import com.example.LionAlex;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.MockitoJUnitRunner;
import java.util.List;
import static org.junit.Assert.*;
import static org.mockito.Mockito.never;

@RunWith(MockitoJUnitRunner.class)
public class LionAlexTests {

    @Mock
    private Feline felineMock;

    @Test
    public void getFriendsReturnFriendsListTest () throws Exception {

        LionAlex alex = new LionAlex(felineMock);

        assertEquals(
                List.of("Марти", "Глория", "Мелман"),
                alex.getFriends());
    }

    @Test
    public void getPlaceOfLivingReturnPlaceTest () throws Exception {

        LionAlex alex = new LionAlex(felineMock);
        assertEquals("Нью-Йоркский зоопарк", alex.getPlaceOfLiving());
    }

    //getKittens - разделены проверки assert и verify
    @Test
    public void getKittenNotTriggerFelineTest () throws Exception {

        // проверяем, что метод НЕ обращается к Feline, сам вызывая 0
        LionAlex alex = new LionAlex(felineMock);
        alex.getKittens();
        Mockito
                .verify(felineMock, never())
                .getKittens();

    }
    @Test
    public void getKittensReturnsAlwaysZeroTest () throws Exception {

        LionAlex alex = new LionAlex(felineMock);
        assertEquals(0, alex.getKittens());
    }
}
