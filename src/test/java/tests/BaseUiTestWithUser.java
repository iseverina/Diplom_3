package tests;

import api.UserClient;
import model.User;
import org.junit.After;
import org.junit.Before;
import static org.apache.http.HttpStatus.*;
import static org.hamcrest.CoreMatchers.is;

public class BaseUiTestWithUser extends BaseUiTest {
    protected UserClient userClient;
    protected String email;
    protected String password;
    protected String name;
    protected String accessToken;

    @Before
    public void createUserByApi() {
        userClient = new UserClient();

        email = "test" + System.currentTimeMillis() + "@yandex.ru";
        password = "12345678";
        name = "Yulia";

        User user = new User(email, password, name);

        accessToken = userClient.create(user)
                .then()
                .statusCode(SC_OK)
                .body("success", is(true))
                .extract()
                .path("accessToken");
    }

    @After
    public void deleteUser() {
        if (accessToken != null) {
            userClient.delete(accessToken)
                    .then()
                    .statusCode(SC_ACCEPTED);
        }
    }
}
