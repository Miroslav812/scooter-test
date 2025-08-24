package tests;

import org.junit.jupiter.api.*;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import pageobject.MainPage;

import java.time.Duration;

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
public class OrderTest extends BaseTest {

    private MainPage mainPage;

    @BeforeEach
    public void setUpTest() {
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        driver.get(baseUrl);
        mainPage = new MainPage(driver);
    }

    @Test
    @DisplayName("Позитивный сценарий заказа - кнопка сверху")
    public void makeOrderFromTopButton() {
        mainPage.clickTopOrderButton();
        fillOrderForm("Иван", "Москва", "01.01.2025", "Чёрный");
        checkOrderSuccess();
    }

    @Test
    @DisplayName("Позитивный сценарий заказа - кнопка снизу")
    public void makeOrderFromBottomButton() {
        mainPage.clickBottomOrderButton();
        fillOrderForm("Мария", "Санкт-Петербург", "02.02.2025", "Красный");
        checkOrderSuccess();
    }

    // Метод заполнения формы заказа
    private void fillOrderForm(String name, String city, String date, String color) {
        driver.findElement(By.cssSelector("input[name='name']")).sendKeys(name);
        driver.findElement(By.cssSelector("input[name='city']")).sendKeys(city);
        driver.findElement(By.cssSelector("input[name='date']")).sendKeys(date);
        driver.findElement(By.cssSelector("input[value='" + color + "']")).click();
        driver.findElement(By.cssSelector(".Order_ConfirmButton")).click();
    }

    // Проверка успешного заказа
    private void checkOrderSuccess() {
        Assertions.assertTrue(driver.findElement(By.cssSelector(".Order_Success")).isDisplayed(),
                "Сообщение об успешном заказе не отображается");
    }
}