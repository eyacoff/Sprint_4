package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class OrderPage {

    private WebDriver driver;

    private By nameField = By.xpath(".//input[@placeholder='* Имя']");
    private By surnameField = By.xpath(".//input[@placeholder='* Фамилия']");
    private By addressField = By.xpath(".//input[@placeholder='* Адрес: куда привезти заказ']");
    private By metroStationField = By.xpath(".//input[@placeholder='* Станция метро']");
    private By metroStationList = By.className("select-search__select");
    private By numberField = By.xpath(".//input[@placeholder='* Телефон: на него позвонит курьер']");
    private By nextButton = By.xpath(".//button[@class='Button_Button__ra12g Button_Middle__1CSJM']");
    private By deliveryDateField = By.xpath(".//input[@placeholder='* Когда привезти самокат']");
    private By rentalPeriodField = By.className("Dropdown-placeholder");
    private By rentalPeriodList1 = By.xpath(".//div[text()='сутки']");
    private By rentalPeriodList2 = By.xpath(".//div[text()='двое суток']");
    private By orderButton = By.xpath(".//button[@class='Button_Button__ra12g Button_Middle__1CSJM' and text()='Заказать']");
    private By yesButton = By.xpath(".//button[@class='Button_Button__ra12g Button_Middle__1CSJM' and text()='Да']");
    private By orderFinishText = By.xpath(".//div[@class='Order_ModalHeader__3FDaJ' and text()='Заказ оформлен']");



    public OrderPage(WebDriver driver){
        this.driver = driver;
    }

    public void inputNameField(String name){

        driver.findElement(nameField).sendKeys(name);

    }

    public void inputSurnameField(String surname){

        driver.findElement(surnameField).sendKeys(surname);

    }

    public void inputAddressField(String address){

        driver.findElement(addressField).sendKeys(address);

    }


    public void inputMetroStationField(String metro){

        driver.findElement(metroStationField).sendKeys(metro);

        new WebDriverWait(driver, Duration.ofSeconds(5))
                .until(ExpectedConditions.visibilityOfElementLocated(metroStationList));

        driver.findElement(metroStationList).click();

    }

    public void inputNumberField(String number){

        driver.findElement(numberField).sendKeys(number);

    }

    public void clickNextButton(){

        driver.findElement(nextButton).click();

    }

    public void inputDeliveryDateField(String date){

        driver.findElement(deliveryDateField).sendKeys(date + Keys.ENTER);

    }

    public void inputRentalPeriodField(){

        driver.findElement(rentalPeriodField).click();
        driver.findElement(rentalPeriodList1).click();

    }

    public void inputAnotherRentalPeriodField(){

        driver.findElement(rentalPeriodField).click();
        driver.findElement(rentalPeriodList2).click();

    }

    public void clickOrderButton(){

        driver.findElement(orderButton).click();

    }

    public void clickYesButton(){

        driver.findElement(yesButton).click();

    }

    public void enteringOrderData1(String name, String surname, String address, String metro, String number, String date){

        inputNameField(name);
        inputSurnameField(surname);
        inputAddressField(address);
        inputMetroStationField(metro);
        inputNumberField(number);
        clickNextButton();
        inputDeliveryDateField(date);
        inputRentalPeriodField();
        clickOrderButton();
        clickYesButton();

    }

    public void enteringOrderData2(String name, String surname, String address, String metro, String number, String date){

        inputNameField(name);
        inputSurnameField(surname);
        inputAddressField(address);
        inputMetroStationField(metro);
        inputNumberField(number);
        clickNextButton();
        inputDeliveryDateField(date);
        inputAnotherRentalPeriodField();
        clickOrderButton();
        clickYesButton();

    }

    public WebElement getOrderFinishText(){

        WebElement finishText = driver.findElement(orderFinishText);
        return finishText;

    }



}
