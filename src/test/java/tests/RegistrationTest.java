package tests;

import api.UserClient;
import jdk.jfr.Description;
import model.User;
import org.junit.After;
import org.junit.Test;
import pages.LoginPage;
import pages.MainPage;
import pages.RegistrationPage;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;
import static org.apache.http.HttpStatus.*;

public class RegistrationTest extends BaseUiTest {
    UserClient userClient = new UserClient();
    private String accessToken;


    @After
    public void deleteUser() {
        if (accessToken != null) {
            userClient.delete(accessToken)
                    .then()
                    .statusCode(SC_ACCEPTED);
        }
    }

    @Description("Успешная регистрация пользователя")
    @Test
    public void shouldRegisterSuccessfully() {

        String name = "Yulia";
        String email = "test" + System.currentTimeMillis() + "@yandex.ru";
        String password = "12345678";

        MainPage mainPage = new MainPage(driver);
        LoginPage loginPage = mainPage.clickLoginButton();
        RegistrationPage registrationPage = loginPage.clickRegisterLink();
        registrationPage.register(name, email, password);
        LoginPage loginAfterRegister = new LoginPage(driver);
        assertTrue(loginAfterRegister.isLoginButtonVisible());

        User user = new User(email, password, name);

        accessToken = userClient.login(user)
                .then()
                .statusCode(SC_OK)
                .extract()
                .path("accessToken");
    }

    @Description("Получение сообщения об ошибке при невалидном пароле")
    @Test
    public void shouldShowErrorForShortPassword() {

        String name = "Yulia";
        String email = "test" + System.currentTimeMillis() + "@yandex.ru";
        String shortPassword = "12345";

        MainPage mainPage = new MainPage(driver);
        LoginPage loginPage = mainPage.clickLoginButton();
        RegistrationPage registrationPage = loginPage.clickRegisterLink();
        registrationPage.register(name, email, shortPassword);
        assertEquals("Некорректный пароль", registrationPage.getPasswordErrorText());
    }
}
