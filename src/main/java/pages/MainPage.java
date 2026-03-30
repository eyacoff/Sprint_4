package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import java.util.List;

public class MainPage {

    private WebDriver driver;

    public static final String URL = "https://qa-scooter.praktikum-services.ru/";
    private By firstOrderButton = By.className("Button_Button__ra12g");
    private By secondOrderButton = By.xpath(".//button[contains(@class,'Button_Middle__1CSJM')]");
    private By cookieButton = By.id("rcc-confirm-button");
    private By questionList = By.xpath(".//*[@class='accordion__item']");
    private By questionTitleList = By.xpath(".//div[contains(@id,'accordion__heading')]");
    private By answerList = By.xpath(".//div[contains(@class,'accordion__panel')]//p");


    public MainPage(WebDriver driver) {
        this.driver = driver;
    }

    public void clickCookieButtonIfVisible() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(3));
        wait.until(ExpectedConditions.presenceOfElementLocated(cookieButton));
        List<WebElement> buttons = driver.findElements(cookieButton);
        if (!buttons.isEmpty()) {
            WebElement btn = buttons.get(0);
            if (btn.isDisplayed() && btn.isEnabled()) {
                btn.click();
            }
        }
    }

    public void clickOnQuestion(int index) {
        new WebDriverWait(driver, Duration.ofSeconds(5))
                .until(ExpectedConditions.visibilityOfElementLocated(questionList));
        List<WebElement> questions = driver.findElements(questionList);
        WebElement question = questions.get(index);
        question.click();
    }

    public String getQuestionText(int index) {
        List<WebElement> questions = driver.findElements(questionList);
        WebElement question = questions.get(index);
        return question.findElement(questionTitleList).getText();
    }

    public String getAnswerText(int index) {
        WebElement question = driver.findElements(questionList).get(index);
        WebElement answer = new WebDriverWait(driver, Duration.ofSeconds(5))
                .until(ExpectedConditions.visibilityOf(
                        question.findElement(answerList)
                ));
        return answer.getText();
    }

    public boolean checkQuestionAndAnswer(int index, String expectedQuestion, String expectedAnswer) {
        clickOnQuestion(index);
        String actualQuestion = getQuestionText(index);
        String actualAnswer = getAnswerText(index);
        return actualQuestion.equals(expectedQuestion) && actualAnswer.equals(expectedAnswer);
    }

    public void clickOnFirstOrderButton() {
        new WebDriverWait(driver, Duration.ofSeconds(5))
                .until(ExpectedConditions.visibilityOfElementLocated(firstOrderButton));
        WebElement button = driver.findElement(firstOrderButton);
        button.click();
    }

    public void clickOnSecondOrderButton() {
        new WebDriverWait(driver, Duration.ofSeconds(5))
                .until(ExpectedConditions.visibilityOfElementLocated(secondOrderButton));
        WebElement button = driver.findElement(secondOrderButton);
        button.click();
    }
}
