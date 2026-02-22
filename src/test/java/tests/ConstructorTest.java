package tests;

import org.junit.Test;
import pages.MainPage;

import static org.hamcrest.Matchers.is;
import static org.hamcrest.MatcherAssert.assertThat;

public class ConstructorTest extends BaseUiTest {
    @Test
    public void bunsTabBecomesActive() {
        MainPage mainPage = new MainPage(driver);
        mainPage.clickSaucesTab();
        mainPage.clickBunsTab();
        assertThat("Таб 'Булки' должен стать активным", mainPage.isBunsTabActive(), is(true));
    }


    @Test
    public void saucesTabBecomesActive() {
        MainPage mainPage = new MainPage(driver);
        mainPage.clickSaucesTab();
        assertThat("Таб 'Соусы' должен стать активным", mainPage.isSaucesTabActive(), is(true));
    }

    @Test
    public void fillingsTabBecomesActive() {
        MainPage mainPage = new MainPage(driver);
        mainPage.clickFillingsTab();
        assertThat("Таб 'Начинки' должен стать активным", mainPage.isFillingsTabActive(), is(true));
    }

}
