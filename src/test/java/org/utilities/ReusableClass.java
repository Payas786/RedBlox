package org.utilities;

import java.awt.Robot;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;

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

public class ReusableClass {
	
	
	public static WebDriver driver;
	public static TakesScreenshot ts;
	public static Actions a;
	public static Select s;
	public static Alert alert;
	public static Robot r;
	public static JavascriptExecutor js;

	public static void browserConfiguration() {

		driver = new ChromeDriver();

	}

	public static void launchBrowser(String url) {

		driver.get(url);

	}

	public static void maxWindow() {

		driver.manage().window().maximize();

	}

	public static void implicitlyWaits(long time) {

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(time));

	}

	public static void fillTextBox(WebElement element, String values) {

		element.sendKeys(values);

	}

	public static void buttonClick(WebElement element) {

		element.click();

	}

	public static void time(long time) throws InterruptedException {
		
		Thread.sleep(time);

	}
	
	public static void JavascriptExecutor(String command, WebElement element) {
		
		js = (JavascriptExecutor) driver;
		js.executeScript(command, element);

	}
	
	public static void screenShort(String locationAndFileName) throws IOException {

		ts = (TakesScreenshot) driver;
		File source = ts.getScreenshotAs(OutputType.FILE);
		File destination = new File(locationAndFileName);

		FileUtils.copyFile(source, destination);

	}

	public static void moveToElement(WebElement element) {

		a = new Actions(driver);
		a.moveToElement(element).perform();
	}

	public static void dragAndDrop(WebElement source, WebElement destination) {

		a = new Actions(driver);
		a.dragAndDrop(source, destination).perform();

	}

	public static void dropDown(WebElement element, String visibleText) {

		s = new Select(element);
		s.selectByVisibleText(visibleText);

	}

	public static void CloseBrowser() {

		driver.close();

	}

	public static void frames(WebElement element) {

		driver.switchTo().frame(element);

	}

	public static void alert() {

		driver.switchTo().alert();
		alert.accept();

	}

	public static String excelData(String fileLocation, String sheet, int row, int cell) throws IOException {

		// File location

		File f = new File(fileLocation);

		// read File

		FileInputStream fis = new FileInputStream(f);

		// file format

		// upcasting
		Workbook w = new XSSFWorkbook(fis);

		// getSheet

		Sheet s = w.getSheet(sheet);

		Row r = s.getRow(row);

		Cell c = r.getCell(cell);

		String value = "";

		// get the string cell value only

		if (c.getCellType() == 1) { // String

			value = c.getStringCellValue();
			// System.out.println(value);
		}

		// To get the date Cell value

		else if (DateUtil.isCellDateFormatted(c)) {

			Date dd = c.getDateCellValue();
			SimpleDateFormat sd = new SimpleDateFormat("DD/MMM/YY");
			value = sd.format(dd);
			// System.out.println(value);

		}

		// To get the Numerical Cell value
		else {

			double num = c.getNumericCellValue();

			long l = (long) num;

			value = String.valueOf(l);
			// System.out.println(value);

		}

		return value;
	}

}
