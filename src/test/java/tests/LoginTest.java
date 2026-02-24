package tests;

import jdk.jfr.Description;
import org.junit.Test;
import pages.LoginPage;
import pages.MainPage;
import pages.RecoverPasswordPage;
import pages.RegistrationPage;

import static org.hamcrest.CoreMatchers.is;
import static org.hamcrest.MatcherAssert.assertThat;


public class LoginTest extends BaseUiTestWithUser {

    @Description("Успешная авторизация с главной страницы по кнопке 'Войти'")
    @Test
    public void shouldLoginFromMainPageByLoginButton() {
        MainPage mainPage = new MainPage(driver);
        mainPage.clickLoginButton();
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(email, password);
        assertThat("После логина должна отображаться кнопка 'Оформить заказ'", mainPage.checkOrderButtonVisible(), is(true));
    }

    @Description("Успешная авторизация через кнопку 'Личный Кабинет'")
    @Test
    public void shouldLoginFromPersonalAccount() {
        MainPage mainPage = new MainPage(driver);
        mainPage.clickPersonalAccountButton();
        LoginPage loginPage = new LoginPage(driver);
        mainPage = loginPage.login(email, password);
        assertThat("После логина должна отображаться кнопка 'Оформить заказ'", mainPage.checkOrderButtonVisible(), is(true));
    }

    @Description("Успешная авторизация через кнопку 'Восстановить пароль'")
    @Test
    public void shouldLoginFromPasswordRecoveryPage() {
        MainPage mainPage = new MainPage(driver);
        mainPage.clickLoginButton();
        LoginPage loginPage = new LoginPage(driver);
        loginPage.clickRecoverPasswordLink();
        RecoverPasswordPage recoverPasswordPage = new RecoverPasswordPage(driver);
        recoverPasswordPage.clickLoginLink();
        loginPage.login(email, password);
        assertThat("После логина должна отображаться кнопка 'Оформить заказ'", mainPage.checkOrderButtonVisible(), is(true));
    }

    @Description("Успешная решистрация через кнопку 'Войти' на странице регистрации")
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
