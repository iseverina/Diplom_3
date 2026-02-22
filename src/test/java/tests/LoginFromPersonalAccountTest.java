package tests;

import org.junit.Test;
import pages.LoginPage;
import pages.MainPage;

import static org.hamcrest.CoreMatchers.is;
import static org.hamcrest.MatcherAssert.assertThat;

public class LoginFromPersonalAccountTest extends BaseUiTestWithUser{

    //Успешная авторизация через кнопку "Личный Кабинет"
    @Test
    public void shouldLoginFromPersonalAccount () {
        MainPage mainPage = new MainPage(driver);
        mainPage.clickPersonalAccountButton();
        LoginPage loginPage = new LoginPage(driver);
        mainPage = loginPage.login(email, password);
        assertThat("После логина должна отображаться кнопка 'Оформить заказ'", mainPage.checkOrderButtonVisible(), is(true));
    }
}
