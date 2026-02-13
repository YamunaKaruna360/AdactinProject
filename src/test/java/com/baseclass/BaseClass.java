package com.baseclass;

    import java.awt.AWTException;
	import java.awt.Robot;
	import java.awt.event.KeyEvent;
	import java.io.File;
	import java.io.FileInputStream;
	import java.io.IOException;
	import java.text.SimpleDateFormat;
	import java.time.Duration;
	import java.util.Date;
	import java.util.List;
	import java.util.Set;

	import org.apache.commons.io.FileUtils;
	import org.apache.poi.ss.usermodel.Cell;
	import org.apache.poi.ss.usermodel.DateUtil;
	import org.apache.poi.ss.usermodel.Row;
	import org.apache.poi.ss.usermodel.Sheet;
	import org.apache.poi.ss.usermodel.Workbook;
	import org.apache.poi.xssf.usermodel.XSSFWorkbook;
	import org.openqa.selenium.Alert;
	import org.openqa.selenium.JavascriptExecutor;
	import org.openqa.selenium.OutputType;
	import org.openqa.selenium.TakesScreenshot;
	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.WebElement;
	import org.openqa.selenium.chrome.ChromeDriver;
	import org.openqa.selenium.interactions.Actions;
	import org.openqa.selenium.support.ui.Select;
	import org.openqa.selenium.support.ui.WebDriverWait;

	public class BaseClass {
		//private static final List<WebElement> b = null;
		public static WebDriver driver;
		public static void openChromeBrowser() {
			driver =new ChromeDriver();
			driver.manage().window().maximize();
			}
		public static void launchUrl(String url) {
			driver.get(url);
		}
		public static void title() {
			driver.getTitle();
		}
		public static void currentUrl() {
			driver.getCurrentUrl();
		}
		public static void sendKeys(WebElement ref,String data) {
			ref.sendKeys(data);
			}
		public static void click(WebElement ref) {
			ref.click();
		}
		public static void keyEnter() throws AWTException {
			Robot rob = new Robot();
			rob.keyPress(KeyEvent.VK_ENTER);
			rob.keyRelease(KeyEvent.VK_ENTER );
		}
		public static void keyTab()throws AWTException {
			Robot rob = new Robot();
			rob.keyPress(KeyEvent.VK_TAB);
			rob.keyRelease(KeyEvent.VK_TAB);
		}
		public static void keyShift()throws AWTException {
			Robot rob = new Robot();
			rob.keyPress(KeyEvent.VK_SHIFT);
			rob.keyRelease(KeyEvent.VK_SHIFT);
		}
		public static void keyControl()throws AWTException {
			Robot rob = new Robot();
			rob.keyPress(KeyEvent.VK_CONTROL);
			rob.keyRelease(KeyEvent.VK_CONTROL);
		}
		public static void selectIndex(WebElement element,int index) {
			Select sel = new Select(element);
			sel.selectByIndex(index);
		}
		public static void selectValue(WebElement element, String value) {
			Select sel = new Select(element);
			sel.selectByValue(value);
		}
		public static void selectVisiableText(WebElement element, String value) {
			Select sel = new Select(element);
			sel.selectByVisibleText(value);
		}
		public static void selectContainsVisiableText(WebElement element, String value) {
			Select sel = new Select(element);
			sel.selectByContainsVisibleText(value);
		}
		public static void deselectIndex(WebElement element, int index) {
			Select sel = new Select(element);
			sel.deselectByIndex(index);
		}
		public static void deselectValue(WebElement element, String value) {
			Select sel = new Select(element);
			sel.deselectByValue(value);
		}
		public static void deselectVisiableText(WebElement element, String value) {
			Select sel = new Select(element);
			sel.deselectByVisibleText(value);
		}
		public static void deslectAll(WebElement element) {
			Select sel = new Select(element);
			sel.deselectAll();
		}
		public static void multiple(WebElement element) {
			Select sel = new Select(element);
			sel.isMultiple();
		}
		public static List<WebElement> allSelectOptions(WebElement element){
			Select sel = new Select(element);
			List<WebElement> a = sel.getAllSelectedOptions();
			return a;
		}
		public static void firstOption(WebElement element) {
			Select sel = new Select(element);
			sel.getFirstSelectedOption();
		}
		public static void options(WebElement element) {
			Select sel = new Select(element);
			sel.getOptions();
		}
		public static void alertAccept(WebElement element) {
			Alert al = driver.switchTo().alert();
			al.accept();
		}
		public static void alertDismiss(WebElement element) {
			Alert al = driver.switchTo().alert();
			al.dismiss();
		}
		public static void text(WebElement element) {
			Alert al = driver.switchTo().alert();
			al.getText();
		}
		public static void mouseClick(WebElement element) {
			Actions action =new Actions(driver);
			action.moveToElement(element).perform();
		}
		public static void rightClick(WebElement element) {
			Actions action =new Actions(driver);
			action.contextClick(element).perform();
		}
		public static void doubleClicks(WebElement element) {
			Actions action =new Actions(driver);
			action.doubleClick(element).perform();
		}
		public static void drag(WebElement source,WebElement target) {
			Actions action =new Actions(driver);
			action.dragAndDrop(source,target).perform();
		}
		public static void takesScreenShot(String name) throws IOException {
			TakesScreenshot ts =(TakesScreenshot)driver;
			File src = ts.getScreenshotAs(OutputType.FILE);
			File dest = new File("C:\\Users\\Yamuna K\\eclipse-workspace\\Adactin\\Screenshort\\"+name+".png");
			FileUtils.copyFile(src, dest);
		}
		public static void jsSendKeys(WebElement element, String data) {
	        JavascriptExecutor js = (JavascriptExecutor) driver;
	        js.executeScript("arguments[0].setAttribute('value','"+data+"')", element);
	    }
		public static void jsClick(WebElement element) {
		     JavascriptExecutor js = (JavascriptExecutor) driver;
		     js.executeScript("arguments[0].click()", element);
		}
		public static void scroll(WebElement ref) {
		      JavascriptExecutor js = (JavascriptExecutor) driver;
		      js.executeScript("arguments[0].scrollIntoView()", ref);
		}
		public static void implicitWait(int seconds) {
		      driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(seconds));
		}
		public static void explicitWait( int seconds) {
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(seconds));
	    }
		public static void windowUrl(String url) {
			driver.switchTo().window(url);
		}
		public static void windowTitle(String title) {
			driver.switchTo().window(title);
		}
		public static void windowId(String windowid) {
			driver.switchTo().window(windowid);
		}
		public static void allWindowId() {
			Set<String> allWindow = driver.getWindowHandles();
		}
		public static void parentId() {
			String parId = driver.getWindowHandle();
		}
		public static void getParentWindow() {
		     String parentWindowId = driver.getWindowHandle();
		}
		public static void frameIndex(int index) {
			WebDriver frame = driver.switchTo().frame(index);
		}
		public static void frameLocator(String name) {
			WebDriver frame = driver.switchTo().frame(name);
		}
		public static void frameWebEle(WebElement element) {
			WebDriver frame = driver.switchTo().frame(element);
		}
		public static String dataDrivenFile(String name,int ro,int ce) throws IOException {
	File file = new File("C:\\Users\\Yamuna K\\eclipse-workspace\\Adactin_Cucumber\\ExcelSheet\\Book1.xlsx");
	//C:\\Users\\Yamuna K\\eclipse-workspace\\FrameWorkes1\\DataDriven\\Book1.xlsx
	//C:\Users\Yamuna K\eclipse-workspace\Adactin_Cucumber\ExcelSheet\Book1.xlsx
			FileInputStream f = new FileInputStream(file);
			Workbook w =new XSSFWorkbook(f);
			Sheet se = w.getSheet(name);
			Row r = se.getRow(ro);
			Cell c = r.getCell(ce);
			
			int type =c.getCellType();
			String value="";
			if(type==1) {
				value =c.getStringCellValue();
				}
			else if (DateUtil.isCellDateFormatted(c)) {
				Date dd = c.getDateCellValue();
				SimpleDateFormat s =new SimpleDateFormat("dd-MM-YYYY");
			}
			else {
				double num = c.getNumericCellValue();
				long l=(long)num;
				value =String.valueOf(l);
				}
			return value;
			}
		public static void Frame1() {
			driver.switchTo().parentFrame();
		}
		public static void Frame2() {
			driver.switchTo().defaultContent();
		}
		public static void closeBrowser() {
			driver.close();
		}
		public static void quitBrowser() {
			driver.quit();
		}
	}