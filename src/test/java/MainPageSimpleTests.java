import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class MainPageSimpleTests {

	private WebDriver driver;

	@BeforeEach
	public void setUp() {

		driver = new ChromeDriver();
// Открыть окно браузера полностью на весь экран - можно так (2 вариант)
		driver.manage().window().maximize();
// Войти на Главную страницу
		driver.get("https://qa-scooter.praktikum-services.ru/");
	}

	@Test
	public void testSectionQuestionAboutMain() {
// Найти элемент по локатору
		String actualResult = driver.findElement(By.xpath(".//*[@class='Home_FourPart__1uthg']//*[text()='Вопросы о важном']")).getText();
// Проверить соответствие текста по элементу
		assertEquals("Вопросы о важном", actualResult);
	}

	@Test
	public void testSectionHowMuchCost() {
// Прокрутить страницу до искомого элемента
		WebElement element = driver.findElement(By.xpath(".//*[text()='Сколько это стоит? И как оплатить?']"));
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView();", element);
//	Кликнуть на искомый элемент
		driver.findElement(By.xpath(".//*[text()='Сколько это стоит? И как оплатить?']")).click();
// Проверить, что после клика отображается текст
		String actualResult = driver.findElement(By.xpath(".//*[text()='Сутки — 400 рублей. Оплата курьеру — наличными или картой.']")).getText();
// Проверить соответствие текста по элементу
		assertEquals("Сутки — 400 рублей. Оплата курьеру — наличными или картой.", actualResult);
	}

	@Test
	public void testIwantSeveralScootersCanI() {
// Прокрутить страницу до искомого элемента
		WebElement element = driver.findElement(By.xpath(".//*[text()='Хочу сразу несколько самокатов! Так можно?']"));
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView();", element);
//	Кликнуть на искомый элемент
		driver.findElement(By.xpath(".//*[text()='Хочу сразу несколько самокатов! Так можно?']")).click();
// Проверить, что после клика отображается текст
		String actualResult = driver.findElement(By.xpath(".//*[text()='Пока что у нас так: один заказ — один самокат. Если хотите покататься с друзьями, можете просто сделать несколько заказов — один за другим.']")).getText();
// Проверить соответствие текста по элементу
		assertEquals("Пока что у нас так: один заказ — один самокат. Если хотите покататься с друзьями, можете просто сделать несколько заказов — один за другим.", actualResult);
	}

	@Test
	public void testHowRentTimeCalculate() {
// Прокрутить страницу до искомого элемента
		WebElement element = driver.findElement(By.xpath(".//*[text()='Как рассчитывается время аренды?']"));
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView();", element);
//	Кликнуть на искомый элемент
		driver.findElement(By.xpath(".//*[text()='Как рассчитывается время аренды?']")).click();
// Проверить, что после клика отображается текст
		String actualResult = driver.findElement(By.xpath(".//*[text()='Допустим, вы оформляете заказ на 8 мая. Мы привозим самокат 8 мая в течение дня. Отсчёт времени аренды начинается с момента, когда вы оплатите заказ курьеру. Если мы привезли самокат 8 мая в 20:30, суточная аренда закончится 9 мая в 20:30.']")).getText();
// Проверить соответствие текста по элементу
		assertEquals("Допустим, вы оформляете заказ на 8 мая. Мы привозим самокат 8 мая в течение дня. Отсчёт времени аренды начинается с момента, когда вы оплатите заказ курьеру. Если мы привезли самокат 8 мая в 20:30, суточная аренда закончится 9 мая в 20:30.", actualResult);
	}

	@Test
	public void testCanIrentscooterRigttNow() {
// Прокрутить страницу до искомого элемента
		WebElement element = driver.findElement(By.xpath(".//*[text()='Можно ли заказать самокат прямо на сегодня?']"));
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView();", element);
//	Кликнуть на искомый элемент
		driver.findElement(By.xpath(".//*[text()='Можно ли заказать самокат прямо на сегодня?']")).click();
// Проверить, что после клика отображается текст
		String actualResult = driver.findElement(By.xpath(".//*[text()='Только начиная с завтрашнего дня. Но скоро станем расторопнее.']")).getText();
// Проверить соответствие текста по элементу
		assertEquals("Только начиная с завтрашнего дня. Но скоро станем расторопнее.", actualResult);
	}

	@Test
	public void testCanIextendRentOrReturnScooterEarly() {
// Прокрутить страницу до искомого элемента
		WebElement element = driver.findElement(By.xpath(".//*[text()='Можно ли продлить заказ или вернуть самокат раньше?']"));
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView();", element);
//	Кликнуть на искомый элемент
		driver.findElement(By.xpath(".//*[text()='Можно ли продлить заказ или вернуть самокат раньше?']")).click();
// Проверить, что после клика отображается текст
		String actualResult = driver.findElement(By.xpath(".//*[text()='Пока что нет! Но если что-то срочное — всегда можно позвонить в поддержку по красивому номеру 1010.']")).getText();
// Проверить соответствие текста по элементу
		assertEquals("Пока что нет! Но если что-то срочное — всегда можно позвонить в поддержку по красивому номеру 1010.", actualResult);
	}

	@Test
	public void testDoYouDeliverChargeWithScooter() {
// Прокрутить страницу до искомого элемента
		WebElement element = driver.findElement(By.xpath(".//*[text()='Вы привозите зарядку вместе с самокатом?']"));
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView();", element);
//	Кликнуть на искомый элемент
		driver.findElement(By.xpath(".//*[text()='Вы привозите зарядку вместе с самокатом?']")).click();
// Проверить, что после клика отображается текст
		String actualResult = driver.findElement(By.xpath(".//*[text()='Самокат приезжает к вам с полной зарядкой. Этого хватает на восемь суток — даже если будете кататься без передышек и во сне. Зарядка не понадобится.']")).getText();
// Проверить соответствие текста по элементу
		assertEquals("Самокат приезжает к вам с полной зарядкой. Этого хватает на восемь суток — даже если будете кататься без передышек и во сне. Зарядка не понадобится.", actualResult);
	}

	@Test
	public void testCanIcancelOrder() {
// Прокрутить страницу до искомого элемента
		WebElement element = driver.findElement(By.xpath(".//*[text()='Можно ли отменить заказ?']"));
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView();", element);
//	Кликнуть на искомый элемент
		driver.findElement(By.xpath(".//*[text()='Можно ли отменить заказ?']")).click();
// Проверить, что после клика отображается текст
		String actualResult = driver.findElement(By.xpath(".//*[text()='Да, пока самокат не привезли. Штрафа не будет, объяснительной записки тоже не попросим. Все же свои.']")).getText();
// Проверить соответствие текста по элементу
		assertEquals("Да, пока самокат не привезли. Штрафа не будет, объяснительной записки тоже не попросим. Все же свои.", actualResult);
	}

	@Test
	public void testIliveBehindeMkad() {
// Прокрутить страницу до искомого элемента
		WebElement element = driver.findElement(By.xpath(".//*[text()='Я жизу за МКАДом, привезёте?']"));  // !!! здесь орфографический БАГ - не "жизу", а "живу" !
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView();", element);
//	Кликнуть на искомый элемент
		driver.findElement(By.xpath(".//*[text()='Я жизу за МКАДом, привезёте?']")).click();
// Проверить, что после клика отображается текст
		String actualResult = driver.findElement(By.xpath(".//*[text()='Да, обязательно. Всем самокатов! И Москве, и Московской области.']")).getText();
// Проверить соответствие текста по элементу
		assertEquals("Да, обязательно. Всем самокатов! И Москве, и Московской области.", actualResult);
	}

	@AfterEach
	public void tearDown() {
// Закрыть окно браузера
		driver.quit();
	}
}
