package tests;

import org.junit.Test;
import pages.LoginPage;
import pages.MainPage;

import static org.hamcrest.CoreMatchers.is;
import static org.hamcrest.MatcherAssert.assertThat;


public class LoginFromMainTest extends BaseUiTestWithUser {

    //Успешная авторизация с главной страницы по кнопке "Войти"
    @Test
    public void shouldLoginFromMainPageByLoginButton() {
        MainPage mainPage = new MainPage(driver);
        mainPage.clickLoginButton();
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(email, password);
        assertThat("После логина должна отображаться кнопка 'Оформить заказ'", mainPage.checkOrderButtonVisible(), is(true));

    }
}
