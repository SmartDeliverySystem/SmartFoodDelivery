package domain;
import org.junit.jupiter.api.Test;
import repository.UserRepository;
import static org.junit.jupiter.api.Assertions.*;
public class UserRepositoryTest
{
    @Test
    void testGetPasswordByEmail()
    {
        UserRepository repository = new UserRepository();
        String password = repository.getPasswordByEmail("ahmed@example.com");

        assertEquals("qwerty", password);
    }
    @Test
    void testGetPasswordByUnknownEmail()
    {
        UserRepository repository = new UserRepository();
        String Email = repository.getPasswordByEmail("sami@example.com");
        assertNull(Email);
    }



}
