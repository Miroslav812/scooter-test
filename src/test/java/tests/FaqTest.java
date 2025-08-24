package tests;

import org.junit.jupiter.api.*;
import org.openqa.selenium.By;
import pageobject.MainPage;

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
public class FaqTest extends BaseTest {

    private MainPage mainPage;

    @BeforeEach
    public void setUpTest() {
        driver.get(baseUrl);
        mainPage = new MainPage(driver);
    }

    @Test
    @DisplayName("Проверка раскрытия всех ответов FAQ")
    public void checkFaqAnswersNotEmpty() {
        // Получаем список всех вопросов FAQ
        int faqCount = driver.findElements(By.cssSelector(".accordion__button")).size();

        for (int i = 0; i < faqCount; i++) {
            // Клик по вопросу
            driver.findElements(By.cssSelector(".accordion__button")).get(i).click();

            // Проверка, что ответ отображается
            String answerText = driver.findElements(By.cssSelector(".accordion__panel")).get(i).getText();
            Assertions.assertFalse(answerText.isEmpty(), "Ответ на вопрос #" + (i + 1) + " пустой");

            // Можно закрывать вопрос после проверки
            driver.findElements(By.cssSelector(".accordion__button")).get(i).click();
        }
    }
}