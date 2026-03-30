import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;
import pages.MainPage;
import static org.junit.Assert.assertTrue;

@RunWith(Parameterized.class)
public class OrderTest extends BaseUITest {

    private final String name;
    private final String surname;
    private final String address;
    private final String metro;
    private final String number;
    private final String date;

    public OrderTest(String name, String surname, String address, String metro, String number, String date) {
        this.name = name;
        this.surname = surname;
        this.address = address;
        this.metro = metro;
        this.number = number;
        this.date = date;
    }

    @Parameterized.Parameters(name = "Тестовые данные: {0} {1},{3}, {5}")
    public static Object[][] getData() {
        return new Object[][]{
                {"Владислав", "Тимофеев", "Пролетарская ул., д. 1 кв.55", "Красносельская", "80336909793", "12.03.2026"},
                {"Максим", "Соколов", "Ленина ул., д. 3 кв.78", "Лубянка", "80456582792", "15.04.2026"}
        };
    }

    @Test
    public void successfulScooterOrderFromFirstOrderButtonTest(){
        driver.get(MainPage.URL);
        objMainPage.clickCookieButtonIfVisible();
        objMainPage.clickOnFirstOrderButton();
        objOrderPage.enteringOrderData1(name, surname, address, metro, number, date);
        assertTrue(objOrderPage.isOrderFinishTextVisible());
    }

    @Test
    public void successfulScooterOrderFromSecondOrderButtonTest(){
        driver.get(MainPage.URL);
        objMainPage.clickCookieButtonIfVisible();
        objMainPage.clickOnSecondOrderButton();
        objOrderPage.enteringOrderData2(name, surname, address, metro, number, date);
        assertTrue(objOrderPage.isOrderFinishTextVisible());
    }
}
