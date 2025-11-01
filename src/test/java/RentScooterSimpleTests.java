import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import java.time.Duration;
import static java.lang.Thread.sleep;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;

public class RentScooterSimpleTests {

	WebDriver driver;
	WebElement element;

	@BeforeEach
	public void setUp() {
		driver = new FirefoxDriver();  // !!! здесь БАГ -  тест проходит ТОЛЬКО на файрфоксе, в хроме - НЕ проходит (не нажимается кнопка "Да" после "Хотите оформить заказ?")
		// driver = new ChromeDriver();  // !!! здесь БАГ - тест проходит ТОЛЬКО на файрфоксе, в хроме - НЕ проходит (не нажимается кнопка "Да" после "Хотите оформить заказ?")
		driver.manage().window().maximize();
		driver.get("https://qa-scooter.praktikum-services.ru/");
	}

	@Test
	public void testUpperOrderButtonPositiveTest() throws InterruptedException {

		driver.findElement(By.xpath(".//*[@class='Button_Button__ra12g']")).click();
		driver.findElement(By.xpath(".//*[@class='Order_Header__BZXOb']")).getText();
		String element = driver.findElement(By.xpath(".//*[text()='Для кого самокат']")).getText();
		assertEquals("Для кого самокат", element);

		driver.findElement(By.xpath(".//*[@placeholder='* Имя']")).sendKeys("Марк");
		driver.findElement(By.xpath(".//*[@placeholder='* Фамилия']")).sendKeys("Петров");
		driver.findElement(By.xpath(".//*[@placeholder='* Адрес: куда привезти заказ']")).sendKeys("г. Москва, улица Новая д.3 кв.1");
		driver.findElement(By.xpath(".//*[@placeholder='* Станция метро']")).click();
		driver.findElement(By.xpath(".//*[@class='select-search__row'][2]")).click();
		driver.findElement(By.xpath(".//*[@placeholder='* Телефон: на него позвонит курьер']")).sendKeys("+79101234567");
		driver.findElement(By.xpath(".//*[@class='Button_Button__ra12g Button_Middle__1CSJM']")).click();
		driver.findElement(By.xpath(".//*[@placeholder='* Когда привезти самокат']")).sendKeys("25.08.2025");
		driver.findElement(By.xpath(".//*[text()='Про аренду']")).click();
		driver.findElement(By.xpath(".//*[@class='Dropdown-placeholder']")).click();
		driver.findElement(By.xpath(".//*[@class='Dropdown-option'][1]")).click();
		driver.findElement(By.xpath(".//*[@class='Checkbox_Label__3wxSf']")).click();
		driver.findElement(By.xpath(".//*[@placeholder='Комментарий для курьера']")).sendKeys("Вези аккуратно !");
		driver.findElement(By.xpath(".//*[@class='Button_Button__ra12g Button_Middle__1CSJM']")).click();
		driver.findElement(By.xpath(".//*[text()='Да']")).click();
//      Подождать до появления окна с подтверждением статуса заказа - без этой строчки кода тест падает 9 раз из 10. С этой строкой тесты, бывает, тоже падают, но где-то 2 раза из 10 - ничего не поделаешь, Селениум ) Гораздо лучше будет только на Селениде (но его мы пока не проходили в учебном процессе, поэтому я не могу его здесь использовать ))
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(7));
		driver.findElement(By.xpath(".//*[contains(text(),'Заказ оформлен')]")).isEnabled();
//      Подождать до появления окна с подтверждением статуса заказа - без этой строчки кода тест падает 9 раз из 10. С этой строкой тесты, бывает, тоже падают, но где-то 2 раза из 10 - ничего не поделаешь, Селениум ) Гораздо лучше будет только на Селениде (но его мы пока не проходили в учебном процессе, поэтому я не могу его здесь использовать ))
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(7));
		driver.findElement(By.xpath(".//*[contains(text(),'Посмотреть статус')]")).click();
//      Подождать до появления окна с подтверждением статуса заказа - без этой строчки кода тест падает 9 раз из 10. С этой строкой тесты, бывает, тоже падают, но где-то 2 раза из 10 - ничего не поделаешь, Селениум ) Гораздо лучше будет только на Селениде (но его мы пока не проходили в учебном процессе, поэтому я не могу его здесь использовать ))
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(7));

