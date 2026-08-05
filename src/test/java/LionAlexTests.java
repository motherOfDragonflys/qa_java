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
    public void getFriends_returnFriendsListTest () throws Exception {

        LionAlex alex = new LionAlex(felineMock);
        List<String> friends = alex.getFriends();

        assertNotNull(friends);
        assertEquals(3, friends.size());
        assertTrue(friends.contains("Марти"));
        assertTrue(friends.contains("Глория"));
        assertTrue(friends.contains("Мелман"));
    }

    @Test
    public void getPlaceOfLiving_returnPlaceTest () throws Exception {

        LionAlex alex = new LionAlex(felineMock);
        assertEquals("Нью-Йоркский зоопарк", alex.getPlaceOfLiving());
    }

    @Test
    public void getKittens_returnsAlwaysZeroTest () throws Exception {

        LionAlex alex = new LionAlex(felineMock);

        assertEquals(0, alex.getKittens());
        // проверяем, что метод НЕ обращается к Feline, сам вызывая 0
        Mockito
                .verify(felineMock, never())
                .getKittens();

    }
}
