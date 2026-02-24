package tests;

import jdk.jfr.Description;
import org.junit.Test;
import pages.MainPage;

import static org.hamcrest.Matchers.is;
import static org.hamcrest.MatcherAssert.assertThat;

public class ConstructorTest extends BaseUiTest {

    @Description("Проверка перехода к табу 'Булки'")
    @Test
    public void bunsTabBecomesActiveTest() {
        MainPage mainPage = new MainPage(driver);
        mainPage.clickSaucesTab();
        mainPage.clickBunsTab();
        assertThat("Таб 'Булки' должен стать активным", mainPage.isBunsTabActive(), is(true));
    }

    @Description("Проверка перехода к табу 'Соусы'")
    @Test
    public void saucesTabBecomesActiveTest() {
        MainPage mainPage = new MainPage(driver);
        mainPage.clickSaucesTab();
        assertThat("Таб 'Соусы' должен стать активным", mainPage.isSaucesTabActive(), is(true));
    }

    @Description("Проверка перехода к табу 'Начинки'")
    @Test
    public void fillingsTabBecomesActiveTest() {
        MainPage mainPage = new MainPage(driver);
        mainPage.clickFillingsTab();
        assertThat("Таб 'Начинки' должен стать активным", mainPage.isFillingsTabActive(), is(true));
    }

}