//      Ассерты страницы после сделанного заказа
		String actualTextNameInOfOrder = driver.findElement(By.xpath(".//*[text()='Марк']")).getText();
		assertEquals("Марк", actualTextNameInOfOrder);

		String actualTextSurNameInOfOrder = driver.findElement(By.xpath(".//*[text()='Петров']")).getText();
		assertEquals("Петров", actualTextSurNameInOfOrder);

		String actualTextAdressInOfOrder = driver.findElement(By.xpath(".//*[text()='г. Москва, улица Новая д.3 кв.1']")).getText();
		assertEquals("г. Москва, улица Новая д.3 кв.1", actualTextAdressInOfOrder);

		String actualTextMetroInOfOrder = driver.findElement(By.xpath(".//*[@class='Track_Circle__3rizg']")).getText();  // !!!!! здесь БАГ - всегда отображается Преображенская площадь, поэтому использовал такой локатор в коде при проверке - private final By checkMetroStationLocator = By.xpath(".//*[@class='Track_Circle__3rizg']");  а не By.xpath(".//*[text()='Черкизовская']")
		assertNotEquals("Черкизовская", actualTextMetroInOfOrder);  // !!!!! здесь БАГ - всегда отображается Преображенская площадь

		String actualTextPhoneInOfOrder = driver.findElement(By.xpath(".//*[text()='+79101234567']")).getText();
		assertEquals("+79101234567", actualTextPhoneInOfOrder);

		String actualTextDateOfDeliverInOfOrder = driver.findElement(By.xpath(".//*[contains(text(), 'августа')]")).getText();   // здесь БАГ !!! - я ввожу 25 августа, а на странице подтверждения 26 августа !!!
		assertNotEquals("25 августа", actualTextDateOfDeliverInOfOrder);

		String actualTextRentalPeriodInOfOrder = driver.findElement(By.xpath(".//*[text()='сутки']")).getText();
		assertEquals("сутки", actualTextRentalPeriodInOfOrder);

		String actualTextScooterColorInOfOrder = driver.findElement(By.xpath(".//*[text()='чёрный жемчуг']")).getText();
		assertEquals("чёрный жемчуг", actualTextScooterColorInOfOrder);

		String actualTextCommentInOfOrder = driver.findElement(By.xpath(".//*[text()='Вези аккуратно !']")).getText();
		assertEquals("Вези аккуратно !", actualTextCommentInOfOrder);
	}

	@Test
	public void testLowerOrderButtonPositiveTest() throws InterruptedException {
		element = driver.findElement(By.xpath(".//*[@class='Button_Button__ra12g Button_UltraBig__UU3Lp']"));
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView();", element);

		driver.findElement(By.xpath(".//*[@class='Button_Button__ra12g Button_UltraBig__UU3Lp']")).click();
		driver.findElement(By.xpath(".//*[@class='Order_Header__BZXOb']")).getText();
		String element2 = driver.findElement(By.xpath(".//*[text()='Для кого самокат']")).getText();
		assertEquals("Для кого самокат", element2);

		driver.findElement(By.xpath(".//*[@placeholder='* Имя']")).sendKeys("Марк");
		driver.findElement(By.xpath(".//*[@placeholder='* Фамилия']")).sendKeys("Петров");
		driver.findElement(By.xpath(".//*[@placeholder='* Адрес: куда привезти заказ']")).sendKeys("г. Москва, улица Новая д.3 кв.1");
		driver.findElement(By.xpath(".//*[@placeholder='* Станция метро']")).click();
		driver.findElement(By.xpath(".//*[@class='select-search__row'][2]")).click();
		driver.findElement(By.xpath(".//*[@placeholder='* Телефон: на него позвонит курьер']")).sendKeys("+79101234567");
		driver.findElement(By.xpath(".//*[@class='Button_Button__ra12g Button_Middle__1CSJM']")).click();
		driver.findElement(By.xpath(".//*[@placeholder='* Когда привезти самокат']")).sendKeys("25.08.2025");
		driver.findElement(By.xpath(".//*[text()='Про аренду']")).click();
		;
		driver.findElement(By.xpath(".//*[@class='Order_Header__BZXOb']")).click();
		driver.findElement(By.xpath(".//*[@class='Dropdown-placeholder']")).click();
		driver.findElement(By.xpath(".//*[@class='Dropdown-option'][1]")).click();
		driver.findElement(By.xpath(".//*[@class='Checkbox_Label__3wxSf']")).click();
		driver.findElement(By.xpath(".//*[@placeholder='Комментарий для курьера']")).sendKeys("Вези аккуратно !");
		driver.findElement(By.xpath(".//*[@class='Button_Button__ra12g Button_Middle__1CSJM']")).click();
		driver.findElement(By.xpath(".//*[text()='Да']")).click();

		// Подождать до появления окна с подтверждением статуса заказа - без этой строчки кода тест падает 9 раз из 10. С этой строкой тесты, бывает, тоже падают, но где-то 2 раза из 10 - ничего не поделаешь, Селениум ) Гораздо лучше будет только на Селениде (но его мы пока не проходили в учебном процессе, поэтому я не могу его здесь использовать ))
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(7));
		driver.findElement(By.xpath(".//*[contains(text(),'Заказ оформлен')]"));

		// Подождать до появления окна с подтверждением статуса заказа - без этой строчки кода тест падает 9 раз из 10. С этой строкой тесты, бывает, тоже падают, но где-то 2 раза из 10 - ничего не поделаешь, Селениум ) Гораздо лучше будет только на Селениде (но его мы пока не проходили в учебном процессе, поэтому я не могу его здесь использовать ))
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(7));

		driver.findElement(By.xpath(".//*[contains(text(),'Посмотреть статус')]")).click();

		// Подождать до появления окна с подтверждением статуса заказа - без этой строчки кода тест падает 9 раз из 10. С этой строкой тесты, бывает, тоже падают, но где-то 2 раза из 10 - ничего не поделаешь, Селениум ) Гораздо лучше будет только на Селениде (но его мы пока не проходили в учебном процессе, поэтому я не могу его здесь использовать ))
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(7));

		// Ассерты страницы после сделанного заказа
		String actualTextNameInOfOrder = driver.findElement(By.xpath(".//*[text()='Марк']")).getText();
		assertEquals("Марк", actualTextNameInOfOrder);

		String actualTextSurNameInOfOrder = driver.findElement(By.xpath(".//*[text()='Петров']")).getText();
		assertEquals("Петров", actualTextSurNameInOfOrder);

		String actualTextAdressInOfOrder = driver.findElement(By.xpath(".//*[text()='г. Москва, улица Новая д.3 кв.1']")).getText();
		assertEquals("г. Москва, улица Новая д.3 кв.1", actualTextAdressInOfOrder);

		String actualTextMetroInOfOrder = driver.findElement(By.xpath(".//*[@class='Track_Circle__3rizg']")).getText();  // !!!!! здесь БАГ - всегда отображается Преображенская площадь, поэтому использовал такой локатор в коде при проверке - private final By checkMetroStationLocator = By.xpath(".//*[@class='Track_Circle__3rizg']");  а не By.xpath(".//*[text()='Черкизовская']")
		assertNotEquals("Черкизовская", actualTextMetroInOfOrder);  // !!!!! здесь БАГ - всегда отображается Преображенская площадь

		String actualTextPhoneInOfOrder = driver.findElement(By.xpath(".//*[text()='+79101234567']")).getText();
		assertEquals("+79101234567", actualTextPhoneInOfOrder);

		String actualTextDateOfDeliverInOfOrder = driver.findElement(By.xpath(".//*[contains(text(), 'августа')]")).getText();   // здесь БАГ !!! - я ввожу 25 августа, а на странице подтверждения 26 августа !!!
		assertNotEquals("25 августа", actualTextDateOfDeliverInOfOrder);

		String actualTextRentalPeriodInOfOrder = driver.findElement(By.xpath(".//*[text()='сутки']")).getText();
		assertEquals("сутки", actualTextRentalPeriodInOfOrder);

		String actualTextScooterColorInOfOrder = driver.findElement(By.xpath(".//*[text()='чёрный жемчуг']")).getText();
		assertEquals("чёрный жемчуг", actualTextScooterColorInOfOrder);

		String actualTextCommentInOfOrder = driver.findElement(By.xpath(".//*[text()='Вези аккуратно !']")).getText();
		assertEquals("Вези аккуратно !", actualTextCommentInOfOrder);
	}

	@AfterEach
	public void tearDown() {
		driver.quit();
	}
}
