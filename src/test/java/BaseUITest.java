import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.After;
import org.junit.Before;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import pages.MainPage;
import pages.OrderPage;

public class BaseUITest {

    WebDriver driver;
    MainPage objMainPage;
    OrderPage objOrderPage;

    @Before
    public void startBrowser(){
        String browser = System.getProperty("browser", "chrome");
        if (browser.equals("chrome")) {
            startBrowserChrome();
        } else if (browser.equals("firefox")) {
            startBrowserFirefox();
        }
    }

    public void startBrowserFirefox(){
        driver = new FirefoxDriver();
        WebDriverManager.firefoxdriver().setup();
        objMainPage = new MainPage(driver);
        objOrderPage = new OrderPage(driver);

    }

    public void startBrowserChrome(){
        driver = new ChromeDriver();
        WebDriverManager.chromedriver().setup();
        objMainPage = new MainPage(driver);
        objOrderPage = new OrderPage(driver);
    }

    @After
    public void closeBrowser(){
        driver.quit();
    }

}
