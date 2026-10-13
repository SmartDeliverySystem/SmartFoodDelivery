package domain;
import org.junit.jupiter.api.Test;
import repository.UserRepository;
import service.AuthService;
import static org.junit.jupiter.api.Assertions.*;
public class AuthServiceTest
{
    @Test
    void ExistUserAndPassword()
    {
        UserRepository userRepository =new UserRepository();
        AuthService auth =new AuthService(userRepository);
       assertTrue(auth.login("ahmed@example.com","qwerty"));
    }

}
