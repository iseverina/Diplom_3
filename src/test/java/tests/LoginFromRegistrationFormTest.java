package tests;

import org.junit.Test;
import pages.LoginPage;
import pages.MainPage;
import pages.RegistrationPage;

import static org.hamcrest.CoreMatchers.is;
import static org.hamcrest.MatcherAssert.assertThat;

public class LoginFromRegistrationFormTest extends BaseUiTestWithUser {

    //Успешная решистрация через кнопку "Войти" на странице регистрации
    @Test
    public void shouldLoginFromLoginLinkOnRegistrationFormPage() {

        MainPage mainPage = new MainPage(driver);
        mainPage.clickLoginButton();
        LoginPage loginPage = new LoginPage(driver);
        loginPage.clickRegisterLink();
        RegistrationPage registrationPage = new RegistrationPage(driver);
        registrationPage.clickLoginLink();
        loginPage.login(email, password);
        assertThat("После логина должна отображаться кнопка 'Оформить заказ'", mainPage.checkOrderButtonVisible(), is(true));

    }

}
