package tests;

import org.junit.Test;
import pages.LoginPage;
import pages.MainPage;
import pages.RecoverPasswordPage;

import static org.hamcrest.CoreMatchers.is;
import static org.hamcrest.MatcherAssert.assertThat;

public class LoginFromRecoverPasswordTest extends BaseUiTestWithUser {

    //Успешная авторизация через кнопку "Восстановить пароль"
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
}
