package pageobject;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class MainPage {
    private WebDriver driver;
    private WebDriverWait wait;

    public MainPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // Локатор логотипа
    private By logo = By.cssSelector(".Header_Logo__img");

    // Локатор верхней кнопки "Заказать"
    private By topOrderButton = By.cssSelector(".Header_Nav button"); // уточни по своему селектору

    // Локатор нижней кнопки "Заказать"
    private By bottomOrderButton = By.cssSelector(".Home_FinishButton button");

    // Локатор баннера cookie
    private By cookieBanner = By.cssSelector(".App_CookieConsent__1yUIN .Button_Button__ra12g");

    // Локаторы FAQ
    private By faqButtons = By.cssSelector(".accordion__button");
    private By faqAnswers = By.cssSelector(".accordion__panel");

    // Метод для закрытия баннера cookie, если он есть
    public void closeCookieBannerIfPresent() {
        try {
            WebElement banner = wait.until(ExpectedConditions.visibilityOfElementLocated(cookieBanner));
            if (banner.isDisplayed()) {
                ((JavascriptExecutor) driver).executeScript("arguments[0].click();", banner);
            }
        } catch (TimeoutException e) {
            // баннер не появился, ничего не делаем
        }
    }

    // Метод для клика по логотипу
    public void clickLogo() {
        closeCookieBannerIfPresent();
        WebElement el = wait.until(ExpectedConditions.elementToBeClickable(logo));
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", el);
    }

    // Методы для верхней и нижней кнопок "Заказать"
    public void clickTopOrderButton() {
        closeCookieBannerIfPresent();
        WebElement el = wait.until(ExpectedConditions.elementToBeClickable(topOrderButton));
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", el);
    }

    public void clickBottomOrderButton() {
        closeCookieBannerIfPresent();
        WebElement el = wait.until(ExpectedConditions.elementToBeClickable(bottomOrderButton));
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", el);
    }

    // Метод ожидания видимости верхней кнопки "Заказать"
    public void waitForTopOrderButtonVisible() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(topOrderButton));
    }

    // Методы для FAQ
    public void openFaqAnswer(int index) {
        closeCookieBannerIfPresent();
        WebElement btn = driver.findElements(faqButtons).get(index);
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", btn);
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", btn);
    }

    public String getFaqAnswerText(int index) {
        WebElement answer = driver.findElements(faqAnswers).get(index);
        return answer.getText();
    }
}
