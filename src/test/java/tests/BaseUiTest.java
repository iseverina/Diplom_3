package tests;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.After;
import org.junit.Before;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;


public class BaseUiTest {

    protected WebDriver driver;
    protected static final String BASE_URL =
            "https://stellarburgers.education-services.ru/";


    @Before
    public void setUp() {

        String browser = System.getProperty("browser", "chrome");

        WebDriverManager.chromedriver().setup();
        ChromeOptions options = new ChromeOptions();

        if ("yandex".equalsIgnoreCase(browser)) {
            options.setBinary(
                    System.getProperty(
                            "yandex.binary",
                            "/Applications/Yandex.app/Contents/MacOS/Yandex"));

            WebDriverManager.chromedriver().browserVersion("138").setup();
        }

        driver = new ChromeDriver(options);
        driver.manage().window().maximize();
        driver.get(BASE_URL);
    }

    @After
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
