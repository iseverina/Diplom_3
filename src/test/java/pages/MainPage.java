package pages;

import org.openqa.selenium.By;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class MainPage {
    private final WebDriver driver;
    private final WebDriverWait wait;

    public MainPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    //Кнопка "Войти в аккаунт"
    private final By loginButton = By.xpath("//button[contains(normalize-space(.), 'Войти')]");
    //Кнопка "Оформить Заказ", по ней я определяю, что авторизация прошла успешно
    private final By orderButton = By.xpath("//button[contains(normalize-space(.), 'Оформить заказ')]");
    //Кнопка "Личный кабинет"
    private final By personalAccountButton = By.xpath("//p[text()='Личный Кабинет']");
    //Таб "Булки"
    private final By bunsTab = By.xpath("//span[text()='Булки']/parent::div");
    //Таб "Соусы"
    private final By saucesTab = By.xpath("//span[text()='Соусы']/parent::div");
    //Таб "Начинки"
    private final By fillingsTab = By.xpath("//span[text()='Начинки']/parent::div");


    //Клик по кнопке "Войти в аккаунт"
    public LoginPage clickLoginButton() {
        driver.findElement(loginButton).click();
        return new LoginPage(driver);
    }

    //Клик по кнопке "Личный Кабинет"
    public LoginPage clickPersonalAccountButton() {
        driver.findElement(personalAccountButton).click();
        return new LoginPage(driver);
    }

    //Проверка наличия кнопки "Оформить заказ"
    public boolean checkOrderButtonVisible() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(orderButton)).isDisplayed();
    }

    //Клик по табу "Булки"
    public void clickBunsTab() {
        wait.until(ExpectedConditions.elementToBeClickable(bunsTab)).click();
    }

    //Клик по табу "Соусы"
    public void clickSaucesTab() {
        wait.until(ExpectedConditions.elementToBeClickable(saucesTab)).click();
    }

    //Клик по табу "Начинки"
    public void clickFillingsTab() {
        wait.until(ExpectedConditions.elementToBeClickable(fillingsTab)).click();
    }

    //Проверка, что таб "Булки" стал активным
    public boolean isBunsTabActive() {
        return wait.until(ExpectedConditions.attributeContains(bunsTab, "class", "tab_tab_type_current"));
    }

    //Проверка, что таб "Соусы" стал активным
    public boolean isSaucesTabActive() {
        String classes = driver.findElement(saucesTab).getAttribute("class");
        return classes.contains("current");
    }

    //Проверка, что таб "Начинки" стал активным
    public boolean isFillingsTabActive() {
        String classes = driver.findElement(fillingsTab).getAttribute("class");
        return classes.contains("current");
    }

}

