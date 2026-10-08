package domain;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class UserTest {

    @Test
    void getEmail() {
        User u=new User("email@gmail.com","123321");
        String inf=u.getEmail();
        assertEquals("email@gmail.com",inf);
    }

    @Test
    void getPassword() {
        User u=new User("email@gmail.com","123321");
        String inf=u.getPassword();
        assertEquals("123321",inf);
    }
}