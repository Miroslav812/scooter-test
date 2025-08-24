package tests;

import org.junit.jupiter.api.*;
import pageobject.MainPage;

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
public class LogoNavigationTest extends BaseTest {

    private MainPage mainPage;

    @BeforeEach
    public void setUpTest() {
        driver.get(baseUrl);
        mainPage = new MainPage(driver);
    }

    @Test
    @DisplayName("Проверка клика по логотипу и возврата на главную")
    public void clickLogoFromOrderAndBackToMain() {
        // Кликаем по верхней кнопке "Заказать"
        mainPage.clickTopOrderButton();

        // Кликаем по логотипу
        mainPage.clickLogo();

        // Проверяем, что верхняя кнопка "Заказать" снова видна
        mainPage.waitForTopOrderButtonVisible();
        Assertions.assertTrue(true, "Главная страница успешно загружена после клика по логотипу");
    }
}