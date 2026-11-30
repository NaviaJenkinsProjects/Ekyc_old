package com.stepdefinition;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.datatransfer.StringSelection;
import java.awt.event.InputEvent;
import java.awt.event.KeyEvent;
import java.io.IOException;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.baseclass.BaseClass;

import atu.testrecorder.ATUTestRecorder;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.cucumber.messages.types.Duration;

public class StepDefinition extends BaseClass {
	public static ATUTestRecorder recorder;
	private boolean proceedWithUpload = false;
	private boolean proceedWithUploadFS = false;

	@Given("User Launch Url")
	public void user_launch_url() {

		getUrl("https://open.navia.co.in/");

		// getUrl("https://open.navia.co.in/index-navia.php");
	}

	@Before
	public static void beforeStartTestCase() throws Exception {
		DateFormat dateFormat = new SimpleDateFormat("yy-MM-dd HH-mm-ss");
		Date date = new Date();
		recorder = new ATUTestRecorder("C:\\Users\\Kanniappan\\eclipse-workspace\\Ekyc\\Ekyc_VideoRecording",
				"RecordedVideo-" + dateFormat.format(date), false);
		recorder.start();

	}

	@After
	public static void afterTestCase() throws Exception {

		recorder.stop();

		driver.manage().deleteAllCookies();

	}

	@When("User Close The Current Window")
	public void user_close_the_current_window() throws InterruptedException {

		Thread.sleep(2000);

		driver.close();

		Thread.sleep(2000);

	}

	@Given("User Select The Next button")
	public void user_select_the_next_button() throws InterruptedException {

		Thread.sleep(2000);
		driver.findElement(By.xpath("//button[@id='submitform']")).click();
		Thread.sleep(2000);

	}

	@When("User Enter The mobile number {string} and Navigate Page")
	public void user_enter_the_mobile_number_and_navigate_page(String string) throws InterruptedException {

		Thread.sleep(4000);
		driver.findElement(By.xpath("(//input[@placeholder='Mobile Number'])[1]")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("(//input[@placeholder='Mobile Number'])[1]")).sendKeys(string);
		Thread.sleep(2000);

		driver.findElement(By.xpath("//button[text()='Get OTP']")).click();

		Thread.sleep(2000);

		((JavascriptExecutor) driver).executeScript("window.open('about:blank','_blank');");

		Set<String> windowHandles1 = driver.getWindowHandles();
		ArrayList<String> li1 = new ArrayList<String>(windowHandles1);

		int size = li1.size();
		System.out.println(size);

		driver.switchTo().window(li1.get(0));
		Thread.sleep(2000);

		driver.switchTo().window(li1.get(1));
		Thread.sleep(2000);

		driver.get("https://yopmail.com/en/");

		driver.navigate().to("https://yopmail.com/en/");

		WebElement yopMail = driver.findElement(By.xpath("//input[@placeholder='Enter your inbox here']"));
		yopMail.sendKeys("naviatestingmonicka@yopmail.com");

		Thread.sleep(1000);
		driver.findElement(By.xpath("//i[@class='material-icons-outlined f36']")).click();
		Thread.sleep(6000);

		WebElement refresh = driver.findElement(By.xpath("//button[@id='refresh']"));
		refresh.click();

		WebElement iframe = driver.findElement(By.xpath("//iframe[@id='ifmail']"));

		driver.switchTo().frame(iframe);

		Thread.sleep(3000);

		WebElement otp1 = driver.findElement(By.xpath("//div[@id='mail']//child::pre"));
		if (otp1.isDisplayed()) {

			String text = otp1.getText();
			System.err.println(text);

			String otp = null;
			Pattern pattern = Pattern.compile("\\b\\d{4}\\b"); // Matches four consecutive digits
			Matcher matcher = pattern.matcher(text);
			int count = 0;
			while (matcher.find()) {
				count++;
				if (count == 2) {
					otp = matcher.group();
					break;
				}
			}

			System.out.println("OTP: " + otp);

			String[] otpDigits = otp.split("");

			driver.switchTo().defaultContent();

			driver.switchTo().window(li1.get(0));
			Thread.sleep(5000);

			driver.findElement(By.xpath("(//input[@placeholder='Enter OTP'])[1]")).click();
			Thread.sleep(1000);
			driver.findElement(By.xpath("(//input[@placeholder='Enter OTP'])[1]")).sendKeys(otpDigits);
			Thread.sleep(1000);

			driver.findElement(By.xpath("//button[text()='Continue ']")).click();

			Thread.sleep(2000);

		}
	}

	@When("User enter mobile number {string} and Navigate to Next Page")
	public void user_enter_mobile_number_and_navigate_to_next_page(String string) throws InterruptedException {

		Thread.sleep(8000);
		driver.findElement(By.xpath("//input[@placeholder='Mobile Number']")).sendKeys(string);
		Thread.sleep(8000);

		driver.findElement(By.xpath("//button[@name='submitform']")).click();

		Thread.sleep(2000);

		((JavascriptExecutor) driver).executeScript("window.open('about:blank','_blank');");

		Set<String> windowHandles1 = driver.getWindowHandles();
		ArrayList<String> li1 = new ArrayList<String>(windowHandles1);

		int size = li1.size();
		System.out.println(size);

		driver.switchTo().window(li1.get(0));
		Thread.sleep(2000);

		driver.switchTo().window(li1.get(1));
		Thread.sleep(2000);

		driver.get("https://yopmail.com/en/");

		driver.navigate().to("https://yopmail.com/en/");

		WebElement yopMail = driver.findElement(By.xpath("//input[@placeholder='Enter your inbox here']"));
		yopMail.sendKeys("naviatestingmonicka@yopmail.com");

		Thread.sleep(1000);
		driver.findElement(By.xpath("//i[@class='material-icons-outlined f36']")).click();
		Thread.sleep(10000);

		WebElement refresh = driver.findElement(By.xpath("//button[@id='refresh']"));
		refresh.click();

		WebElement iframe = driver.findElement(By.xpath("//iframe[@id='ifmail']"));

		driver.switchTo().frame(iframe);

		Thread.sleep(3000);

		WebElement otp1 = driver.findElement(By.xpath("//div[@id='mail']//child::pre"));
		if (otp1.isDisplayed()) {

			String text = otp1.getText();
			System.err.println(text);

			String otp = null;
			Pattern pattern = Pattern.compile("\\b\\d{4}\\b"); // Matches four consecutive digits
			Matcher matcher = pattern.matcher(text);
			int count = 0;
			while (matcher.find()) {
				count++;
				if (count == 2) {
					otp = matcher.group();
					break;
				}
			}

			System.out.println("OTP: " + otp);

			String[] otpDigits = otp.split("");

			driver.switchTo().defaultContent();

			driver.switchTo().window(li1.get(0));
			Thread.sleep(5000);

			driver.findElement(By.xpath("(//input[@placeholder='Enter OTP'])[1]")).sendKeys(otpDigits);
			Thread.sleep(1000);

			//driver.findElement(By.xpath("//button[text()='Continue ']")).click();
			Thread.sleep(3000);

		}
	}

	@When("User click Aadhaar Enter Aadhaar number {string} and click next")
	public void user_click_aadhaar_enter_aadhaar_number_and_click_next(String string) throws InterruptedException {

		Thread.sleep(3000);

		WebElement element = driver.findElement(By.xpath("//a[text()='Aadhaar']//parent::div"));
		Actions a = new Actions(driver);

		a.moveToElement(element).perform();
		Thread.sleep(2000);

		a.doubleClick(element).perform();
//		       JavascriptExecutor js = (JavascriptExecutor) driver;
//		       Thread.sleep(2000);
//		       js.executeScript("arguments[0].click();", element);
		Thread.sleep(3000);

		driver.findElement(By.xpath("//input[@placeholder='Aadhaar Number*']")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//input[@placeholder='Aadhaar Number*']")).sendKeys(string);
		Thread.sleep(2000);

		driver.findElement(By.xpath("//button[@id='button']")).click();
		Thread.sleep(2000);

	}

	@When("User Verify Aadhaar Otp")
	public void user_verify_aadhaar_otp() throws IOException, InterruptedException {
		Thread.sleep(22000);
		Set<String> windowHandles1 = driver.getWindowHandles();
		ArrayList<String> li1 = new ArrayList<String>(windowHandles1);

		driver.switchTo().window(li1.get(1));

		Thread.sleep(13000);

		WebElement refresh = driver.findElement(By.xpath("//button[@id='refresh']"));
		refresh.click();

		WebElement iframe = driver.findElement(By.xpath("//iframe[@id='ifmail']"));

		driver.switchTo().frame(iframe);

		Thread.sleep(3000);

		WebElement otp1 = driver.findElement(By.xpath("//div[@id='mail']//child::pre"));
		if (otp1.isDisplayed()) {

			String text = otp1.getText();
			System.err.println(text);
			Thread.sleep(1000);

			// Directly capture the first occurrence of a 6-digit number
			String otp = null;
			Thread.sleep(1000);
			Pattern pattern = Pattern.compile("\\b\\d{6}\\b"); // Matches six consecutive digits
			Thread.sleep(2000);
			Matcher matcher = pattern.matcher(text);
			if (matcher.find()) {
				Thread.sleep(1000);
				otp = matcher.group(); // Capture the first match
			}
			Thread.sleep(1000);

			System.out.println("OTP: " + otp);

			driver.switchTo().window(li1.get(0));

			Thread.sleep(7000);

			driver.findElement(By.xpath("//input[@placeholder='OTP']")).sendKeys(otp);
			Thread.sleep(1000);

			driver.findElement(By.xpath("//button[@id='otp_button']")).click();

			Thread.sleep(1000);

		}
	}

	@When("User Verify Security pin {string}")
	public void user_verify_security_pin(String string) throws InterruptedException, AWTException {
		Thread.sleep(4000);

		driver.findElement(By.xpath("//input[@placeholder='Enter 6 digit security PIN*']")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//input[@placeholder='Enter 6 digit security PIN*']")).sendKeys(string);
		Thread.sleep(1000);

		driver.findElement(By.xpath("//button[@id='setpinButton']")).click();
		Thread.sleep(3000);

		for (int i = 0; i <= 7; i++) {
			Robot r = new Robot();
			Thread.sleep(1000);

			r.keyPress(KeyEvent.VK_DOWN);
			r.keyRelease(KeyEvent.VK_DOWN);

		}
		Thread.sleep(4000);

		WebElement element = driver.findElement(By.xpath("//input[@value='Allow']"));
		Actions d=new Actions(driver);
		Thread.sleep(1000);
		d.moveToElement(element).perform();
		Thread.sleep(1000);
		d.click(element).perform();
		
		Thread.sleep(1000);

	}

	@When("User enter Pan Card no {string} and click Next")
	public void user_enter_pan_card_no_and_click_next(String string) throws InterruptedException {
		Thread.sleep(3000);

		driver.findElement(By.xpath("//input[@id='panno']")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//input[@id='panno']")).sendKeys(string);
		Thread.sleep(1000);

		driver.findElement(By.xpath("//a[@id='submitform']")).click();
		Thread.sleep(2000);
	}

	@When("User click Bank Details Manually")
	public void user_click_bank_details_manually() throws InterruptedException, AWTException {

		Thread.sleep(10000);

		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0,500);");

		Thread.sleep(1000);

		js.executeScript("window.scrollBy(0,500);");

		Thread.sleep(3000);

		WebElement element = driver.findElement(By.xpath("//a[text()='Enter bank details manually ']"));
		Actions s=new Actions(driver);
		
		s.doubleClick(element).perform();
		Thread.sleep(1000);
		js.executeScript("window.scrollBy(0,500);");
		Thread.sleep(1000);
		js.executeScript("window.scrollBy(0,500);");

		Thread.sleep(3000);

	}

	@When("User enter Bank Account Number {string} and IFSC Code {string} and click Verify & Proceed")
	public void user_enter_bank_account_number_and_ifsc_code_and_click_verify_proceed(String string, String string2)
			throws AWTException, InterruptedException {

		Thread.sleep(2000);
		driver.findElement(By.xpath("//input[@id='bankacno']")).click();
		Thread.sleep(1000);

		driver.findElement(By.xpath("//input[@id='bankacno']")).sendKeys(string);
		Thread.sleep(1000);

		driver.findElement(By.xpath("//input[@id='bankifsc']")).click();
		Thread.sleep(1000);

		driver.findElement(By.xpath("//input[@id='bankifsc']")).sendKeys(string2);
		Thread.sleep(2000);

	}

	@When("User enter Bank MICR {string} and Bank Pincode {string} and click Verify & Proceed")
	public void user_enter_bank_micr_and_bank_pincode_and_click_verify_proceed(String string, String string2)
			throws AWTException, InterruptedException {

		Thread.sleep(3000);
		driver.findElement(By.xpath("//input[@name='bankmicr']")).click();
		Thread.sleep(1000);

		driver.findElement(By.xpath("//input[@name='bankmicr']")).sendKeys(string);
		Thread.sleep(1000);

		driver.findElement(By.xpath("//input[@name='bankpincode']")).click();
		Thread.sleep(1000);

		driver.findElement(By.xpath("//input[@name='bankpincode']")).sendKeys(string2);
		Thread.sleep(1000);

		Set<String> windowHandles = driver.getWindowHandles();
		ArrayList<String> tabs = new ArrayList<>(windowHandles);

		driver.switchTo().window(tabs.get(1));
		Thread.sleep(2000); // Perform actions if needed

		driver.close();

		driver.switchTo().window(tabs.get(0));
		Thread.sleep(2000);

//		for (int i = 0; i <= 6; i++) {
//			Robot r = new Robot();
//			Thread.sleep(1000);
//
//			r.keyPress(KeyEvent.VK_DOWN);
//			r.keyRelease(KeyEvent.VK_DOWN);
//
//		}
		Thread.sleep(5000);
		WebElement element = driver.findElement(By.xpath("//button[text()='Verify & Proceed ']"));

		Actions ac = new Actions(driver);
		ac.moveToElement(element).perform();
		Thread.sleep(1000);

		driver.findElement(By.xpath("//button[text()='Verify & Proceed ']")).click();

		Thread.sleep(1000);

		WebElement element2 = driver.findElement(By.xpath("//div[@class='nomii-btn']"));
		Thread.sleep(1000);
		if (element2.isDisplayed()) {
			Thread.sleep(2000);

			driver.findElement(By.xpath("//a[text()='Proceed Anyway']")).click();

		}

		Thread.sleep(3000);

	}

	@When("User Click The Verify and Proceed button")
	public void user_click_the_verify_and_proceed_button() throws InterruptedException {

		Thread.sleep(2000);

//		 Set<String> windowHandles = driver.getWindowHandles();
//	        ArrayList<String> tabs = new ArrayList<>(windowHandles);
//	        
//	        driver.switchTo().window(tabs.get(1));
//	        Thread.sleep(2000);  // Perform actions if needed
//	        
//	        driver.close();

//	        driver.switchTo().window(tabs.get(0));
//	        Thread.sleep(2000);

//		for (int i = 0; i <= 6; i++) {
//			Robot r = new Robot();
//			Thread.sleep(1000);
//
//			r.keyPress(KeyEvent.VK_DOWN);
//			r.keyRelease(KeyEvent.VK_DOWN);
//
//		}
		Thread.sleep(5000);
		WebElement element = driver.findElement(By.xpath("//button[text()='Verify & Proceed ']"));

		Actions ac = new Actions(driver);
		ac.moveToElement(element).perform();
		Thread.sleep(1000);

		driver.findElement(By.xpath("//button[text()='Verify & Proceed ']")).click();

		Thread.sleep(5000);

		WebElement element2 = driver.findElement(By.xpath("//div[@class='nomii-btn']"));
		Thread.sleep(1000);
		if (element2.isDisplayed()) {
			Thread.sleep(2000);

			driver.findElement(By.xpath("//a[text()='Proceed Anyway']")).click();

		}

		Thread.sleep(3000);

	}

	@When("User Click The Continue button")
	public void user_click_the_continue_button() throws InterruptedException {

		WebDriverWait wait = new WebDriverWait(driver, java.time.Duration.ofSeconds(40));

		// Wait for the element to be visible
		WebElement element = wait
				.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@value='Continue >>']")));

		// Click the element
		element.click();
		Thread.sleep(3000);

	}

	@When("User Click The Account Aggregator {string} button")
	public void user_click_the_account_aggregator_button(String string) throws InterruptedException, AWTException {
		Thread.sleep(10000);
		Actions action = new Actions(driver);
		
		Robot s=new Robot();
		
		s.keyPress(KeyEvent.VK_DOWN);
		s.keyRelease(KeyEvent.VK_DOWN);
		
		Thread.sleep(2000);
		
		s.keyPress(KeyEvent.VK_DOWN);
		s.keyRelease(KeyEvent.VK_DOWN);
		
        Thread.sleep(2000);
		
		s.keyPress(KeyEvent.VK_DOWN);
		s.keyRelease(KeyEvent.VK_DOWN);

		Thread.sleep(5000);
		WebElement data = driver.findElement(By.xpath("//a[text()='Proceed']"));
		Thread.sleep(1000);
		action.moveToElement(data).perform();

		Thread.sleep(2000);

		driver.findElement(By.xpath("//a[text()='Proceed']")).click();

		Thread.sleep(3000);

	}

//	
	@When("User Click The {string} Mail Id")
	public void user_click_the_mail_id(String string) throws InterruptedException {

		Thread.sleep(7000);

		driver.findElement(By.xpath("//input[@id='email']")).click();

		driver.findElement(By.xpath("//input[@id='email']")).sendKeys(string);

		Thread.sleep(2000);

		driver.findElement(By.xpath("//button[text()='Send OTP']")).click();
		Thread.sleep(2000);

		WebElement element = driver.findElement(By.xpath("(//a[text()='Okay'])[1]"));
		JavascriptExecutor js = (JavascriptExecutor) driver;
		Thread.sleep(2000);
		js.executeScript("arguments[0].click();", element);
		Thread.sleep(3000);

		Set<String> windowHandles1 = driver.getWindowHandles();
		ArrayList<String> li1 = new ArrayList<String>(windowHandles1);

		driver.switchTo().window(li1.get(1));
		Thread.sleep(2000);

		// driver.get("https://yopmail.com/en/");

		driver.navigate().to("https://yopmail.com/en/");

		Thread.sleep(2000);
		WebElement yopMail = driver.findElement(By.xpath("//input[@placeholder='Enter your inbox here']"));
		yopMail.sendKeys(string);

		Thread.sleep(1000);
		driver.findElement(By.xpath("//i[@class='material-icons-outlined f36']")).click();

		Thread.sleep(18000);

		WebElement refresh = driver.findElement(By.xpath("//button[@id='refresh']"));
		refresh.click();

		WebElement iframe = driver.findElement(By.xpath("//iframe[@id='ifmail']"));

		driver.switchTo().frame(iframe);

		Thread.sleep(3000);

		WebElement otp1 = driver.findElement(By.xpath("//div[@id='mail']"));
		if (otp1.isDisplayed()) {

			String text = otp1.getText();
			System.err.println(text);

			// Directly capture the first occurrence of a 6-digit number
			String otp = null;
			Pattern pattern = Pattern.compile("\\b\\d{4}\\b"); // Matches six consecutive digits
			Matcher matcher = pattern.matcher(text);
			if (matcher.find()) {
				otp = matcher.group(); // Capture the first match
			}

			System.out.println("OTP: " + otp);
			Thread.sleep(2000);

			driver.close();

			driver.switchTo().window(li1.get(0));

			Thread.sleep(5000);

			driver.findElement(By.xpath("(//input[@placeholder='Enter OTP'])[1]")).click();
			Thread.sleep(1000);
			driver.findElement(By.xpath("(//input[@placeholder='Enter OTP'])[1]")).sendKeys(otp);
			Thread.sleep(3000);

			driver.findElement(By.xpath("(//button[text()='Verify'])[3]")).click();

			Thread.sleep(6000);

			driver.findElement(By.xpath("//button[@id='submitform']")).click();
			Thread.sleep(5000);

		}
	}

	@When("User enter mail id {string} and navigate to gmail and get the otp and back to contact details verify the otp")
	public void user_enter_mail_id_and_navigate_to_gmail_and_get_the_otp_and_back_to_contact_details_verify_the_otp(
			String string) throws InterruptedException {

		Thread.sleep(5000);

		WebElement element = driver.findElement(By.xpath("//div[@class='nomi-img']"));

		if (element.isDisplayed()) {
			Thread.sleep(2000);

			driver.findElement(By.xpath("//a[text()='Proceed Anyway']")).click();
			Thread.sleep(2000);

			driver.findElement(By.xpath("//a[text()='Proceed']")).click();

			Thread.sleep(5000);

			WebElement element2 = driver.findElement(By.xpath("(//div[@role='alertdialog'])[1]"));

			if (element2.isDisplayed()) {
				Thread.sleep(5000);

				driver.findElement(By.xpath("//button[text()='OK']")).click();

				Thread.sleep(5000);

				Set<String> windowHandles1 = driver.getWindowHandles();
				ArrayList<String> li1 = new ArrayList<String>(windowHandles1);

				driver.switchTo().window(li1.get(1));
				Thread.sleep(2000);

				driver.get("https://yopmail.com/en/");

				driver.navigate().to("https://yopmail.com/en/");

				WebElement yopMail = driver.findElement(By.xpath("//input[@placeholder='Enter your inbox here']"));
				yopMail.sendKeys("naviatestingmonicka@yopmail.com");

				Thread.sleep(1000);
				driver.findElement(By.xpath("//i[@class='material-icons-outlined f36']")).click();
				Thread.sleep(000);

				driver.navigate().refresh();

				Thread.sleep(2000);

				WebElement refresh = driver.findElement(By.xpath("//button[@id='refresh']"));
				refresh.click();

				WebElement element4 = driver.findElement(By.xpath("//iframe[@name='ifinbox']"));

				driver.switchTo().frame(element4);

				driver.findElement(By.xpath("(//div[@class='m'])[1]")).click();

				driver.switchTo().defaultContent();

				Thread.sleep(2000);
				WebElement iframe = driver.findElement(By.xpath("//iframe[@id='ifmail']"));

				driver.switchTo().frame(iframe);
				Thread.sleep(5000);

				WebElement element33 = driver.findElement(By.xpath("//div[@id='mail']"));
				String text = element33.getText();
				System.out.println(text);

				if (text.contains("OTP to verify your Mobile Number")) {

					WebElement element3 = driver
							.findElement(By.xpath("//pre[contains(text(),'OTP to verify your Mobile Number')]"));
					String text2 = element3.getText();
					System.out.println("The OTP Message is " + text2);

					String otp = "";
					Pattern pattern = Pattern.compile("\\b\\d{6}\\b");
					Matcher matcher = pattern.matcher(text2);

					if (matcher.find()) {
						otp = matcher.group();
					}

					System.out.println("Extracted OTP: " + otp);
					String digit1 = String.valueOf(otp.charAt(0));
					String digit2 = String.valueOf(otp.charAt(1));
					String digit3 = String.valueOf(otp.charAt(2));
					String digit4 = String.valueOf(otp.charAt(3));
					String digit5 = String.valueOf(otp.charAt(4));
					String digit6 = String.valueOf(otp.charAt(5));

					// Print the stored values
					System.out.println("Individual digits of OTP:");
					System.out.println("Digit 1: " + digit1);
					System.out.println("Digit 2: " + digit2);
					System.out.println("Digit 3: " + digit3);
					System.out.println("Digit 4: " + digit4);
					System.out.println("Digit 5: " + digit5);
					System.out.println("Digit 6: " + digit6);

					driver.switchTo().defaultContent();

					driver.switchTo().window(li1.get(0));

					Thread.sleep(5000);

					driver.findElement(By.xpath("(//input[@autocomplete='one-time-code'])[1]")).sendKeys(digit1);
					Thread.sleep(1000);

					driver.findElement(By.xpath("(//input[@autocomplete='one-time-code'])[2]")).sendKeys(digit2);

					driver.findElement(By.xpath("(//input[@autocomplete='one-time-code'])[3]")).sendKeys(digit3);
					Thread.sleep(1000);

					driver.findElement(By.xpath("(//input[@autocomplete='one-time-code'])[4]")).sendKeys(digit4);
					Thread.sleep(1000);

					driver.findElement(By.xpath("(//input[@autocomplete='one-time-code'])[5]")).sendKeys(digit5);
					Thread.sleep(1000);

					driver.findElement(By.xpath("(//input[@autocomplete='one-time-code'])[6]")).sendKeys(digit6);

				}

				else {
					driver.switchTo().defaultContent();

					WebElement element5 = driver.findElement(By.xpath("//iframe[@name='ifinbox']"));

					driver.switchTo().frame(element5);

					driver.findElement(By.xpath("(//div[@class='m'])[2]")).click();

					driver.switchTo().defaultContent();
					Thread.sleep(2000);

					WebElement iframe2 = driver.findElement(By.xpath("//iframe[@id='ifmail']"));

					driver.switchTo().frame(iframe2);

					WebElement element6 = driver
							.findElement(By.xpath("//pre[contains(text(),'OTP to verify your Mobile Number')]"));

					String text2 = element6.getText();
					System.out.println("The OTP Message is " + text2);

					String otp = "";
					Pattern pattern = Pattern.compile("\\b\\d{6}\\b");
					Matcher matcher = pattern.matcher(text2);

					if (matcher.find()) {
						otp = matcher.group();
					}

					System.out.println("Extracted OTP: " + otp);
					String digit1 = String.valueOf(otp.charAt(0));
					String digit2 = String.valueOf(otp.charAt(1));
					String digit3 = String.valueOf(otp.charAt(2));
					String digit4 = String.valueOf(otp.charAt(3));
					String digit5 = String.valueOf(otp.charAt(4));
					String digit6 = String.valueOf(otp.charAt(5));

					// Print the stored values
					System.out.println("Individual digits of OTP:");
					System.out.println("Digit 1: " + digit1);
					System.out.println("Digit 2: " + digit2);
					System.out.println("Digit 3: " + digit3);
					System.out.println("Digit 4: " + digit4);
					System.out.println("Digit 5: " + digit5);
					System.out.println("Digit 6: " + digit6);

					driver.switchTo().defaultContent();

					driver.switchTo().window(li1.get(0));

					Thread.sleep(5000);

					Thread.sleep(5000);

					driver.findElement(By.xpath("(//input[@autocomplete='one-time-code'])[1]")).sendKeys(digit1);
					Thread.sleep(1000);

					driver.findElement(By.xpath("(//input[@autocomplete='one-time-code'])[2]")).sendKeys(digit2);
					Thread.sleep(1000);

					driver.findElement(By.xpath("(//input[@autocomplete='one-time-code'])[3]")).sendKeys(digit3);
					Thread.sleep(1000);

					driver.findElement(By.xpath("(//input[@autocomplete='one-time-code'])[4]")).sendKeys(digit4);
					Thread.sleep(1000);

					driver.findElement(By.xpath("(//input[@autocomplete='one-time-code'])[5]")).sendKeys(digit5);
					Thread.sleep(1000);

					driver.findElement(By.xpath("(//input[@autocomplete='one-time-code'])[6]")).sendKeys(digit6);

				}

				JavascriptExecutor js = (JavascriptExecutor) driver;
				js.executeScript("window.scrollBy(0, 500);");

				// Alternatively, scroll to the bottom of the page
				js.executeScript("window.scrollTo(0, document.body.scrollHeight);");

				Thread.sleep(5000);

				driver.findElement(By.xpath("//button[text()='Continue']")).click();
				Thread.sleep(5000);

				js.executeScript("document.body.style.zoom='0.5'");
				Thread.sleep(2000);

				WebElement iciciBank = driver.findElement(By.xpath("(//button[@type='button'])[2]"));

				Thread.sleep(2000);

				driver.findElement(By.xpath("//button[text()='Continue']")).click();
				Thread.sleep(2000);

				driver.findElement(By.xpath("//button[text()='Accept']")).click();

				Thread.sleep(6000);

			}
		}

		Actions action = new Actions(driver);

		WebElement data = driver.findElement(By.xpath("//a[text()='Proceed']"));

		action.moveToElement(data).perform();

		Thread.sleep(2000);

		driver.findElement(By.xpath("//a[text()='Proceed']")).click();

		Thread.sleep(7000);

		driver.findElement(By.xpath("//button[text()=' Send OTP ']")).click();

		Thread.sleep(20000);
		Set<String> windowHandles1 = driver.getWindowHandles();
		ArrayList<String> li1 = new ArrayList<String>(windowHandles1);

		driver.switchTo().window(li1.get(1));

		Thread.sleep(4000);

		WebElement refresh = driver.findElement(By.xpath("//button[@id='refresh']"));
		refresh.click();

		WebElement iframe = driver.findElement(By.xpath("//iframe[@id='ifmail']"));

		driver.switchTo().frame(iframe);

		Thread.sleep(4000);

		WebElement otp1 = driver.findElement(By.xpath("//div[@id='mail']//child::pre"));
		if (otp1.isDisplayed()) {

			String text = otp1.getText();
			System.err.println(text);

			// Directly capture the first occurrence of a 6-digit number
			String otp = null;
			Pattern pattern = Pattern.compile("\\b\\d{6}\\b"); // Matches six consecutive digits
			Matcher matcher = pattern.matcher(text);
			if (matcher.find()) {
				otp = matcher.group(); // Capture the first match
			}

			System.out.println("OTP: " + otp);

			driver.switchTo().window(li1.get(0));

			Thread.sleep(7000);

			driver.findElement(By.xpath("(//input[@autocomplete='new-password'])[1]")).click();
			Thread.sleep(1000);
			driver.findElement(By.xpath("(//input[@autocomplete='new-password'])[1]")).sendKeys(otp);
			Thread.sleep(2000);

			driver.findElement(By.xpath("//button[text()=' Login ']")).click();

			Thread.sleep(3000);

			js.executeScript("window.scrollBy(0, 500);");

			// Alternatively, scroll to the bottom of the page
			js.executeScript("window.scrollTo(0, document.body.scrollHeight);");

			Thread.sleep(3000);
			driver.findElement(By.xpath("//div[text()=' Approve ']")).click();

			Thread.sleep(2000);

			driver.findElement(By.xpath("//button[text()='Confirm']")).click();
//
			Thread.sleep(7000);

			driver.findElement(By.xpath("//input[@id='email']")).click();

			driver.findElement(By.xpath("//input[@id='email']")).sendKeys(string);

			Thread.sleep(2000);

			driver.findElement(By.xpath("//button[text()='Send OTP']")).click();
			Thread.sleep(2000);

			Set<String> windowHandles2 = driver.getWindowHandles();
			ArrayList<String> li2 = new ArrayList<String>(windowHandles2);

			driver.switchTo().window(li2.get(1));
			Thread.sleep(2000);

			driver.navigate().to(
					"https://accounts.google.com/v3/signin/identifier?continue=https%3A%2F%2Fmail.google.com%2Fmail%2F&ifkv=AeZLP98Nx4kb7r-4RZxGrVQtj5QaSyju8lo1mLNGcva6iZgbCc3ChrzQFN4cYcp73fpv9QjLsVGZ9w&rip=1&sacu=1&service=mail&flowName=GlifWebSignIn&flowEntry=ServiceLogin&dsh=S118533030%3A1734410613493850&ddm=1");

			Thread.sleep(2000);
			driver.findElement(By.xpath("//input[@type='email']")).sendKeys("ekycautomationtesting@gmail.com");

			driver.findElement(By.xpath("//span[text()='Next']")).click();
			Thread.sleep(6000);

			driver.findElement(By.xpath("//input[@type='password']")).sendKeys("NaviaAutomationTesting@24");
			Thread.sleep(2000);

			driver.findElement(By.xpath("//span[text()='Next']")).click();
			Thread.sleep(30000);

			Thread.sleep(5000);

			WebElement otp11 = driver.findElement(By.xpath(
					"(//span[text()='OTP Verification']//ancestor::td//following-sibling::span[contains(text(),'Dear')])[1]"));
			String text1 = otp11.getText();
			System.err.println(text1);

			String otp111 = null;
			Pattern pattern1 = Pattern.compile("\\b\\d{4}\\b"); // Matches four consecutive digits
			Matcher matcher1 = pattern.matcher(text1);
			if (matcher1.find()) {
				otp111 = matcher1.group();
			}

			System.out.println("OTP: " + otp1);

			String[] otpDigits = otp111.split("");

			// Store each digit in a separate variable
			String digit1 = otpDigits[0];
			String digit2 = otpDigits[1];
			String digit3 = otpDigits[2];
			String digit4 = otpDigits[3];

			// Print each digit
			System.out.println("Digit 1: " + digit1);
			System.out.println("Digit 2: " + digit2);
			System.out.println("Digit 3: " + digit3);
			System.out.println("Digit 4: " + digit4);
			Thread.sleep(5000);

			driver.findElement(
					By.xpath("(//span[text()='OTP Verification']//ancestor::td[1]//ancestor::tr[1]/td[2])[1]")).click();

			Thread.sleep(5000);

			driver.findElement(By.xpath("//div[@aria-label='Delete']")).click();

			driver.switchTo().defaultContent();

			driver.switchTo().window(li1.get(0));
			Thread.sleep(5000);

			driver.findElement(By.xpath("(//a[text()='Okay'])[1]")).click();

			driver.findElement(By.xpath("//input[@name='emailotp']")).sendKeys(otpDigits);

			Thread.sleep(5000);
			driver.findElement(By.xpath("(//button[text()='Verify'])[3]")).click();
			Thread.sleep(2000);

//		driver.findElement(By.xpath("(//a[text()='Okay'])[1]")).click();
//		Thread.sleep(2000);

			// driver.findElement(By.xpath("//button[contains(text(),'Next')]")).click();

			Thread.sleep(5000);

			WebElement element2 = driver.findElement(By.xpath("//div[@id='account-aggregator']"));

			if (element2.isDisplayed()) {
				driver.findElement(By.xpath("//a[@class='ok_btn']")).click();

			} else {
				System.out.println("No Account Aggregator Pop up Showing");
			}

		}
	}

	@When("User Select Marital Status {string} and Spouse Name is not visible")
	public void user_select_marital_status_and_spouse_name_is_not_visible(String string) throws InterruptedException {

		Thread.sleep(5000);

		// driver.findElement(By.xpath("//input[@value='Continue
		// >>']//parent::form")).click();

		driver.findElement(By.xpath("//input[@id='" + string + "']")).click();
		Thread.sleep(2000);

		WebElement element = driver.findElement(By.xpath("//label[@class='lab flab comm_label rcc']"));

		if (element.isDisplayed()) {
			System.out.println("Spouse name not Removed");
		} else {
			System.out.println("Spouse name is Removed");

		}
		Thread.sleep(2000);

	}

	@When("User Again Select Marital Status {string}")
	public void user_again_select_marital_status(String string) throws InterruptedException {

		Thread.sleep(2000);

		driver.findElement(By.xpath("//input[@id='" + string + "']")).click();
		Thread.sleep(2000);

	}

	@When("User enter Mother name {string}")
	public void user_enter_mother_name(String string) throws InterruptedException {

		driver.findElement(By.xpath("//input[@name='mfname']")).click();
		Thread.sleep(2000);

		driver.findElement(By.xpath("//input[@name='mfname']")).sendKeys(string);

	}

	@When("User enter Father name\\/Husband name {string}")
	public void user_enter_father_name_husband_name(String string) throws InterruptedException {
		Thread.sleep(2000);
		driver.findElement(By.xpath("//input[@name='ffname']")).click();
		driver.findElement(By.xpath("//input[@name='ffname']")).sendKeys(string);

		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0,500);");

		Thread.sleep(1000);

	}

	@When("User Select Eductional Qualification {string}")
	public void user_select_eductional_qualification(String string) throws InterruptedException {
		Thread.sleep(1000);

		driver.findElement(By.xpath("//input[@id='" + string + "']")).click();

	}

	@When("User Select Occupation {string}")
	public void user_select_occupation(String string) throws InterruptedException {

		Thread.sleep(2000);

		// driver.findElement(By.xpath("//span[@id='select2-occupation-container']")).click();

		driver.findElement(By.xpath("//label[text()='" + string + "']//parent::div")).click();
	}

	@When("User Select Annual Income {string}")
	public void user_select_annual_income(String string) throws InterruptedException {

		Thread.sleep(1000);

		driver.findElement(By.xpath("//input[@id='" + string + "']")).click();

	}

	@When("User Select Experienced in Stock Market {string}")
	public void user_select_experienced_in_stock_market(String string) throws InterruptedException {
		Thread.sleep(1000);

		driver.findElement(By.xpath("//input[@id='" + string + "']")).click();

	}

	@When("User Select Source of Income {string}")
	public void user_select_source_of_income(String string) throws InterruptedException {

		Thread.sleep(1000);

		driver.findElement(By.xpath("//input[@id='" + string + "']")).click();

		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0,500);");
	}

	@When("User Select Nationality {string}")
	public void user_select_nationality(String string) throws InterruptedException {

		Thread.sleep(1000);

		driver.findElement(By.xpath("//input[@id='" + string + "']")).click();

		Thread.sleep(2000);

	}

	@When("User Select Country of Birth {string}")
	public void user_select_country_of_birth(String string) throws InterruptedException {
		Thread.sleep(1000);

		driver.findElement(By.xpath("//select[@id='cob']")).click();

		Thread.sleep(1000);

		WebElement element = driver.findElement(By.xpath("//select[@id='cob']"));
		Select s = new Select(element);
		s.selectByValue(string);

		Thread.sleep(3000);

	}

	@When("User Click Country of tax other than India")
	public void user_click_country_of_tax_other_than_india() throws InterruptedException {

		driver.findElement(By.xpath("//input[@name='taxoindia']//parent::div")).click();
		Thread.sleep(2000);

	}

	@When("User Select Country {string}")
	public void user_select_country(String string) throws InterruptedException {

		Thread.sleep(1000);

		driver.findElement(By.xpath("//span[@id='select2-country2-container']")).click();
		Thread.sleep(1000);

		driver.findElement(By.xpath("//li[text()='" + string + "']")).click();

//		WebElement element = driver.findElement(By.xpath("//select[@name='country2']"));
//		Select s = new Select(element);
//		s.selectByVisibleText(string);

		Thread.sleep(3000);

	}

	@When("User Select Tax Identification Number {string}")
	public void user_select_tax_identification_number(String string) throws InterruptedException {

		driver.findElement(By.xpath("//input[@id='tax_no']")).clear();
		Thread.sleep(1000);

		driver.findElement(By.xpath("//input[@id='tax_no']")).sendKeys(string);

	}

	@When("User Uncheck all Textbox and click Next")
	public void user_uncheck_all_textbox_and_click_next() throws InterruptedException {
		Thread.sleep(2000);

		driver.findElement(By.xpath("//input[@id='lang']")).click();
		Thread.sleep(1000);

		driver.findElement(By.xpath("//input[@id='lang2']")).click();
		Thread.sleep(1000);

		driver.findElement(By.xpath("//input[@id='lang1']")).click();
		Thread.sleep(1000);

		driver.findElement(By.xpath("//input[@id='lang']")).click();
		Thread.sleep(1000);

		driver.findElement(By.xpath("//button[contains(text(),'Next')]")).click();

		Thread.sleep(2000);
	}

	@When("User Again Click Country of tax other than India ? and click next")
	public void user_again_click_country_of_tax_other_than_india_and_click_next() throws InterruptedException {
		driver.findElement(By.xpath("//input[@name='taxoindia']//parent::div")).click();
		Thread.sleep(1000);

		driver.findElement(By.xpath("//button[contains(text(),'Next')]")).click();
		Thread.sleep(2000);

	}

	@When("User Click all the check box")
	public void user_click_all_the_check_box() throws InterruptedException {

		driver.findElement(By.xpath("//input[@name='agree_all']")).click();
		Thread.sleep(2000);

		driver.findElement(By.xpath("//button[contains(text(),'Next')]")).click();

		Thread.sleep(5000);
	}

	@When("User Click Bank Proof, Select {string} and Click upload or capture button")
	public void user_click_bank_proof_select_and_click_upload_or_capture_button(String string)
			throws InterruptedException, AWTException {

		Thread.sleep(5000);

		// driver.findElement(By.xpath("//input[@value='Continue
		// >>']//parent::form")).click();

		WebElement element2 = driver.findElement(By.xpath("//span[@id='select2-bankproof-container']"));
		String text = element2.getText();
		System.out.println(text);

		if (text.contains("Latest 3 Month Bank Statement (With IFSC Code)")) {
			System.out.println("6 months Statement Fetched automatically");
		} else {

			driver.findElement(
					By.xpath("//div[@class='document_upload']//descendant::span[@class='select2-selection__arrow']"))
					.click();
			Thread.sleep(1000);

			driver.findElement(By.xpath("//li[text()='" + string + "']")).click();

			driver.findElement(By.xpath("//input[@name='bankimg']//parent::label")).click();

			Thread.sleep(5000);
			StringSelection s1 = new StringSelection("C:\\Users\\Venkateshwaran\\Desktop\\Ekyc\\Positive");
			Toolkit.getDefaultToolkit().getSystemClipboard().setContents(s1, null);

			Robot robot = new Robot();
			robot.keyPress(KeyEvent.VK_CONTROL);
			robot.keyPress(KeyEvent.VK_V);
			robot.keyRelease(KeyEvent.VK_V);
			robot.keyRelease(KeyEvent.VK_CONTROL);
			robot.keyPress(KeyEvent.VK_ENTER);
			robot.keyRelease(KeyEvent.VK_ENTER);

			Thread.sleep(2000);

			StringSelection s2 = new StringSelection("Bank_Pass_Book_Entries_Positive");
			Toolkit.getDefaultToolkit().getSystemClipboard().setContents(s2, null);

			robot.keyPress(KeyEvent.VK_CONTROL);
			robot.keyPress(KeyEvent.VK_V);
			robot.keyRelease(KeyEvent.VK_V);
			robot.keyRelease(KeyEvent.VK_CONTROL);
			robot.keyPress(KeyEvent.VK_ENTER);
			robot.keyRelease(KeyEvent.VK_ENTER);

			Thread.sleep(2000);

		}

	}

	@When("User upload more than Three Mb File , Verify the Popup")
	public void user_upload_more_than_three_mb_file_verify_the_popup() throws InterruptedException, AWTException {

		driver.findElement(By.xpath("//input[@name='bankimg']//parent::label")).click();
		Thread.sleep(4000);

		Thread.sleep(5000);

		StringSelection s1 = new StringSelection("C:\\Users\\Venkateshwaran\\Desktop\\Ekyc\\Negative");
		Toolkit.getDefaultToolkit().getSystemClipboard().setContents(s1, null);

		Robot robot = new Robot();
		robot.keyPress(KeyEvent.VK_CONTROL);
		robot.keyPress(KeyEvent.VK_V);
		robot.keyRelease(KeyEvent.VK_V);
		robot.keyRelease(KeyEvent.VK_CONTROL);
		robot.keyPress(KeyEvent.VK_ENTER);
		robot.keyRelease(KeyEvent.VK_ENTER);

		Thread.sleep(2000);

		StringSelection s2 = new StringSelection("100MB-TESTFILE.ORG");
		Toolkit.getDefaultToolkit().getSystemClipboard().setContents(s2, null);

		robot.keyPress(KeyEvent.VK_CONTROL);
		robot.keyPress(KeyEvent.VK_V);
		robot.keyRelease(KeyEvent.VK_V);
		robot.keyRelease(KeyEvent.VK_CONTROL);
		robot.keyPress(KeyEvent.VK_ENTER);
		robot.keyRelease(KeyEvent.VK_ENTER);

		Thread.sleep(2000);

		driver.findElement(By.xpath("(//a[text()='Okay'])[6]")).click();
		Thread.sleep(2000);

	}

	@When("User Again Click upload or capture button for Bank Proof Upload a Document")
	public void user_again_click_upload_or_capture_button_for_bank_proof_upload_a_document()
			throws InterruptedException, AWTException {

		driver.findElement(By.xpath("//input[@name='bankimg']//parent::label")).click();

		Thread.sleep(5000);
		StringSelection s1 = new StringSelection("C:\\Users\\Venkateshwaran\\Desktop\\Ekyc\\Positive");
		Toolkit.getDefaultToolkit().getSystemClipboard().setContents(s1, null);

		Robot robot = new Robot();
		robot.keyPress(KeyEvent.VK_CONTROL);
		robot.keyPress(KeyEvent.VK_V);
		robot.keyRelease(KeyEvent.VK_V);
		robot.keyRelease(KeyEvent.VK_CONTROL);
		robot.keyPress(KeyEvent.VK_ENTER);
		robot.keyRelease(KeyEvent.VK_ENTER);

		Thread.sleep(2000);

		StringSelection s2 = new StringSelection("Bank_Pass_Book_Entries_Positive");
		Toolkit.getDefaultToolkit().getSystemClipboard().setContents(s2, null);

		robot.keyPress(KeyEvent.VK_CONTROL);
		robot.keyPress(KeyEvent.VK_V);
		robot.keyRelease(KeyEvent.VK_V);
		robot.keyRelease(KeyEvent.VK_CONTROL);
		robot.keyPress(KeyEvent.VK_ENTER);
		robot.keyRelease(KeyEvent.VK_ENTER);

		Thread.sleep(2000);

	}

	@When("User Upload Pan Card Two Page and Verify Pan PDF must be single page POP up")
	public void user_upload_pan_card_two_page_and_verify_pan_pdf_must_be_single_page_pop_up()
			throws InterruptedException, AWTException {

		Thread.sleep(5000);

		driver.findElement(By.xpath("//label[@class='btn_upload secongbtn_upload']")).click();
		Thread.sleep(2000);
		StringSelection s1 = new StringSelection("C:\\Users\\Venkateshwaran\\Desktop\\Ekyc\\Negative");
		Toolkit.getDefaultToolkit().getSystemClipboard().setContents(s1, null);

		Robot robot = new Robot();
		robot.keyPress(KeyEvent.VK_CONTROL);
		robot.keyPress(KeyEvent.VK_V);
		Thread.sleep(1000);
		robot.keyRelease(KeyEvent.VK_V);
		robot.keyRelease(KeyEvent.VK_CONTROL);
		Thread.sleep(1000);
		robot.keyPress(KeyEvent.VK_ENTER);
		robot.keyRelease(KeyEvent.VK_ENTER);

		Thread.sleep(2000);

		StringSelection s2 = new StringSelection("Pan_Negative");
		Toolkit.getDefaultToolkit().getSystemClipboard().setContents(s2, null);

		robot.keyPress(KeyEvent.VK_CONTROL);
		robot.keyPress(KeyEvent.VK_V);
		Thread.sleep(1000);
		robot.keyRelease(KeyEvent.VK_V);
		robot.keyRelease(KeyEvent.VK_CONTROL);
		Thread.sleep(1000);
		robot.keyPress(KeyEvent.VK_ENTER);
		robot.keyRelease(KeyEvent.VK_ENTER);

		Thread.sleep(2000);

		driver.findElement(By.xpath("(//a[text()='Okay'])[6]")).click();
		Thread.sleep(2000);

	}

	@When("User Again Click pan upload or capture button upload a Document")
	public void user_again_click_pan_upload_or_capture_button_upload_a_document()
			throws InterruptedException, AWTException {

		Thread.sleep(3000);
		driver.findElement(By.xpath("//label[@class='btn_upload secongbtn_upload']")).click();
		Thread.sleep(2000);
		StringSelection s1 = new StringSelection("C:\\Users\\Kanniappan\\Desktop\\Ekyc\\Document");
		Toolkit.getDefaultToolkit().getSystemClipboard().setContents(s1, null);

		Robot robot = new Robot();
		robot.keyPress(KeyEvent.VK_CONTROL);
		robot.keyPress(KeyEvent.VK_V);
		Thread.sleep(1000);
		robot.keyRelease(KeyEvent.VK_V);
		robot.keyRelease(KeyEvent.VK_CONTROL);
		Thread.sleep(1000);
		robot.keyPress(KeyEvent.VK_ENTER);
		robot.keyRelease(KeyEvent.VK_ENTER);

		Thread.sleep(2000);

		StringSelection s2 = new StringSelection("Monicka pan");
		Toolkit.getDefaultToolkit().getSystemClipboard().setContents(s2, null);

		robot.keyPress(KeyEvent.VK_CONTROL);
		robot.keyPress(KeyEvent.VK_V);
		Thread.sleep(1000);
		robot.keyRelease(KeyEvent.VK_V);
		robot.keyRelease(KeyEvent.VK_CONTROL);
		Thread.sleep(1000);
		robot.keyPress(KeyEvent.VK_ENTER);
		robot.keyRelease(KeyEvent.VK_ENTER);

		Thread.sleep(3000);
		WebElement element = driver.findElement(By.xpath("//button[text()='Use Orginal']"));

		JavascriptExecutor js = (JavascriptExecutor) driver;
		Thread.sleep(2000);
		js.executeScript("arguments[0].click();", element);
		Thread.sleep(2000);

	}

	@Given("User Click Upload Signature Upload a Signature Document")
	public void user_click_upload_signature_upload_a_signature_document() throws AWTException, InterruptedException {

		Thread.sleep(2000);

		driver.findElement(By.xpath("//input[@id='sig-dataUrl']//parent::div")).click();
		Thread.sleep(1000);

		driver.findElement(By.xpath("//button[@id='upload_sign']")).click();
		Thread.sleep(1000);

		driver.findElement(By.xpath("//label[@id='drawimagerestcl']")).click();
		Thread.sleep(2000);

		StringSelection s1 = new StringSelection("C:\\Users\\Kanniappan\\Desktop\\Ekyc\\Document");
		Toolkit.getDefaultToolkit().getSystemClipboard().setContents(s1, null);

		Robot robot = new Robot();
		Thread.sleep(2000);
		robot.keyPress(KeyEvent.VK_CONTROL);
		robot.keyPress(KeyEvent.VK_V);
		robot.keyRelease(KeyEvent.VK_V);
		robot.keyRelease(KeyEvent.VK_CONTROL);
		robot.keyPress(KeyEvent.VK_ENTER);
		robot.keyRelease(KeyEvent.VK_ENTER);

		Thread.sleep(2000);

		StringSelection s2 = new StringSelection("Monicka Signature.jpg");
		Toolkit.getDefaultToolkit().getSystemClipboard().setContents(s2, null);

		robot.keyPress(KeyEvent.VK_CONTROL);
		robot.keyPress(KeyEvent.VK_V);
		robot.keyRelease(KeyEvent.VK_V);
		robot.keyRelease(KeyEvent.VK_CONTROL);
		robot.keyPress(KeyEvent.VK_ENTER);
		robot.keyRelease(KeyEvent.VK_ENTER);

		Thread.sleep(2000);

		driver.findElement(By.xpath("//button[text()='Use Orginal']")).click();

		Thread.sleep(18000);

	}

	@When("User Click Upload Signature Upload a Signature Document More than Three Mb")
	public void user_click_upload_signature_upload_a_signature_document_more_than_three_mb()
			throws AWTException, InterruptedException {
		Robot robot = new Robot();
		Thread.sleep(2000);

		robot.keyPress(KeyEvent.VK_DOWN);
		robot.keyRelease(KeyEvent.VK_DOWN);

		robot.keyPress(KeyEvent.VK_DOWN);
		robot.keyRelease(KeyEvent.VK_DOWN);

		robot.keyPress(KeyEvent.VK_DOWN);
		robot.keyRelease(KeyEvent.VK_DOWN);
		Thread.sleep(2000);

		robot.keyPress(KeyEvent.VK_DOWN);
		robot.keyRelease(KeyEvent.VK_DOWN);

		robot.keyPress(KeyEvent.VK_DOWN);
		robot.keyRelease(KeyEvent.VK_DOWN);

		robot.keyPress(KeyEvent.VK_DOWN);
		robot.keyRelease(KeyEvent.VK_DOWN);
		Thread.sleep(2000);

		robot.keyPress(KeyEvent.VK_DOWN);
		robot.keyRelease(KeyEvent.VK_DOWN);

		robot.keyPress(KeyEvent.VK_DOWN);
		robot.keyRelease(KeyEvent.VK_DOWN);

		Thread.sleep(1000);

		driver.findElement(By.xpath("//input[@id='sig-dataUrl']//parent::div")).click();
		Thread.sleep(1000);

		driver.findElement(By.xpath("//button[@id='upload_sign']")).click();
		Thread.sleep(1000);

		driver.findElement(By.xpath("//label[@id='drawimagerestcl']")).click();
		Thread.sleep(2000);

		StringSelection s1 = new StringSelection("C:\\Users\\Venkateshwaran\\Desktop\\Ekyc\\Negative");
		Toolkit.getDefaultToolkit().getSystemClipboard().setContents(s1, null);

		robot.keyPress(KeyEvent.VK_CONTROL);
		robot.keyPress(KeyEvent.VK_V);
		robot.keyRelease(KeyEvent.VK_V);
		robot.keyRelease(KeyEvent.VK_CONTROL);
		robot.keyPress(KeyEvent.VK_ENTER);
		robot.keyRelease(KeyEvent.VK_ENTER);

		Thread.sleep(2000);

		StringSelection s2 = new StringSelection("Signature_Negative_Image");
		Toolkit.getDefaultToolkit().getSystemClipboard().setContents(s2, null);

		robot.keyPress(KeyEvent.VK_CONTROL);
		robot.keyPress(KeyEvent.VK_V);
		robot.keyRelease(KeyEvent.VK_V);
		robot.keyRelease(KeyEvent.VK_CONTROL);
		robot.keyPress(KeyEvent.VK_ENTER);
		robot.keyRelease(KeyEvent.VK_ENTER);

		Thread.sleep(2000);

		driver.findElement(By.xpath("//button[text()='Use Orginal']")).click();

		Thread.sleep(2000);

	}

	@When("User Cancel the Signature and again click a upload Signature")
	public void user_cancel_the_signature_and_again_click_a_upload_signature()
			throws InterruptedException, AWTException {
		Thread.sleep(2000);

		driver.findElement(By.xpath("(//span[@id='removeImage2'])[1]")).click();

		Thread.sleep(5000);

		Robot robot = new Robot();

		robot.keyPress(KeyEvent.VK_DOWN);
		robot.keyRelease(KeyEvent.VK_DOWN);

		robot.keyPress(KeyEvent.VK_DOWN);
		robot.keyRelease(KeyEvent.VK_DOWN);

		robot.keyPress(KeyEvent.VK_DOWN);
		robot.keyRelease(KeyEvent.VK_DOWN);

		robot.keyPress(KeyEvent.VK_DOWN);
		robot.keyRelease(KeyEvent.VK_DOWN);

		Thread.sleep(3000);

		driver.findElement(By.xpath("//input[@id='sig-dataUrl']//parent::div")).click();

		Thread.sleep(3000);

		WebElement canvas = driver.findElement(By.xpath("//canvas[@id='sigCanvas']//following-sibling::input"));
		Thread.sleep(3000);

		JavascriptExecutor js = (JavascriptExecutor) driver;

		// Define JavaScript to draw the signature
		String script = "var canvas = arguments[0];" + "var ctx = canvas.getContext('2d');" + "ctx.beginPath();"
				+ "ctx.moveTo(50, 50);" + // Starting point

				// Draw 'V'
				"ctx.lineTo(60, 100);" + "ctx.lineTo(70, 50);" +

				// Draw 'e'
				"ctx.moveTo(80, 60);" + "ctx.arc(90, 60, 10, 0, Math.PI * 2);" +

				// Draw 'n'
				"ctx.moveTo(110, 50);" + "ctx.lineTo(110, 100);" + "ctx.lineTo(130, 50);" + "ctx.lineTo(130, 100);" +

				// Continue for other letters ('Venkatesh Waran')
				"ctx.stroke();" + "ctx.closePath();";

		// Execute JavaScript to draw on canvas
		js.executeScript(script, canvas);
		Thread.sleep(3000);

	}

	@When("User draw a Signature and click Submit")
	public void user_draw_a_signature_and_click_submit() throws InterruptedException {

		driver.findElement(By.xpath("//button[@id='sig-submitBtn']")).click();
		Thread.sleep(3000);

	}

	@When("User Click Tick to enable the derivative segments")
	public void user_click_tick_to_enable_the_derivative_segments() {

		driver.findElement(By.xpath("//div[@id='derivatives_div']")).click();
	}

	@When("User Click {string}")
	public void user_click(String string) throws AWTException, InterruptedException {
		Robot robot = new Robot();

		for (int i = 0; i <= 10; i++) {
			robot.keyPress(KeyEvent.VK_DOWN);
			robot.keyRelease(KeyEvent.VK_DOWN);
			Thread.sleep(1000);
		}

		Thread.sleep(2000);

		driver.findElement(By.xpath("//label[text()='" + string + "']//parent::div")).click();

	}

	@Given("User Select The {string} Financial Statement")
	public void user_select_the_financial_statement(String string) throws InterruptedException, AWTException {
		Thread.sleep(2000);

		Robot robot = new Robot();

		robot.keyPress(KeyEvent.VK_DOWN);
		robot.keyRelease(KeyEvent.VK_DOWN);
		Thread.sleep(1000);

		Thread.sleep(2000);

		driver.findElement(By.xpath("(//span[@class='selection'])[1]")).click();

		Thread.sleep(2000);
		robot.keyPress(KeyEvent.VK_ENTER);
		robot.keyRelease(KeyEvent.VK_ENTER);
		Thread.sleep(1000);

		driver.findElement(By.xpath("//label[@class='btn_upload']")).click();

		Thread.sleep(2000);
		StringSelection s1 = new StringSelection("C:\\Users\\Kanniappan\\Desktop\\Ekyc\\Document");
		Toolkit.getDefaultToolkit().getSystemClipboard().setContents(s1, null);

		robot.keyPress(KeyEvent.VK_CONTROL);
		robot.keyPress(KeyEvent.VK_V);
		Thread.sleep(1000);
		robot.keyRelease(KeyEvent.VK_V);
		robot.keyRelease(KeyEvent.VK_CONTROL);
		Thread.sleep(1000);
		robot.keyPress(KeyEvent.VK_ENTER);
		robot.keyRelease(KeyEvent.VK_ENTER);

		Thread.sleep(2000);

		StringSelection s2 = new StringSelection("Monicka bank proof");
		Toolkit.getDefaultToolkit().getSystemClipboard().setContents(s2, null);

		robot.keyPress(KeyEvent.VK_CONTROL);
		robot.keyPress(KeyEvent.VK_V);
		Thread.sleep(1000);
		robot.keyRelease(KeyEvent.VK_V);
		robot.keyRelease(KeyEvent.VK_CONTROL);
		Thread.sleep(1000);
		robot.keyPress(KeyEvent.VK_ENTER);
		robot.keyRelease(KeyEvent.VK_ENTER);

		Thread.sleep(2000);
		Thread.sleep(1000);

	}

	@When("User Select Financial Statements {string}")
	public void user_select_financial_statements(String string) throws InterruptedException, AWTException {
		Thread.sleep(2000);

		for (int i = 0; i <= 10; i++) {
			Robot robot = new Robot();

			robot.keyPress(KeyEvent.VK_DOWN);
			robot.keyRelease(KeyEvent.VK_DOWN);
			Thread.sleep(1000);
		}
		Thread.sleep(2000);

		WebElement element2 = driver.findElement(By.xpath("//span[@id='select2-finproof-container']"));
		String text = element2.getText();
		System.out.println(text);

		if (text.contains("6 Month Bank Statement ( Jun2024 - Dec2024 )")) {

			System.out.println("6 month Bank Statement Fetched");

		}

		else {
			driver.findElement(By.xpath("//select[@id='finproof']//parent::div")).click();
			Thread.sleep(1000);

			WebElement element = driver.findElement(By.xpath("//select[@id='finproof']"));

			Select s = new Select(element);

			s.selectByVisibleText(string);

			driver.findElement(By.xpath("(//label[@class='btn_upload'])[2]")).click();

			Thread.sleep(2000);
			StringSelection s1 = new StringSelection("C:\\Users\\Venkateshwaran\\Desktop\\Ekyc\\Positive");
			Toolkit.getDefaultToolkit().getSystemClipboard().setContents(s1, null);

			Robot robot = new Robot();
			robot.keyPress(KeyEvent.VK_CONTROL);
			robot.keyPress(KeyEvent.VK_V);
			robot.keyRelease(KeyEvent.VK_V);
			robot.keyRelease(KeyEvent.VK_CONTROL);
			robot.keyPress(KeyEvent.VK_ENTER);
			robot.keyRelease(KeyEvent.VK_ENTER);

			Thread.sleep(2000);

			StringSelection s2 = new StringSelection("Last_Three_Months_Bank_Statement_Positive");
			Toolkit.getDefaultToolkit().getSystemClipboard().setContents(s2, null);

			robot.keyPress(KeyEvent.VK_CONTROL);
			robot.keyPress(KeyEvent.VK_V);
			robot.keyRelease(KeyEvent.VK_V);
			robot.keyRelease(KeyEvent.VK_CONTROL);
			robot.keyPress(KeyEvent.VK_ENTER);
			robot.keyRelease(KeyEvent.VK_ENTER);

			Thread.sleep(2000);

		}

		Thread.sleep(1000);

	}

	@When("User click next")
	public void user_click_next() throws AWTException, InterruptedException {

		Robot robot = new Robot();

		for (int i = 0; i <= 5; i++) {
			robot.keyPress(KeyEvent.VK_DOWN);
			robot.keyRelease(KeyEvent.VK_DOWN);
			Thread.sleep(1000);
		}

		driver.findElement(By.xpath("//button[@id='submitform']")).click();
		Thread.sleep(2000);

		driver.findElement(By.xpath("//a[text()='Agree']")).click();
	}

	@Given("User Click The {string} button")
	public void user_click_the_button(String string) throws InterruptedException {

		Thread.sleep(12000);
		driver.findElement(By.xpath("//a[text()='" + string + "']")).click();
		Thread.sleep(2000);
		Thread.sleep(50000);

	}

	@When("User click Proceed without Nominees")
	public void user_click_proceed_without_nominees() throws InterruptedException {
		Thread.sleep(2000);

		driver.findElement(By.xpath("//a[text()='Proceed without Nominees']")).click();
		Thread.sleep(20000);

	}

	@When("User Allow Cameras Access and proceed to esign")
	public void user_allow_cameras_access_and_proceed_to_esign() throws InterruptedException, AWTException {
		Thread.sleep(5000);

		// driver.findElement(By.xpath("//input[@value='Continue
		// >>']//parent::form")).click();
//		Thread.sleep(50000);
//
//		Robot robot = new Robot();
//
//		robot.keyPress(KeyEvent.VK_TAB);
//		robot.keyRelease(KeyEvent.VK_TAB);
//		Thread.sleep(2000);
//
//		robot.keyPress(KeyEvent.VK_TAB);
//		robot.keyRelease(KeyEvent.VK_TAB);
//		Thread.sleep(2000);
//
//		robot.keyPress(KeyEvent.VK_ENTER);
//		robot.keyRelease(KeyEvent.VK_ENTER);
//		Thread.sleep(1000);
//
//		for (int i = 0; i <= 3; i++) {
//			robot.keyPress(KeyEvent.VK_DOWN);
//			robot.keyRelease(KeyEvent.VK_DOWN);
//			Thread.sleep(1000);
//		}

		WebDriverWait wait1 = new WebDriverWait(driver, java.time.Duration.ofSeconds(60));

		// Wait until an element is visible
		WebElement element1 = wait1
				.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@name='digiosubmit']")));

		Thread.sleep(2000);
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].scrollIntoView();", element1);
		Thread.sleep(2000);

		js.executeScript("arguments[0].click();", element1);

		Thread.sleep(2000);
	}

	@When("User Click Proceed to Esign")
	public void user_click_proceed_to_esign() throws InterruptedException {

		//driver.findElement(By.xpath("//input[@name='digiosubmit']")).click();

		Thread.sleep(4000);

	}

	@When("User Click the Checkbox and enter VID\\/Aadhaar number {string} and click send otp")
	public void user_click_the_checkbox_and_enter_vid_aadhaar_number_and_click_send_otp(String string)
			throws AWTException, InterruptedException {

		driver.findElement(By.xpath("//input[@type='checkbox']")).click();
		Robot robot = new Robot();

		robot.keyPress(KeyEvent.VK_DOWN);
		robot.keyRelease(KeyEvent.VK_DOWN);
		Thread.sleep(1000);

		robot.keyPress(KeyEvent.VK_DOWN);
		robot.keyRelease(KeyEvent.VK_DOWN);
		Thread.sleep(1000);

		driver.findElement(By.xpath("//input[@id='vid']")).click();
		Thread.sleep(1000);

		driver.findElement(By.xpath("//input[@id='vid']")).sendKeys(string);
		Thread.sleep(1000);

		driver.findElement(By.xpath("//button[@ng-show='!otpSent || countExceed || !chkvalue']")).click();

	}

	@When("User Verify the OTP")
	public void user_verify_the_otp() throws InterruptedException {
		Thread.sleep(1000);

		((JavascriptExecutor) driver).executeScript("window.open('about:blank','_blank');");

		Set<String> windowHandles1 = driver.getWindowHandles();
		ArrayList<String> li1 = new ArrayList<String>(windowHandles1);

		int size = li1.size();
		System.out.println(size);

		driver.switchTo().window(li1.get(0));
		Thread.sleep(2000);

		driver.switchTo().window(li1.get(1));
		Thread.sleep(2000);

		driver.get("https://yopmail.com/en/");

		driver.navigate().to("https://yopmail.com/en/");


		WebElement yopMail = driver.findElement(By.xpath("//input[@placeholder='Enter your inbox here']"));
		yopMail.sendKeys("naviatestingmonicka@yopmail.com");

		Thread.sleep(1000);
		driver.findElement(By.xpath("//i[@class='material-icons-outlined f36']")).click();
		Thread.sleep(20000);

		WebElement refresh = driver.findElement(By.xpath("//button[@id='refresh']"));
		refresh.click();

		WebElement iframe = driver.findElement(By.xpath("//iframe[@id='ifmail']"));

		driver.switchTo().frame(iframe);

		Thread.sleep(3000);

		WebElement otp1 = driver.findElement(By.xpath("//div[@id='mail']//child::pre"));
		if (otp1.isDisplayed()) {

			String text = otp1.getText();
			System.err.println(text);

			// Directly capture the first occurrence of a 6-digit number
			String otp = null;
			Pattern pattern = Pattern.compile("\\b\\d{6}\\b"); // Matches six consecutive digits
			Matcher matcher = pattern.matcher(text);
			if (matcher.find()) {
				otp = matcher.group(); // Capture the first match
			}

			System.out.println("OTP: " + otp);

			driver.switchTo().window(li1.get(0));

			Thread.sleep(7000);

			driver.findElement(By.xpath("//input[@id='otpInput']")).sendKeys(otp);
			Thread.sleep(1000);

			driver.findElement(By.xpath("//button[@ng-click='otpVerify()']")).click();

			Thread.sleep(10000);

//			WebElement element = driver.findElement(By.xpath("//h3[@class='bold-text']"));
//			String text2 = element.getText();
//
//			System.out.println(text2);
		}
	}

//	==================================================================
//  ===================================================================
//  ===================================================================

	@Then("Verify the Please enter valid mobile number error popup")
	public void verify_the_please_enter_valid_mobile_number_error_popup() {

		WebElement element = driver.findElement(By.xpath("//label[@class='form-error is-visible']"));
		String text = element.getText();

		System.out.println(text);

		if (text.equalsIgnoreCase("Please enter valid mobile number.")) {
			System.err.println("Verified Enter Valid mobile number Popup shown");
		}

		else {
			System.err.println("Verified Enter Valid mobile number Popup not shown");

		}

	}

	@Then("Verify the Please enter mobile number error popup")
	public void verify_the_please_enter_mobile_number_error_popup() {
		WebElement element = driver.findElement(By.xpath("//label[@class='form-error is-visible']"));
		String text = element.getText();

		System.out.println(text);

		if (text.equalsIgnoreCase("Please enter mobile number.")) {
			System.err.println("Verified Enter mobile number Popup shown");
		}

		else {
			System.err.println("Verified Enter mobile number Popup Not shown");

		}
	}

	@Then("Verify the Already Linked Account Popup")
	public void verify_the_already_linked_account_popup() throws InterruptedException {
		Thread.sleep(5000);

		WebElement element = driver.findElement(By.xpath("//div[@id='popmodel']"));
		String attribute = element.getAttribute("aria-hidden");
		System.out.println(attribute);

		if (element.isDisplayed()) {
			System.out.println("Verifed Popup Displayed");
		} else {
			System.out.println("Verifed Popup Not Displayed");

		}

		driver.findElement(By.xpath("(//a[text()='Okay'])[1]")).click();

	}

	@When("User enter mobile number {string} and Navigate")
	public void user_enter_mobile_number_and_navigate(String string) throws InterruptedException {

		driver.findElement(By.xpath("//input[@placeholder='Mobile Number']")).clear();

		driver.findElement(By.xpath("//input[@placeholder='Mobile Number']")).sendKeys(string);
		Thread.sleep(2000);

		driver.findElement(By.xpath("//button[@name='submitform']")).click();

	}

	@When("User Invalid Otp {string}")
	public void user_invalid_otp(String string) throws InterruptedException {
		Thread.sleep(2000);

		driver.findElement(By.xpath("(//input[@placeholder='Enter OTP'])[1]")).sendKeys(string);
		Thread.sleep(1000);

		driver.findElement(By.xpath("//button[text()='Continue ']")).click();

		driver.findElement(By.xpath("(//input[@placeholder='Enter OTP'])[1]")).clear();

		driver.findElement(By.xpath("(//input[@placeholder='Enter OTP'])[1]")).sendKeys(string);
		Thread.sleep(1000);

		WebElement element = driver.findElement(By.xpath("//div[@style='color: red;']"));
		String text = element.getText();

		System.out.println(text);

		driver.findElement(By.xpath("//button[text()='Continue ']")).click();

		driver.findElement(By.xpath("(//input[@placeholder='Enter OTP'])[1]")).sendKeys(string);
		Thread.sleep(1000);

		WebElement element1 = driver.findElement(By.xpath("//div[@style='color: red;']"));
		String text1 = element1.getText();

		System.out.println(text1);
		driver.findElement(By.xpath("//button[text()='Continue ']")).click();

		WebElement element12 = driver.findElement(By.xpath("//div[@style='color: red;']"));
		String text12 = element12.getText();

		Thread.sleep(1000);

	}

	@Then("User Click the T&C button and will come back again")
	public void user_click_the_t_c_button_and_will_come_back_again() throws InterruptedException {

		Thread.sleep(2000);

		driver.findElement(By.xpath("//div[@class='nbtmcntsec']//descendant::a")).click();

		Set<String> windowHandles1 = driver.getWindowHandles();
		ArrayList<String> li1 = new ArrayList<String>(windowHandles1);
		Thread.sleep(2000);

		driver.switchTo().window(li1.get(1));

		driver.close();
		Thread.sleep(2000);

		driver.switchTo().window(li1.get(0));

	}

	@When("Click Continue for All")
	public void click_continue_for_all() throws InterruptedException {
		Thread.sleep(5000);

		driver.findElement(By.xpath("//input[@value='Continue >>']//parent::form")).click();
	}

	@When("User Enter Mobile Number in Enter Your Registered Mobile Number Field {string}")
	public void user_enter_mobile_number_in_enter_your_registered_mobile_number_field(String string)
			throws InterruptedException {
		Thread.sleep(1000);

		driver.findElement(By.xpath("//input[@id='mobile']")).sendKeys(string);
		Thread.sleep(1000);

		driver.findElement(By.xpath("//button[@id='button']")).click();

	}

	@When("User Select one to sign in")
	public void user_select_one_to_sign_in() throws InterruptedException {
		Thread.sleep(1000);

		driver.findElement(By.xpath("(//input[@name='mutli_user'])")).click();

	}

	@When("User Enter Six Digit Security PIN {string}")
	public void user_enter_six_digit_security_pin(String string) throws InterruptedException {
		Thread.sleep(1000);

		driver.findElement(By.xpath("//input[@type='password']")).sendKeys(string);

	}

	@When("User Click Signin button")
	public void user_click_signin_button() throws InterruptedException, AWTException {
		Thread.sleep(1000);

		driver.findElement(By.xpath("//button[@id='button']")).click();

		Thread.sleep(20000);
		Set<String> windowHandles1 = driver.getWindowHandles();
		ArrayList<String> li1 = new ArrayList<String>(windowHandles1);

		driver.switchTo().window(li1.get(1));

		Thread.sleep(2000);

		WebElement refresh = driver.findElement(By.xpath("//button[@id='refresh']"));
		refresh.click();

		WebElement iframe = driver.findElement(By.xpath("//iframe[@id='ifmail']"));

		driver.switchTo().frame(iframe);

		Thread.sleep(3000);

		WebElement otp1 = driver.findElement(By.xpath("//div[@id='mail']//child::pre"));
		if (otp1.isDisplayed()) {

			String text = otp1.getText();
			System.err.println(text);

			// Directly capture the first occurrence of a 6-digit number
			String otp = null;
			Pattern pattern = Pattern.compile("\\b\\d{6}\\b"); // Matches six consecutive digits
			Matcher matcher = pattern.matcher(text);
			if (matcher.find()) {
				otp = matcher.group(); // Capture the first match
			}

			System.out.println("OTP: " + otp);

			driver.switchTo().window(li1.get(0));

			Thread.sleep(7000);

			driver.findElement(By.xpath("//input[@placeholder='OTP']")).sendKeys(otp);
			Thread.sleep(1000);

			driver.findElement(By.xpath("//button[@id='otp_button']")).click();

			Thread.sleep(1000);

			for (int i = 0; i <= 7; i++) {
				Robot r = new Robot();
				Thread.sleep(1000);

				r.keyPress(KeyEvent.VK_DOWN);
				r.keyRelease(KeyEvent.VK_DOWN);

			}
			Thread.sleep(4000);

			driver.findElement(By.xpath("//input[@value='Allow']")).click();
			Thread.sleep(1000);

		}
	}

	@When("User click Username for Digi Verification")
	public void user_click_username_for_digi_verification() throws InterruptedException {

		driver.findElement(By.xpath("//a[@id='pills-profile-tab']")).click();
		Thread.sleep(1000);

	}

	@When("User Enter Username {string}")
	public void user_enter_username(String string) throws InterruptedException {

		driver.findElement(By.xpath("//input[@id='username']")).sendKeys(string);
		Thread.sleep(1000);

	}

	@When("User enter Already Exist Pan Number {string}")
	public void user_enter_already_exist_pan_number(String string) throws InterruptedException {

		driver.findElement(By.xpath("//input[@id='panno']")).click();
		Thread.sleep(1000);

		driver.findElement(By.xpath("//input[@id='panno']")).sendKeys(string);
		Thread.sleep(1000);

	}

	@Then("Verify the Popup")
	public void verify_the_popup() throws InterruptedException {

		driver.findElement(By.xpath("//a[@id='submitform']")).click();

		Thread.sleep(3000);

		WebElement element = driver.findElement(By.xpath("//div[@id='popmodel']"));
		if (element.isDisplayed()) {
			System.out.println("Its Displayed");

			WebElement element2 = driver.findElement(By.xpath("//p[@id='content_alert']"));
			System.err.println(element2.getText());
			Thread.sleep(2000);

			driver.findElement(By.xpath("(//a[text()='Okay'])[1]")).click();
			Thread.sleep(1000);

			driver.navigate().back();

//			driver.findElement(By.xpath("//input[@name='panno']")).clear();
//			Thread.sleep(1000);

		} else {
			System.out.println("Not Popup Showing");

		}

	}

	@When("User Click Aadhar Verified Successfully \\(Click Here) button")
	public void user_click_aadhar_verified_successfully_click_here_button() {

		driver.findElement(By.xpath("//a[@data-open='aadhar_verify_pop']")).click();

		WebElement element = driver.findElement(By.xpath("//div[@id='aadhar_verify_pop']"));

		if (element.isDisplayed()) {
			System.out.println("Its Displayed");
			driver.findElement(By.xpath("(//button[@class='close-button'])[1]")).click();
		}

		else {
			System.out.println("Its not displayed");
		}
	}

	@When("User enter invalid Pan Number {string}")
	public void user_enter_invalid_pan_number(String string) throws InterruptedException {
		driver.findElement(By.xpath("//input[@id='panno']")).clear();
		Thread.sleep(1000);

		driver.findElement(By.xpath("//input[@id='panno']")).sendKeys(string);
		Thread.sleep(1000);

	}

	@Then("Verify the Invalid Popup")
	public void verify_the_invalid_popup() throws InterruptedException {

		driver.findElement(By.xpath("//a[@id='submitform']")).click();

		Thread.sleep(4000);

		WebElement element = driver.findElement(By.xpath("//p[contains(text(),'Oops')]"));
		String text = element.getText();
		System.out.println(text);

		driver.findElement(By.xpath("(//a[text()='Okay'])[1]")).click();

		Thread.sleep(2000);

		WebElement element2 = driver.findElement(By.xpath("//div[@id='popmodel']//descendant::p"));

		String text2 = element2.getText();

		if (text2.contains("Please enter valid pan number")) {
			System.out.println("Please enter valid pan number pop up displayed");
		} else {
			System.out.println("Please enter valid pan number pop up is not displayed");

		}
		Thread.sleep(2000);

	}

	@When("User click next for Pan verification")
	public void user_click_next_for_pan_verification() {

		driver.findElement(By.xpath("//a[@id='submitform']")).click();
	}

	@Then("User Leave Empty Space in Enter your Pan No Field Click Next and Verify the Enter pan number Popup")
	public void user_leave_empty_space_in_enter_your_pan_no_field_click_next_and_verify_the_enter_pan_number_popup()
			throws InterruptedException {

		driver.findElement(By.xpath("//input[@id='panno']")).clear();
		Thread.sleep(1000);

		WebElement element = driver.findElement(By.xpath("//span[text()='Enter pan number']"));
		String text = element.getText();

		if (text.contains("pan number")) {
			System.out.println("Verifed the Popup If Your didn't enter pan number ");
		} else {
			System.out.println("Verifed the Popup is not Displayed If Your didn't enter pan number ");

		}

	}

	@When("User Scan the QR Code")
	public void user_scan_the_qr_code() throws InterruptedException {

		Thread.sleep(15000);

	}

	@Then("Verify Get all the Data")
	public void verify_get_all_the_data() throws InterruptedException {
		Thread.sleep(1000);

		WebElement element = driver.findElement(By.xpath("//input[@id='bankacno']"));
		String domAttribute = element.getAttribute("value");
		System.out.println("The entered Bank Account Number is " + domAttribute);

		WebElement element1 = driver.findElement(By.xpath("//input[@id='bankifsc']"));
		String domAttribute1 = element1.getAttribute("value");
		System.out.println("The entered IFSC Code is " + domAttribute1);

		WebElement element2 = driver.findElement(By.xpath("//input[@id='bankmicr']"));
		String domAttribute2 = element2.getAttribute("value");
		System.out.println("The entered Bank MICR  is " + domAttribute2);

		WebElement element3 = driver.findElement(By.xpath("//input[@id='bankname']"));
		String domAttribute3 = element3.getAttribute("value");
		System.out.println("The entered Bank Name  is " + domAttribute3);

	}

	@Then("User Click Enter Bank details Manually")
	public void user_click_enter_bank_details_manually() throws InterruptedException {
		Thread.sleep(1000);

		driver.findElement(By.xpath("//a[@class='bank_details_manually bank_details_out']")).click();
	}

	@Then("Verify the Bank Verification Mandatory Field is Blank")
	public void verify_the_bank_verification_mandatory_field_is_blank() throws InterruptedException {
		Thread.sleep(1000);

		driver.findElement(By.xpath("//button[text()='Verify & Proceed ']")).click();
		Thread.sleep(1000);

		driver.findElement(By.xpath("(//a[text()='Okay'])[1]")).click();

	}

	@When("User Click Enter Bank Details Manually line button")
	public void user_click_enter_bank_details_manually_line_button() throws InterruptedException {
		Thread.sleep(1000);

		driver.findElement(By.xpath("//a[@class='bank_details_manually bank_details_in']")).click();
	}

	@When("User enter Bank Account Number {string}")
	public void user_enter_bank_account_number(String string) throws InterruptedException {
		Thread.sleep(1000);

		driver.findElement(By.xpath("//input[@id='bankacno']")).click();

		driver.findElement(By.xpath("//input[@id='bankacno']")).sendKeys(string);

	}

	@When("User enter IFSC Code {string}")
	public void user_enter_ifsc_code(String string) throws InterruptedException {
		driver.findElement(By.xpath("//input[@id='bankifsc']")).click();
		Thread.sleep(1000);

		driver.findElement(By.xpath("//input[@id='bankifsc']")).sendKeys(string);
	}

	@When("User enter MICR {string}")
	public void user_enter_micr(String string) throws InterruptedException {
		Thread.sleep(1000);

		WebElement element = driver.findElement(By.xpath("//input[@placeholder='Bank MICR']"));
		String attribute = element.getAttribute("value");

		if (attribute != null && !attribute.trim().isEmpty()) {
			System.out.println("Text box is filled with value:" + attribute);
		}

		else {
			Thread.sleep(2000);

			driver.findElement(By.xpath("//input[@placeholder='Bank MICR']")).sendKeys(string);
		}
	}

	@When("User enter Bank Pincode {string}")
	public void user_enter_bank_pincode(String string) throws InterruptedException {

		Thread.sleep(1000);

		WebElement element = driver.findElement(By.xpath("//input[@placeholder='Bank Pincode']"));
		String attribute = element.getAttribute("value");

		if (attribute != null && !attribute.trim().isEmpty()) {
			System.out.println("Text box is filled with value:" + attribute);
		}

		else {
			Thread.sleep(1000);

			driver.findElement(By.xpath("//input[@placeholder='Bank Pincode']")).sendKeys(string);
		}
	}

	@When("User Click Verify & proceed")
	public void user_click_verify_proceed() throws InterruptedException {

		driver.findElement(By.xpath("//button[@class='b-btn bankverifysub']")).click();
		Thread.sleep(5000);

		driver.findElement(By.xpath("//a[text()='Proceed Anyway']")).click();
		Thread.sleep(2000);

		if (driver.findElement(By.xpath("//div[@class='verify-bank-sec']")).isDisplayed()) {
			Thread.sleep(2000);
			driver.findElement(By.xpath("//a[text()='Proceed']")).click();

			Thread.sleep(5000);

			WebElement element2 = driver.findElement(By.xpath("(//div[@role='alertdialog'])[1]"));

			if (element2.isDisplayed()) {
				Thread.sleep(5000);

				driver.findElement(By.xpath("//button[text()='OK']")).click();

				Thread.sleep(5000);

				Set<String> windowHandles1 = driver.getWindowHandles();
				ArrayList<String> li1 = new ArrayList<String>(windowHandles1);

				driver.switchTo().window(li1.get(1));

				Thread.sleep(50000);

				driver.navigate().refresh();

				Thread.sleep(2000);

				WebElement refresh = driver.findElement(By.xpath("//button[@id='refresh']"));
				refresh.click();

				WebElement element4 = driver.findElement(By.xpath("//iframe[@name='ifinbox']"));

				driver.switchTo().frame(element4);

				driver.findElement(By.xpath("(//div[@class='m'])[1]")).click();

				driver.switchTo().defaultContent();

				Thread.sleep(2000);
				WebElement iframe = driver.findElement(By.xpath("//iframe[@id='ifmail']"));

				driver.switchTo().frame(iframe);
				Thread.sleep(5000);

				WebElement element33 = driver.findElement(By.xpath("//div[@id='mail']"));
				String text = element33.getText();
				System.out.println(text);

				if (text.contains("OTP to verify your Mobile Number")) {

					WebElement element3 = driver
							.findElement(By.xpath("//pre[contains(text(),'OTP to verify your Mobile Number')]"));
					String text2 = element3.getText();
					System.out.println("The OTP Message is " + text2);

					String otp = "";
					Pattern pattern = Pattern.compile("\\b\\d{6}\\b");
					Matcher matcher = pattern.matcher(text2);

					if (matcher.find()) {
						otp = matcher.group();
					}

					System.out.println("Extracted OTP: " + otp);
					String digit1 = String.valueOf(otp.charAt(0));
					String digit2 = String.valueOf(otp.charAt(1));
					String digit3 = String.valueOf(otp.charAt(2));
					String digit4 = String.valueOf(otp.charAt(3));
					String digit5 = String.valueOf(otp.charAt(4));
					String digit6 = String.valueOf(otp.charAt(5));

					// Print the stored values
					System.out.println("Individual digits of OTP:");
					System.out.println("Digit 1: " + digit1);
					System.out.println("Digit 2: " + digit2);
					System.out.println("Digit 3: " + digit3);
					System.out.println("Digit 4: " + digit4);
					System.out.println("Digit 5: " + digit5);
					System.out.println("Digit 6: " + digit6);

					driver.switchTo().defaultContent();

					driver.switchTo().window(li1.get(0));

					Thread.sleep(5000);

					driver.findElement(By.xpath("(//input[@autocomplete='one-time-code'])[1]")).sendKeys(digit1);
					Thread.sleep(1000);

					driver.findElement(By.xpath("(//input[@autocomplete='one-time-code'])[2]")).sendKeys(digit2);

					driver.findElement(By.xpath("(//input[@autocomplete='one-time-code'])[3]")).sendKeys(digit3);
					Thread.sleep(1000);

					driver.findElement(By.xpath("(//input[@autocomplete='one-time-code'])[4]")).sendKeys(digit4);
					Thread.sleep(1000);

					driver.findElement(By.xpath("(//input[@autocomplete='one-time-code'])[5]")).sendKeys(digit5);
					Thread.sleep(1000);

					driver.findElement(By.xpath("(//input[@autocomplete='one-time-code'])[6]")).sendKeys(digit6);

				}

				else {
					driver.switchTo().defaultContent();

					WebElement element5 = driver.findElement(By.xpath("//iframe[@name='ifinbox']"));

					driver.switchTo().frame(element5);

					driver.findElement(By.xpath("(//div[@class='m'])[2]")).click();

					driver.switchTo().defaultContent();
					Thread.sleep(2000);

					WebElement iframe2 = driver.findElement(By.xpath("//iframe[@id='ifmail']"));

					driver.switchTo().frame(iframe2);

					WebElement element6 = driver
							.findElement(By.xpath("//pre[contains(text(),'OTP to verify your Mobile Number')]"));

					String text2 = element6.getText();
					System.out.println("The OTP Message is " + text2);

					String otp = "";
					Pattern pattern = Pattern.compile("\\b\\d{6}\\b");
					Matcher matcher = pattern.matcher(text2);

					if (matcher.find()) {
						otp = matcher.group();
					}

					System.out.println("Extracted OTP: " + otp);
					String digit1 = String.valueOf(otp.charAt(0));
					String digit2 = String.valueOf(otp.charAt(1));
					String digit3 = String.valueOf(otp.charAt(2));
					String digit4 = String.valueOf(otp.charAt(3));
					String digit5 = String.valueOf(otp.charAt(4));
					String digit6 = String.valueOf(otp.charAt(5));

					// Print the stored values
					System.out.println("Individual digits of OTP:");
					System.out.println("Digit 1: " + digit1);
					System.out.println("Digit 2: " + digit2);
					System.out.println("Digit 3: " + digit3);
					System.out.println("Digit 4: " + digit4);
					System.out.println("Digit 5: " + digit5);
					System.out.println("Digit 6: " + digit6);

					driver.switchTo().defaultContent();

					driver.switchTo().window(li1.get(0));

					Thread.sleep(5000);

					Thread.sleep(5000);

					driver.findElement(By.xpath("(//input[@autocomplete='one-time-code'])[1]")).sendKeys(digit1);
					Thread.sleep(1000);

					driver.findElement(By.xpath("(//input[@autocomplete='one-time-code'])[2]")).sendKeys(digit2);
					Thread.sleep(1000);

					driver.findElement(By.xpath("(//input[@autocomplete='one-time-code'])[3]")).sendKeys(digit3);
					Thread.sleep(1000);

					driver.findElement(By.xpath("(//input[@autocomplete='one-time-code'])[4]")).sendKeys(digit4);
					Thread.sleep(1000);

					driver.findElement(By.xpath("(//input[@autocomplete='one-time-code'])[5]")).sendKeys(digit5);
					Thread.sleep(1000);

					driver.findElement(By.xpath("(//input[@autocomplete='one-time-code'])[6]")).sendKeys(digit6);

				}

				JavascriptExecutor js = (JavascriptExecutor) driver;
				js.executeScript("window.scrollBy(0, 500);");

				// Alternatively, scroll to the bottom of the page
				js.executeScript("window.scrollTo(0, document.body.scrollHeight);");

				Thread.sleep(5000);

				driver.findElement(By.xpath("//button[text()='Continue']")).click();
				Thread.sleep(5000);

				js.executeScript("document.body.style.zoom='0.5'");
				Thread.sleep(2000);

				WebElement iciciBank = driver.findElement(By.xpath("(//button[@type='button'])[2]"));

				Thread.sleep(2000);

				driver.findElement(By.xpath("//button[text()='Continue']")).click();
				Thread.sleep(2000);

				driver.findElement(By.xpath("//button[text()='Accept']")).click();

				Thread.sleep(6000);

			}
		}

		Thread.sleep(4000);

		driver.findElement(By.xpath("//input[@id='email']")).click();

		driver.findElement(By.xpath("//input[@id='email']")).sendKeys("ekycautomationtesting@gmail.com");

		Thread.sleep(2000);

		driver.findElement(By.xpath("//button[text()='Send OTP']")).click();
		Thread.sleep(2000);

		Set<String> windowHandles1 = driver.getWindowHandles();
		ArrayList<String> li1 = new ArrayList<String>(windowHandles1);

		driver.switchTo().window(li1.get(1));
		Thread.sleep(2000);

		driver.navigate().to(
				"https://accounts.google.com/v3/signin/identifier?continue=https%3A%2F%2Fmail.google.com%2Fmail%2F&ifkv=AeZLP98Nx4kb7r-4RZxGrVQtj5QaSyju8lo1mLNGcva6iZgbCc3ChrzQFN4cYcp73fpv9QjLsVGZ9w&rip=1&sacu=1&service=mail&flowName=GlifWebSignIn&flowEntry=ServiceLogin&dsh=S118533030%3A1734410613493850&ddm=1");

		Thread.sleep(2000);
		driver.findElement(By.xpath("//input[@type='email']")).sendKeys("ekycautomationtesting@gmail.com");

		driver.findElement(By.xpath("//span[text()='Next']")).click();
		Thread.sleep(6000);

		driver.findElement(By.xpath("//input[@type='password']")).sendKeys("NaviaAutomationTesting@24");
		Thread.sleep(2000);

		driver.findElement(By.xpath("//span[text()='Next']")).click();
		Thread.sleep(30000);

		Thread.sleep(5000);

		WebElement otp1 = driver.findElement(By.xpath(
				"(//span[text()='OTP Verification']//ancestor::td//following-sibling::span[contains(text(),'Dear')])[1]"));
		String text = otp1.getText();
		System.err.println(text);

		String otp = null;
		Pattern pattern = Pattern.compile("\\b\\d{4}\\b"); // Matches four consecutive digits
		Matcher matcher = pattern.matcher(text);
		if (matcher.find()) {
			otp = matcher.group();
		}

		System.out.println("OTP: " + otp);

		String[] otpDigits = otp.split("");

		// Store each digit in a separate variable
		String digit1 = otpDigits[0];
		String digit2 = otpDigits[1];
		String digit3 = otpDigits[2];
		String digit4 = otpDigits[3];

		// Print each digit
		System.out.println("Digit 1: " + digit1);
		System.out.println("Digit 2: " + digit2);
		System.out.println("Digit 3: " + digit3);
		System.out.println("Digit 4: " + digit4);
		Thread.sleep(5000);

		driver.findElement(By.xpath("(//span[text()='OTP Verification']//ancestor::td[1]//ancestor::tr[1]/td[2])[1]"))
				.click();

		Thread.sleep(5000);

		driver.findElement(By.xpath("//div[@aria-label='Delete']")).click();

		driver.switchTo().defaultContent();

		driver.switchTo().window(li1.get(0));
		Thread.sleep(5000);

		driver.findElement(By.xpath("(//a[text()='Okay'])[1]")).click();

		driver.findElement(By.xpath("//input[@name='emailotp']")).sendKeys(otpDigits);

		Thread.sleep(5000);
		driver.findElement(By.xpath("(//button[text()='Verify'])[3]")).click();
		Thread.sleep(2000);

//		driver.findElement(By.xpath("(//a[text()='Okay'])[1]")).click();
//		Thread.sleep(2000);

		// driver.findElement(By.xpath("//button[contains(text(),'Next')]")).click();

		Thread.sleep(5000);

		WebElement element2 = driver.findElement(By.xpath("//div[@id='account-aggregator']"));

		if (element2.isDisplayed()) {
			driver.findElement(By.xpath("//a[@class='ok_btn']")).click();

		} else {
			System.out.println("No Account Aggregator Pop up Showing");
		}

	}

	@Then("Verify the Statement not Fetch if should not enter Valid account number")
	public void verify_the_statement_not_fetch_if_should_not_enter_valid_account_number() throws InterruptedException {

		Thread.sleep(5000);

		// driver.findElement(By.xpath("//input[@value='Continue
		// >>']//parent::form")).click();

		WebElement element2 = driver.findElement(By.xpath("//span[@id='select2-bankproof-container']"));
		String text = element2.getText();
		System.out.println(text);

		if (text.contains("Latest 3 Month Bank Statement (With IFSC Code)")) {
			System.out.println("6 months Statement Fetched automatically");
		} else {

			System.out.println("Statement not Fetch ");
		}
	}

	@Then("User Click Try Another Bank")
	public void user_click_try_another_bank() {
		driver.findElement(By.xpath("//a[@class='bank_details_manually bank_details_out']")).click();
	}

	@Then("User Click Enter Bank Details Manually Again")
	public void user_click_enter_bank_details_manually_again() {
		driver.findElement(By.xpath("//a[@class='bank_details_manually bank_details_in']")).click();

	}

	@Then("Verify the All the Text Field is Blank")
	public void verify_the_all_the_text_field_is_blank() throws InterruptedException {
		Thread.sleep(1000);

		WebElement element = driver.findElement(By.xpath("//input[@id='bankacno']"));
		String data = element.getAttribute("value");
		System.out.println("The entered Bank Account Number is " + data);

		if (data.isEmpty()) {
			System.out.println("Verified Bank Account Field is Blank");
		}

		else {
			System.out.println("Verified Bank Account Field is Not Blank");

		}

		WebElement element1 = driver.findElement(By.xpath("//input[@id='bankifsc']"));
		String domAttribute1 = element1.getAttribute("value");
		System.out.println("The entered IFSC Code is " + domAttribute1);

		if (domAttribute1.isEmpty()) {
			System.out.println("Verified IFSC Field is Blank");
		}

		else {
			System.out.println("Verified IFSC Field is Not Blank");

		}

		WebElement element2 = driver.findElement(By.xpath("//input[@id='bankmicr']"));
		String domAttribute2 = element2.getAttribute("value");
		System.out.println("The entered Bank MICR  is " + domAttribute2);

		if (domAttribute2.isEmpty()) {
			System.out.println("Verified Bank MICR Field is Blank");
		}

		else {
			System.out.println("Verified Bank MICR Field is Not Blank");

		}

		WebElement element3 = driver.findElement(By.xpath("//input[@id='bankname']"));
		String domAttribute3 = element3.getAttribute("value");
		System.out.println("The entered Bank Name  is " + domAttribute3);

		if (domAttribute2.isEmpty()) {
			System.out.println("Verified Bank Name Field is Blank");
		}

		else {
			System.out.println("Verified Bank Name Field is Not Blank");

		}
	}

	@When("User Check the FIP or Non FIP bank then proceed")
	public void user_check_the_fip_or_non_fip_bank_then_proceed() throws InterruptedException {

		driver.findElement(By.xpath("//button[@class='b-btn bankverifysub']")).click();
		Thread.sleep(5000);

		driver.findElement(By.xpath("//a[text()='Proceed Anyway']")).click();
		Thread.sleep(2000);

		String title = driver.getCurrentUrl();
		System.out.println(title);

		if (title.equalsIgnoreCase("https://open.navia.co.in/bank_details_aggree.php")) {
			Thread.sleep(2000);
			driver.findElement(By.xpath("//a[text()='Proceed']")).click();

			Thread.sleep(5000);

			WebElement element2 = driver.findElement(By.xpath("(//div[@role='alertdialog'])[1]"));

			if (element2.isDisplayed()) {
				Thread.sleep(5000);

				driver.findElement(By.xpath("//button[text()='OK']")).click();

				Thread.sleep(5000);

				Set<String> windowHandles1 = driver.getWindowHandles();
				ArrayList<String> li1 = new ArrayList<String>(windowHandles1);

				driver.switchTo().window(li1.get(1));

				Thread.sleep(50000);

				driver.navigate().refresh();

				Thread.sleep(2000);

				WebElement refresh = driver.findElement(By.xpath("//button[@id='refresh']"));
				refresh.click();

				WebElement element4 = driver.findElement(By.xpath("//iframe[@name='ifinbox']"));

				driver.switchTo().frame(element4);

				driver.findElement(By.xpath("(//div[@class='m'])[1]")).click();

				driver.switchTo().defaultContent();

				Thread.sleep(2000);
				WebElement iframe = driver.findElement(By.xpath("//iframe[@id='ifmail']"));

				driver.switchTo().frame(iframe);
				Thread.sleep(5000);

				WebElement element33 = driver.findElement(By.xpath("//div[@id='mail']"));
				String text = element33.getText();
				System.out.println(text);

				if (text.contains("OTP to verify your Mobile Number")) {

					WebElement element3 = driver
							.findElement(By.xpath("//pre[contains(text(),'OTP to verify your Mobile Number')]"));
					String text2 = element3.getText();
					System.out.println("The OTP Message is " + text2);

					String otp = "";
					Pattern pattern = Pattern.compile("\\b\\d{6}\\b");
					Matcher matcher = pattern.matcher(text2);

					if (matcher.find()) {
						otp = matcher.group();
					}

					System.out.println("Extracted OTP: " + otp);
					String digit1 = String.valueOf(otp.charAt(0));
					String digit2 = String.valueOf(otp.charAt(1));
					String digit3 = String.valueOf(otp.charAt(2));
					String digit4 = String.valueOf(otp.charAt(3));
					String digit5 = String.valueOf(otp.charAt(4));
					String digit6 = String.valueOf(otp.charAt(5));

					// Print the stored values
					System.out.println("Individual digits of OTP:");
					System.out.println("Digit 1: " + digit1);
					System.out.println("Digit 2: " + digit2);
					System.out.println("Digit 3: " + digit3);
					System.out.println("Digit 4: " + digit4);
					System.out.println("Digit 5: " + digit5);
					System.out.println("Digit 6: " + digit6);

					driver.switchTo().defaultContent();

					driver.switchTo().window(li1.get(0));

					Thread.sleep(5000);

					driver.findElement(By.xpath("(//input[@autocomplete='one-time-code'])[1]")).sendKeys(digit1);
					Thread.sleep(1000);

					driver.findElement(By.xpath("(//input[@autocomplete='one-time-code'])[2]")).sendKeys(digit2);

					driver.findElement(By.xpath("(//input[@autocomplete='one-time-code'])[3]")).sendKeys(digit3);
					Thread.sleep(1000);

					driver.findElement(By.xpath("(//input[@autocomplete='one-time-code'])[4]")).sendKeys(digit4);
					Thread.sleep(1000);

					driver.findElement(By.xpath("(//input[@autocomplete='one-time-code'])[5]")).sendKeys(digit5);
					Thread.sleep(1000);

					driver.findElement(By.xpath("(//input[@autocomplete='one-time-code'])[6]")).sendKeys(digit6);

				}

				else {
					driver.switchTo().defaultContent();

					WebElement element5 = driver.findElement(By.xpath("//iframe[@name='ifinbox']"));

					driver.switchTo().frame(element5);

					driver.findElement(By.xpath("(//div[@class='m'])[2]")).click();

					driver.switchTo().defaultContent();
					Thread.sleep(2000);

					WebElement iframe2 = driver.findElement(By.xpath("//iframe[@id='ifmail']"));

					driver.switchTo().frame(iframe2);

					WebElement element6 = driver
							.findElement(By.xpath("//pre[contains(text(),'OTP to verify your Mobile Number')]"));

					String text2 = element6.getText();
					System.out.println("The OTP Message is " + text2);

					String otp = "";
					Pattern pattern = Pattern.compile("\\b\\d{6}\\b");
					Matcher matcher = pattern.matcher(text2);

					if (matcher.find()) {
						otp = matcher.group();
					}

					System.out.println("Extracted OTP: " + otp);
					String digit1 = String.valueOf(otp.charAt(0));
					String digit2 = String.valueOf(otp.charAt(1));
					String digit3 = String.valueOf(otp.charAt(2));
					String digit4 = String.valueOf(otp.charAt(3));
					String digit5 = String.valueOf(otp.charAt(4));
					String digit6 = String.valueOf(otp.charAt(5));

					// Print the stored values
					System.out.println("Individual digits of OTP:");
					System.out.println("Digit 1: " + digit1);
					System.out.println("Digit 2: " + digit2);
					System.out.println("Digit 3: " + digit3);
					System.out.println("Digit 4: " + digit4);
					System.out.println("Digit 5: " + digit5);
					System.out.println("Digit 6: " + digit6);

					driver.switchTo().defaultContent();

					driver.switchTo().window(li1.get(0));

					Thread.sleep(5000);

					Thread.sleep(5000);

					driver.findElement(By.xpath("(//input[@autocomplete='one-time-code'])[1]")).sendKeys(digit1);
					Thread.sleep(1000);

					driver.findElement(By.xpath("(//input[@autocomplete='one-time-code'])[2]")).sendKeys(digit2);
					Thread.sleep(1000);

					driver.findElement(By.xpath("(//input[@autocomplete='one-time-code'])[3]")).sendKeys(digit3);
					Thread.sleep(1000);

					driver.findElement(By.xpath("(//input[@autocomplete='one-time-code'])[4]")).sendKeys(digit4);
					Thread.sleep(1000);

					driver.findElement(By.xpath("(//input[@autocomplete='one-time-code'])[5]")).sendKeys(digit5);
					Thread.sleep(1000);

					driver.findElement(By.xpath("(//input[@autocomplete='one-time-code'])[6]")).sendKeys(digit6);

				}

				JavascriptExecutor js = (JavascriptExecutor) driver;
				js.executeScript("window.scrollBy(0, 500);");

				// Alternatively, scroll to the bottom of the page
				js.executeScript("window.scrollTo(0, document.body.scrollHeight);");

				Thread.sleep(5000);

				driver.findElement(By.xpath("//button[text()='Continue']")).click();
				Thread.sleep(5000);

				js.executeScript("document.body.style.zoom='0.5'");
				Thread.sleep(2000);

				WebElement iciciBank = driver.findElement(By.xpath("(//button[@type='button'])[2]"));

				Thread.sleep(2000);

				driver.findElement(By.xpath("//button[text()='Continue']")).click();
				Thread.sleep(2000);

				driver.findElement(By.xpath("//button[text()='Accept']")).click();

				Thread.sleep(6000);

			}
		}

		Thread.sleep(4000);

		driver.findElement(By.xpath("//input[@id='email']")).click();

		driver.findElement(By.xpath("//input[@id='email']")).sendKeys("ekycautomationtesting@gmail.com");

		Thread.sleep(2000);

		driver.findElement(By.xpath("//button[text()='Send OTP']")).click();
		Thread.sleep(2000);

		Set<String> windowHandles1 = driver.getWindowHandles();
		ArrayList<String> li1 = new ArrayList<String>(windowHandles1);

		driver.switchTo().window(li1.get(1));
		Thread.sleep(2000);

		driver.navigate().to(
				"https://accounts.google.com/v3/signin/identifier?continue=https%3A%2F%2Fmail.google.com%2Fmail%2F&ifkv=AeZLP98Nx4kb7r-4RZxGrVQtj5QaSyju8lo1mLNGcva6iZgbCc3ChrzQFN4cYcp73fpv9QjLsVGZ9w&rip=1&sacu=1&service=mail&flowName=GlifWebSignIn&flowEntry=ServiceLogin&dsh=S118533030%3A1734410613493850&ddm=1");

		Thread.sleep(2000);
		driver.findElement(By.xpath("//input[@type='email']")).sendKeys("ekycautomationtesting@gmail.com");

		driver.findElement(By.xpath("//span[text()='Next']")).click();
		Thread.sleep(6000);

		driver.findElement(By.xpath("//input[@type='password']")).sendKeys("NaviaAutomationTesting@24");
		Thread.sleep(2000);

		driver.findElement(By.xpath("//span[text()='Next']")).click();
		Thread.sleep(30000);

		Thread.sleep(5000);

		WebElement otp1t = driver.findElement(By.xpath(
				"(//span[text()='OTP Verification']//ancestor::td//following-sibling::span[contains(text(),'Dear')])[1]"));
		String textt = otp1t.getText();
		System.err.println(textt);

		String otpt = null;
		Pattern patternt = Pattern.compile("\\b\\d{4}\\b"); // Matches four consecutive digits
		Matcher matchert = patternt.matcher(textt);
		if (matchert.find()) {
			otpt = matchert.group();
		}

		System.out.println("OTP: " + otpt);

		String[] otpDigitst = otpt.split("");

		// Store each digit in a separate variable
		String digit1t = otpDigitst[0];
		String digit2t = otpDigitst[1];
		String digit3t = otpDigitst[2];
		String digit4t = otpDigitst[3];

		// Print each digit
		System.out.println("Digit 1: " + digit1t);
		System.out.println("Digit 2: " + digit2t);
		System.out.println("Digit 3: " + digit3t);
		System.out.println("Digit 4: " + digit4t);
		Thread.sleep(5000);

		driver.findElement(By.xpath("(//span[text()='OTP Verification']//ancestor::td[1]//ancestor::tr[1]/td[2])[1]"))
				.click();

		Thread.sleep(5000);

		driver.findElement(By.xpath("//div[@aria-label='Delete']")).click();

		driver.switchTo().defaultContent();

		driver.switchTo().window(li1.get(0));
		Thread.sleep(5000);

		driver.findElement(By.xpath("(//a[text()='Okay'])[1]")).click();

		driver.findElement(By.xpath("//input[@name='emailotp']")).sendKeys(otpDigitst);

		Thread.sleep(5000);
		driver.findElement(By.xpath("(//button[text()='Verify'])[3]")).click();
		Thread.sleep(2000);

//			driver.findElement(By.xpath("(//a[text()='Okay'])[1]")).click();
//			Thread.sleep(2000);

		// driver.findElement(By.xpath("//button[contains(text(),'Next')]")).click();

		Thread.sleep(5000);

		WebElement element2 = driver.findElement(By.xpath("//div[@id='account-aggregator']"));

		if (element2.isDisplayed()) {
			driver.findElement(By.xpath("//a[@class='ok_btn']")).click();

		}

	}

	@Then("Check without fill any details click the next button showing error popup")
	public void check_without_fill_any_details_click_the_next_button_showing_error_popup() {

		driver.findElement(By.xpath("//button[@id='submitform']")).click();
		JavascriptExecutor js = (JavascriptExecutor) driver;

		WebElement maritalStatus = driver.findElement(By.xpath("//span[contains(text(),'marital')]"));
		boolean displayed = maritalStatus.isDisplayed();
		System.out.println("Please Select Marital Status Error Message Showing: " + displayed);
		if (displayed) {
			js.executeScript("arguments[0].style.border='3px solid red'", maritalStatus);
		}

		WebElement mothersName = driver.findElement(By.xpath("(//span[contains(text(),'mother')])[1]"));
		boolean displayed1 = mothersName.isDisplayed();
		System.out.println("Enter Mother's name Error Message Showing: " + displayed1);
		if (displayed1) {
			js.executeScript("arguments[0].style.border='3px solid red'", mothersName);
		}

		WebElement fathersName = driver.findElement(By.xpath("(//span[contains(text(),'father')])[1]"));
		boolean displayed2 = fathersName.isDisplayed();
		System.out.println("Enter Father's name Error Message Showing: " + displayed2);
		if (displayed2) {
			js.executeScript("arguments[0].style.border='3px solid red'", fathersName);
		}

		WebElement educationalQualification = driver
				.findElement(By.xpath("//span[contains(text(),'Please educational qualification')]"));
		boolean displayed3 = educationalQualification.isDisplayed();
		System.out.println("Please educational qualification Error Message Showing: " + displayed3);
		if (displayed3) {
			js.executeScript("arguments[0].style.border='3px solid red'", educationalQualification);
		}

		WebElement occupation = driver.findElement(By.xpath("//span[contains(text(),'Please select occupation')]"));
		boolean displayed4 = occupation.isDisplayed();
		System.out.println("Please select occupation Error Message Showing: " + displayed4);
		if (displayed4) {
			js.executeScript("arguments[0].style.border='3px solid red'", occupation);
		}

		WebElement stockMarketExperience = driver
				.findElement(By.xpath("//span[contains(text(),'Please select experienced in stock market')]"));
		boolean displayed5 = stockMarketExperience.isDisplayed();
		System.out.println("Please select experienced in stock market Error Message Showing: " + displayed5);
		if (displayed5) {
			js.executeScript("arguments[0].style.border='3px solid red'", stockMarketExperience);
		}

		WebElement sourceOfIncome = driver
				.findElement(By.xpath("//span[contains(text(),'Please select source of income')]"));
		boolean displayed6 = sourceOfIncome.isDisplayed();
		System.out.println("Please select source of income Error Message Showing: " + displayed6);
		if (displayed6) {
			js.executeScript("arguments[0].style.border='3px solid red'", sourceOfIncome);
		}
	}

	@Then("User Occupation for others field")
	public void user_occupation_for_others_field() {

		driver.findElement(By.xpath("//label[text()='Others (please specify)']//parent::div")).click();

	}

	@Then("User enter Source of Income for Others Select")
	public void user_enter_source_of_income_for_others_select() {

		driver.findElement(By.xpath("//label[text()='Others']//parent::div")).click();

	}

	@Then("User Verify the Source of Income and Occupation Text popup")
	public void user_verify_the_source_of_income_and_occupation_text_popup() throws InterruptedException {
		driver.findElement(By.xpath("//button[@id='submitform']")).click();
		JavascriptExecutor js = (JavascriptExecutor) driver;

		WebElement maritalStatus = driver
				.findElement(By.xpath("//span[contains(text(),'Please Enter Your Occupation')]"));
		boolean displayed = maritalStatus.isDisplayed();
		System.out.println("Please Enter Your Occupation Error Message Showing: " + displayed);
		if (displayed) {
			js.executeScript("arguments[0].style.border='3px solid red'", maritalStatus);
		}

		WebElement mothersName = driver.findElement(By.xpath("//span[contains(text(),'Source')]"));
		boolean displayed1 = mothersName.isDisplayed();
		System.out.println("Please enter your source income " + displayed1);
		if (displayed1) {
			js.executeScript("arguments[0].style.border='3px solid red'", mothersName);
		}

		WebElement mothersName2 = driver.findElement(By.xpath("//span[contains(text(),'Nationality')]"));
		boolean displayed12 = mothersName2.isDisplayed();
		System.out.println("Please enter Nationality Others " + displayed12);
		if (displayed12) {
			js.executeScript("arguments[0].style.border='3px solid red'", mothersName2);
		}

		WebElement mothersName21 = driver.findElement(By.xpath("//span[contains(text(),'Select country of birth')]"));
		boolean displayed121 = mothersName21.isDisplayed();
		System.out.println("Please Select country of birth " + displayed121);
		if (displayed121) {
			js.executeScript("arguments[0].style.border='3px solid red'", mothersName21);
		}
		Thread.sleep(1000);

		WebElement mothersName212 = driver
				.findElement(By.xpath("(//span[contains(text(),'Identification Number')])[1]"));
		boolean displayed1212 = mothersName212.isDisplayed();
		System.out.println("Enter Your Identification Number" + displayed1212);
		if (displayed1212) {
			js.executeScript("arguments[0].style.border='3px solid red'", mothersName212);
		}
	}

	@Then("User enter Spouse Name {string}")
	public void user_enter_spouse_name(String string) throws InterruptedException {
		Thread.sleep(1000);

		driver.findElement(By.xpath("//input[@placeholder='Spouse Name']")).sendKeys(string);

	}

	@Then("User enter Other Specify Occupation {string}")
	public void user_enter_other_specify_occupation(String string) throws InterruptedException {

		driver.findElement(By.xpath("//input[@placeholder='Occupation *']")).sendKeys(string);
		Thread.sleep(1000);

	}

	@Then("User enter Source of Income Others {string}")
	public void user_enter_source_of_income_others(String string) throws InterruptedException {
		Thread.sleep(1000);

		driver.findElement(By.xpath("//input[@placeholder='Source of Income *']")).sendKeys(string);

	}

	@Then("User enter Nationality Other\\(please Specify) {string}")
	public void user_enter_nationality_other_please_specify(String string) throws InterruptedException {

		Thread.sleep(1000);

		driver.findElement(By.xpath("//input[@placeholder='Nationality Others']")).sendKeys(string);

	}

	@Then("User Verify Valid Identification Number Popup")
	public void user_verify_valid_identification_number_popup() {
		driver.findElement(By.xpath("//button[@id='submitform']")).click();
		JavascriptExecutor js = (JavascriptExecutor) driver;

		WebElement mothersName212 = driver.findElement(By.xpath("//span[contains(text(),'valid')]"));
		boolean displayed1212 = mothersName212.isDisplayed();
		System.out.println("Enter Your valid Identification Number" + displayed1212);
		if (displayed1212) {
			js.executeScript("arguments[0].style.border='3px solid red'", mothersName212);
		}
	}

	@Then("User Select Nationality Other\\(please Specify) {string} and Select Country of Birth {string}")
	public void user_select_nationality_other_please_specify_and_select_country_of_birth(String string, String string2)
			throws InterruptedException {

		driver.findElement(By.xpath("//span[@class='select2-selection__arrow']")).click();

		Thread.sleep(1000);

		WebElement element = driver.findElement(By.xpath("//select[@id='cob']"));
		Thread.sleep(1000);

		Select s = new Select(element);
		s.selectByVisibleText(" BRITISH INDIAN OCEAN TERRITORY");

		Thread.sleep(3000);

		Thread.sleep(1000);

		driver.findElement(By.xpath("//input[@placeholder='Nationality Others']")).sendKeys(string);

	}

	@Then("User Check Declaration Link")
	public void user_check_declaration_link() throws InterruptedException {
		Thread.sleep(1000);

		driver.findElement(By.xpath("//a[text()=' Declaration']")).click();

		Set<String> windowHandles1 = driver.getWindowHandles();
		ArrayList<String> li1 = new ArrayList<String>(windowHandles1);

		int size = li1.size();
		System.out.println(size);

		driver.switchTo().window(li1.get(2));
		Thread.sleep(1000);

		driver.close();

		driver.switchTo().window(li1.get(0));
		Thread.sleep(1000);

	}

	@Then("User Click Next for Personal Details")
	public void user_click_next_for_personal_details() throws InterruptedException {
		Thread.sleep(1000);

		driver.findElement(By.xpath("//button[@id='submitform']")).click();

	}

	@When("User does not upload documents and clicks the {string} button")
	public void user_does_not_upload_documents_and_clicks_the_button(String string) throws InterruptedException {
		Thread.sleep(1000);

		driver.findElement(By.xpath("//button[@id='" + string + "']")).click();

	}

	@Then("Verify popups for:")
	public void verify_popups_for(io.cucumber.datatable.DataTable dataTable) throws InterruptedException {
		List<String> expectedMessages = dataTable.asList();
		Thread.sleep(1000);
		System.out.println(expectedMessages);
		// Find the actual message from the web element
		WebElement element = driver.findElement(By.xpath("//span[contains(text(),'upload pan')]"));
		String actualMessage = element.getText();
		System.out.println(actualMessage);
		// Verify each expected message is in the actual message
		for (String expected : expectedMessages) {
			if (actualMessage.contains(expected)) {

				System.out.println("Verified the Please Upload Bank Proof Popup Shown" + actualMessage);
			} else {
				System.out.println("Verified the Please Upload Bank Proof Popup Not Shown" + actualMessage);
			}
		}

		// If all messages match, log success
		System.out.println("All expected messages are verified successfully.");

		Thread.sleep(1000);

	}

	@When("Last three months' statement is fetched")
	public void last_three_months_statement_is_fetched() throws InterruptedException {
		Thread.sleep(5000);

		WebElement element2 = driver.findElement(By.xpath("//span[@id='select2-bankproof-container']"));
		String text = element2.getText();
		System.out.println("Fetched text: " + text);

		if (text.contains("Latest 3 Month Bank Statement (With IFSC Code)")) {
			System.out.println("6 months Statement Fetched automatically");
			driver.findElement(By.xpath("(//button[text()='View'])[1]")).click();
			driver.findElement(By.xpath("(//button[@class='close-button'])[1]")).click();
			Thread.sleep(1000);

			proceedWithUpload = false; // Do not proceed with upload steps
		} else {
			WebElement element = driver.findElement(By.xpath("(//span[@class='form-error'])[1]"));
			String text2 = element.getText();
			System.out.println("6 months Statement Not Fetched: " + text2);

			proceedWithUpload = true; // Proceed with upload steps
		}

	}

	@When("User Click Bank Proof, Select {string} and Click upload")
	public void user_click_bank_proof_select_and_click_upload(String string) throws InterruptedException {

		if (!proceedWithUpload) {
			System.out.println("Skipping upload step because the statement was fetched automatically.");
			return;
		}

		else {
			driver.findElement(
					By.xpath("//div[@class='document_upload']//descendant::span[@class='select2-selection__arrow']"))
					.click();
			Thread.sleep(1000);

			driver.findElement(By.xpath("//li[text()='" + string + "']")).click();
		}
	}

	@When("User uploads a Bank proof more than 3MB in PDF format")
	public void user_uploads_a_bank_proof_more_than_3mb_in_pdf_format() throws InterruptedException, AWTException {

		if (!proceedWithUpload) {
			System.out.println("Skipping upload step because the statement was fetched automatically.");
			return;
		}

		else {
			Thread.sleep(5000);

			driver.findElement(By.xpath("(//label[contains(@class,'btn_upload')])[1]")).click();
			Thread.sleep(2000);
			StringSelection s1 = new StringSelection(
					"C:\\Users\\Venkateshwaran\\Desktop\\Ekyc\\Bank_Proof\\Bank_Proof_MT3PDF");
			Toolkit.getDefaultToolkit().getSystemClipboard().setContents(s1, null);

			Robot robot = new Robot();
			robot.keyPress(KeyEvent.VK_CONTROL);
			robot.keyPress(KeyEvent.VK_V);
			robot.keyRelease(KeyEvent.VK_V);
			robot.keyRelease(KeyEvent.VK_CONTROL);
			robot.keyPress(KeyEvent.VK_ENTER);
			robot.keyRelease(KeyEvent.VK_ENTER);

			Thread.sleep(2000);

			StringSelection s2 = new StringSelection("Bank_Pass_Book_Entries_Negative.pdf");
			Toolkit.getDefaultToolkit().getSystemClipboard().setContents(s2, null);

			robot.keyPress(KeyEvent.VK_CONTROL);
			robot.keyPress(KeyEvent.VK_V);
			robot.keyRelease(KeyEvent.VK_V);
			robot.keyRelease(KeyEvent.VK_CONTROL);
			robot.keyPress(KeyEvent.VK_ENTER);
			robot.keyRelease(KeyEvent.VK_ENTER);

			Thread.sleep(2000);
		}

	}

	@When("User uploads a Bank proof more than 3MB in image format")
	public void user_uploads_a_bank_proof_more_than_3mb_in_image_format() throws InterruptedException, AWTException {

		if (!proceedWithUpload) {
			System.out.println("Skipping upload step because the statement was fetched automatically.");
			return;
		}

		else {

			Thread.sleep(5000);

			driver.findElement(By.xpath("(//label[contains(@class,'btn_upload')])[1]")).click();
			Thread.sleep(2000);
			StringSelection s1 = new StringSelection(
					"C:\\Users\\Venkateshwaran\\Desktop\\Ekyc\\Bank_Proof\\Bank_Proof_MT3Image");
			Toolkit.getDefaultToolkit().getSystemClipboard().setContents(s1, null);

			Robot robot = new Robot();
			robot.keyPress(KeyEvent.VK_CONTROL);
			robot.keyPress(KeyEvent.VK_V);
			robot.keyRelease(KeyEvent.VK_V);
			robot.keyRelease(KeyEvent.VK_CONTROL);
			robot.keyPress(KeyEvent.VK_ENTER);
			robot.keyRelease(KeyEvent.VK_ENTER);

			Thread.sleep(2000);

			StringSelection s2 = new StringSelection("Signature_Negative_Image.jpg");
			Toolkit.getDefaultToolkit().getSystemClipboard().setContents(s2, null);

			robot.keyPress(KeyEvent.VK_CONTROL);
			robot.keyPress(KeyEvent.VK_V);
			robot.keyRelease(KeyEvent.VK_V);
			robot.keyRelease(KeyEvent.VK_CONTROL);
			robot.keyPress(KeyEvent.VK_ENTER);
			robot.keyRelease(KeyEvent.VK_ENTER);

			Thread.sleep(2000);

			driver.findElement(By.xpath("//button[text()='Use Orginal']")).click();

			Thread.sleep(2000);

			driver.findElement(By.xpath("//div[@class='rmvebtn']//descendant::input[@value='x']")).click();
		}
	}

	@When("User uploads a protected PDF Bank proof more than 3MB")
	public void user_uploads_a_protected_pdf_bank_proof_more_than_3mb() throws InterruptedException, AWTException {

		if (!proceedWithUpload) {
			System.out.println("Skipping upload step because the statement was fetched automatically.");
			return;
		}

		else {

			Thread.sleep(5000);

			driver.findElement(By.xpath("(//label[contains(@class,'btn_upload')])[1]")).click();
			Thread.sleep(2000);
			StringSelection s1 = new StringSelection(
					"C:\\Users\\Venkateshwaran\\Desktop\\Ekyc\\Bank_Proof\\Bank_Proof_MT3_Protected");
			Toolkit.getDefaultToolkit().getSystemClipboard().setContents(s1, null);

			Robot robot = new Robot();
			robot.keyPress(KeyEvent.VK_CONTROL);
			robot.keyPress(KeyEvent.VK_V);
			robot.keyRelease(KeyEvent.VK_V);
			robot.keyRelease(KeyEvent.VK_CONTROL);
			robot.keyPress(KeyEvent.VK_ENTER);
			robot.keyRelease(KeyEvent.VK_ENTER);

			Thread.sleep(2000);

			StringSelection s2 = new StringSelection("Bank_Proof_protected_5MB.pdf");
			Toolkit.getDefaultToolkit().getSystemClipboard().setContents(s2, null);

			robot.keyPress(KeyEvent.VK_CONTROL);
			robot.keyPress(KeyEvent.VK_V);
			robot.keyRelease(KeyEvent.VK_V);
			robot.keyRelease(KeyEvent.VK_CONTROL);
			robot.keyPress(KeyEvent.VK_ENTER);
			robot.keyRelease(KeyEvent.VK_ENTER);

			Thread.sleep(2000);
		}
	}

	@When("User uploads a protected PDF Bank proof less than 3MB")
	public void user_uploads_a_protected_pdf_bank_proof_less_than_3mb() throws InterruptedException, AWTException {

		if (!proceedWithUpload) {
			System.out.println("Skipping upload step because the statement was fetched automatically.");
			return;
		}

		else {

			Thread.sleep(5000);

			driver.findElement(By.xpath("(//label[contains(@class,'btn_upload')])[1]")).click();
			Thread.sleep(2000);
			StringSelection s1 = new StringSelection(
					"C:\\Users\\Venkateshwaran\\Desktop\\Ekyc\\Bank_Proof\\Bank_Proof_LT3_Protected");
			Toolkit.getDefaultToolkit().getSystemClipboard().setContents(s1, null);

			Robot robot = new Robot();
			robot.keyPress(KeyEvent.VK_CONTROL);
			robot.keyPress(KeyEvent.VK_V);
			robot.keyRelease(KeyEvent.VK_V);
			robot.keyRelease(KeyEvent.VK_CONTROL);
			robot.keyPress(KeyEvent.VK_ENTER);
			robot.keyRelease(KeyEvent.VK_ENTER);

			Thread.sleep(2000);

			StringSelection s2 = new StringSelection("Bank_proof_protected_2kb.pdf");
			Toolkit.getDefaultToolkit().getSystemClipboard().setContents(s2, null);

			robot.keyPress(KeyEvent.VK_CONTROL);
			robot.keyPress(KeyEvent.VK_V);
			robot.keyRelease(KeyEvent.VK_V);
			robot.keyRelease(KeyEvent.VK_CONTROL);
			robot.keyPress(KeyEvent.VK_ENTER);
			robot.keyRelease(KeyEvent.VK_ENTER);
		}

	}

	@When("User uploads a corrupted PDF Bank proof more than 3MB")
	public void user_uploads_a_corrupted_pdf_bank_proof_more_than_3mb() throws InterruptedException, AWTException {
		Thread.sleep(5000);

		if (!proceedWithUpload) {
			System.out.println("Skipping upload step because the statement was fetched automatically.");
			return;
		}

		else {

			Thread.sleep(5000);

			driver.findElement(By.xpath("(//label[contains(@class,'btn_upload')])[1]")).click();
			Thread.sleep(2000);
			StringSelection s1 = new StringSelection(
					"C:\\Users\\Venkateshwaran\\Desktop\\Ekyc\\Bank_Proof\\Bank_Proof_MT3_Corrupted");
			Toolkit.getDefaultToolkit().getSystemClipboard().setContents(s1, null);

			Robot robot = new Robot();
			robot.keyPress(KeyEvent.VK_CONTROL);
			robot.keyPress(KeyEvent.VK_V);
			robot.keyRelease(KeyEvent.VK_V);
			robot.keyRelease(KeyEvent.VK_CONTROL);
			robot.keyPress(KeyEvent.VK_ENTER);
			robot.keyRelease(KeyEvent.VK_ENTER);

			Thread.sleep(2000);

			StringSelection s2 = new StringSelection("Corrupted_5MB.pdf");
			Toolkit.getDefaultToolkit().getSystemClipboard().setContents(s2, null);

			robot.keyPress(KeyEvent.VK_CONTROL);
			robot.keyPress(KeyEvent.VK_V);
			robot.keyRelease(KeyEvent.VK_V);
			robot.keyRelease(KeyEvent.VK_CONTROL);
			robot.keyPress(KeyEvent.VK_ENTER);
			robot.keyRelease(KeyEvent.VK_ENTER);
		}
	}

	@When("User uploads a corrupted PDF Bank proof less than 3MB")
	public void user_uploads_a_corrupted_pdf_bank_proof_less_than_3mb() throws InterruptedException, AWTException {

		Thread.sleep(5000);

		if (!proceedWithUpload) {
			System.out.println("Skipping upload step because the statement was fetched automatically.");
			return;
		}

		else {

			Thread.sleep(1000);

			driver.findElement(By.xpath("(//label[contains(@class,'btn_upload')])[1]")).click();
			Thread.sleep(2000);
			StringSelection s1 = new StringSelection(
					"C:\\Users\\Venkateshwaran\\Desktop\\Ekyc\\Bank_Proof\\Bank_Proof_LT3_Corrupted");
			Toolkit.getDefaultToolkit().getSystemClipboard().setContents(s1, null);
//
			Robot robot = new Robot();
			robot.keyPress(KeyEvent.VK_CONTROL);
			robot.keyPress(KeyEvent.VK_V);
			robot.keyRelease(KeyEvent.VK_V);
			robot.keyRelease(KeyEvent.VK_CONTROL);
			robot.keyPress(KeyEvent.VK_ENTER);
			robot.keyRelease(KeyEvent.VK_ENTER);

			Thread.sleep(2000);

			StringSelection s2 = new StringSelection("Crypted_File_2KB.pdf");
			Toolkit.getDefaultToolkit().getSystemClipboard().setContents(s2, null);

			robot.keyPress(KeyEvent.VK_CONTROL);
			robot.keyPress(KeyEvent.VK_V);
			robot.keyRelease(KeyEvent.VK_V);
			robot.keyRelease(KeyEvent.VK_CONTROL);
			robot.keyPress(KeyEvent.VK_ENTER);
			robot.keyRelease(KeyEvent.VK_ENTER);
		}

	}

	@When("User uploads a Bank proof less than 3MB in PDF format")
	public void user_uploads_a_bank_proof_less_than_3mb_in_pdf_format() throws InterruptedException, AWTException {

		if (!proceedWithUpload) {
			System.out.println("Skipping upload step because the statement was fetched automatically.");
			return;
		}

		else {

			Thread.sleep(5000);

			driver.findElement(By.xpath("(//label[contains(@class,'btn_upload')])[1]")).click();
			Thread.sleep(2000);
			StringSelection s1 = new StringSelection(
					"C:\\Users\\Venkateshwaran\\Desktop\\Ekyc\\Bank_Proof\\Bank_Proof_LT3_PDF");
			Toolkit.getDefaultToolkit().getSystemClipboard().setContents(s1, null);

			Robot robot = new Robot();
			robot.keyPress(KeyEvent.VK_CONTROL);
			robot.keyPress(KeyEvent.VK_V);
			robot.keyRelease(KeyEvent.VK_V);
			robot.keyRelease(KeyEvent.VK_CONTROL);
			robot.keyPress(KeyEvent.VK_ENTER);
			robot.keyRelease(KeyEvent.VK_ENTER);

			Thread.sleep(2000);

			StringSelection s2 = new StringSelection("Bank_Pass_Book_Entries_Positive.pdf");
			Toolkit.getDefaultToolkit().getSystemClipboard().setContents(s2, null);

			robot.keyPress(KeyEvent.VK_CONTROL);
			robot.keyPress(KeyEvent.VK_V);
			robot.keyRelease(KeyEvent.VK_V);
			robot.keyRelease(KeyEvent.VK_CONTROL);
			robot.keyPress(KeyEvent.VK_ENTER);
			robot.keyRelease(KeyEvent.VK_ENTER);

			Thread.sleep(2000);
		}
	}

	@Then("Verify popup for size limit Bank Proof")
	public void verify_popup_for_size_limit_bank_proof() throws InterruptedException {

		if (!proceedWithUpload) {
			System.out.println("Skipping upload step because the statement was fetched automatically.");
			return;
		}

		else {

			Thread.sleep(2000);

			WebElement element = driver.findElement(By.xpath("//p[text()='your file is over 3 MB']"));
			String text = element.getText();
			System.out.println(text);

			if (text.contains("3")) {
				System.out.println(text + "Popup Shown");

				driver.findElement(By.xpath("//ancestor::div[@id='popmodel']//descendant::a[text()='Okay']")).click();
			} else {
				System.out.println("Popup Not Shown");
			}
		}
	}

	@Then("Accept the file Bank Proof")
	public void accept_the_file_bank_proof() throws InterruptedException {

		if (!proceedWithUpload) {
			System.out.println("Skipping upload step because the statement was fetched automatically.");
			return;
		}

		else {
			Thread.sleep(2000);

			driver.findElement(By.xpath("//input[@id='input-password']")).sendKeys("Testing");

			Thread.sleep(2000);

			driver.findElement(By.xpath("//button[text()='PROCEED']")).click();

			driver.findElement(By.xpath("//div[@class='rmvebtn']//descendant::input[@value='x']")).click();
			Thread.sleep(1000);
		}
	}

	@Then("User clicks {string} and verifies the content")
	public void user_clicks_and_verifies_the_content(String string) throws InterruptedException {
		Thread.sleep(1000);

		System.out.println("syso");

	}

	@When("User uploads a PAN card more than 3MB in PDF format")
	public void user_uploads_a_pan_card_more_than_3mb_in_pdf_format() throws InterruptedException, AWTException {

		Thread.sleep(5000);

		driver.findElement(By.xpath("//label[contains(@class,'btn_upload secongbtn_upload')]")).click();
		Thread.sleep(2000);
		StringSelection s1 = new StringSelection(
				"C:\\Users\\Venkateshwaran\\Desktop\\Ekyc\\Pan_proof\\Pan_Proof_M3MPDF");
		Toolkit.getDefaultToolkit().getSystemClipboard().setContents(s1, null);

		Robot robot = new Robot();
		robot.keyPress(KeyEvent.VK_CONTROL);
		robot.keyPress(KeyEvent.VK_V);
		robot.keyRelease(KeyEvent.VK_V);
		robot.keyRelease(KeyEvent.VK_CONTROL);
		robot.keyPress(KeyEvent.VK_ENTER);
		robot.keyRelease(KeyEvent.VK_ENTER);

		Thread.sleep(2000);

		StringSelection s2 = new StringSelection("Pan_Negative.pdf");
		Toolkit.getDefaultToolkit().getSystemClipboard().setContents(s2, null);

		robot.keyPress(KeyEvent.VK_CONTROL);
		robot.keyPress(KeyEvent.VK_V);
		robot.keyRelease(KeyEvent.VK_V);
		robot.keyRelease(KeyEvent.VK_CONTROL);
		robot.keyPress(KeyEvent.VK_ENTER);
		robot.keyRelease(KeyEvent.VK_ENTER);

		Thread.sleep(2000);

//		Thread.sleep(2000);
	}

	@Then("Verify popup for size limit")
	public void verify_popup_for_size_limit() throws InterruptedException {

		Thread.sleep(2000);

		WebElement element = driver.findElement(By.xpath("//p[text()='your file is over 3 MB']"));
		String text = element.getText();
		System.out.println(text);

		if (text.contains("3")) {
			System.out.println(text + "Popup Shown");

			driver.findElement(By.xpath("//ancestor::div[@id='popmodel']//descendant::a[text()='Okay']")).click();
		} else {
			System.out.println("Popup Not Shown");
		}
	}

	@When("User uploads a PAN card more than 3MB in image format")
	public void user_uploads_a_pan_card_more_than_3mb_in_image_format() throws InterruptedException, AWTException {
		Thread.sleep(5000);

		driver.findElement(By.xpath("//label[contains(@class,'btn_upload secongbtn_upload')]")).click();
		Thread.sleep(2000);
		StringSelection s1 = new StringSelection(
				"C:\\Users\\Venkateshwaran\\Desktop\\Ekyc\\Pan_proof\\Pan_Proof_M3MImage");
		Toolkit.getDefaultToolkit().getSystemClipboard().setContents(s1, null);

		Robot robot = new Robot();
		robot.keyPress(KeyEvent.VK_CONTROL);
		robot.keyPress(KeyEvent.VK_V);
		robot.keyRelease(KeyEvent.VK_V);
		robot.keyRelease(KeyEvent.VK_CONTROL);
		robot.keyPress(KeyEvent.VK_ENTER);
		robot.keyRelease(KeyEvent.VK_ENTER);

		Thread.sleep(2000);

		StringSelection s2 = new StringSelection("Pan_Image_Negative.jpg");
		Toolkit.getDefaultToolkit().getSystemClipboard().setContents(s2, null);

		robot.keyPress(KeyEvent.VK_CONTROL);
		robot.keyPress(KeyEvent.VK_V);
		robot.keyRelease(KeyEvent.VK_V);
		robot.keyRelease(KeyEvent.VK_CONTROL);
		robot.keyPress(KeyEvent.VK_ENTER);
		robot.keyRelease(KeyEvent.VK_ENTER);

		Thread.sleep(2000);

		driver.findElement(By.xpath("//button[text()='Use Orginal']")).click();

		Thread.sleep(2000);

		driver.findElement(By.xpath("//div[@class='document_upload']//descendant::span[text()='x']")).click();
	}

	@When("User uploads a protected PDF PAN card more than 3MB")
	public void user_uploads_a_protected_pdf_pan_card_more_than_3mb() throws InterruptedException, AWTException {

		Thread.sleep(5000);

		driver.findElement(By.xpath("//label[contains(@class,'btn_upload secongbtn_upload')]")).click();
		Thread.sleep(2000);
		StringSelection s1 = new StringSelection(
				"C:\\Users\\Venkateshwaran\\Desktop\\Ekyc\\Pan_proof\\Pan_proof_M3M_ProtectedPDF");
		Toolkit.getDefaultToolkit().getSystemClipboard().setContents(s1, null);

		Robot robot = new Robot();
		robot.keyPress(KeyEvent.VK_CONTROL);
		robot.keyPress(KeyEvent.VK_V);
		robot.keyRelease(KeyEvent.VK_V);
		robot.keyRelease(KeyEvent.VK_CONTROL);
		robot.keyPress(KeyEvent.VK_ENTER);
		robot.keyRelease(KeyEvent.VK_ENTER);

		Thread.sleep(2000);

		StringSelection s2 = new StringSelection("Pan_Positive_protected_5MB.pdf");
		Toolkit.getDefaultToolkit().getSystemClipboard().setContents(s2, null);

		robot.keyPress(KeyEvent.VK_CONTROL);
		robot.keyPress(KeyEvent.VK_V);
		robot.keyRelease(KeyEvent.VK_V);
		robot.keyRelease(KeyEvent.VK_CONTROL);
		robot.keyPress(KeyEvent.VK_ENTER);
		robot.keyRelease(KeyEvent.VK_ENTER);

		Thread.sleep(2000);
	}

	@When("User uploads a protected PDF PAN card less than 3MB")
	public void user_uploads_a_protected_pdf_pan_card_less_than_3mb() throws InterruptedException, AWTException {

		Thread.sleep(5000);

		driver.findElement(By.xpath("//label[contains(@class,'btn_upload secongbtn_upload')]")).click();
		Thread.sleep(2000);
		StringSelection s1 = new StringSelection(
				"C:\\Users\\Venkateshwaran\\Desktop\\Ekyc\\Pan_proof\\Pan_proof_L3M_ProtectedPDF");
		Toolkit.getDefaultToolkit().getSystemClipboard().setContents(s1, null);

		Robot robot = new Robot();
		robot.keyPress(KeyEvent.VK_CONTROL);
		robot.keyPress(KeyEvent.VK_V);
		robot.keyRelease(KeyEvent.VK_V);
		robot.keyRelease(KeyEvent.VK_CONTROL);
		robot.keyPress(KeyEvent.VK_ENTER);
		robot.keyRelease(KeyEvent.VK_ENTER);

		Thread.sleep(2000);

		StringSelection s2 = new StringSelection("Pan_Positive_protected_2kb.pdf");
		Toolkit.getDefaultToolkit().getSystemClipboard().setContents(s2, null);

		robot.keyPress(KeyEvent.VK_CONTROL);
		robot.keyPress(KeyEvent.VK_V);
		robot.keyRelease(KeyEvent.VK_V);
		robot.keyRelease(KeyEvent.VK_CONTROL);
		robot.keyPress(KeyEvent.VK_ENTER);
		robot.keyRelease(KeyEvent.VK_ENTER);
	}

	@Then("Accept the file")
	public void accept_the_file() throws InterruptedException {
		Thread.sleep(2000);

		driver.findElement(By.xpath("//input[@id='input-password']")).sendKeys("Testing");

		Thread.sleep(2000);

		driver.findElement(By.xpath("//button[text()='PROCEED']")).click();

	}

	@When("User uploads a corrupted PDF PAN card more than 3MB")
	public void user_uploads_a_corrupted_pdf_pan_card_more_than_3mb() throws InterruptedException, AWTException {
		Thread.sleep(5000);

		driver.findElement(By.xpath("//div[@class='document_upload']//descendant::span[text()='x']")).click();

		Thread.sleep(5000);

		driver.findElement(By.xpath("//label[contains(@class,'btn_upload secongbtn_upload')]")).click();
		Thread.sleep(2000);
		StringSelection s1 = new StringSelection(
				"C:\\Users\\Venkateshwaran\\Desktop\\Ekyc\\Pan_proof\\Pan_proof_M3M_CorruptedPDF");
		Toolkit.getDefaultToolkit().getSystemClipboard().setContents(s1, null);

		Robot robot = new Robot();
		robot.keyPress(KeyEvent.VK_CONTROL);
		robot.keyPress(KeyEvent.VK_V);
		robot.keyRelease(KeyEvent.VK_V);
		robot.keyRelease(KeyEvent.VK_CONTROL);
		robot.keyPress(KeyEvent.VK_ENTER);
		robot.keyRelease(KeyEvent.VK_ENTER);

		Thread.sleep(2000);

		StringSelection s2 = new StringSelection("Corrupted_5MB.pdf");
		Toolkit.getDefaultToolkit().getSystemClipboard().setContents(s2, null);

		robot.keyPress(KeyEvent.VK_CONTROL);
		robot.keyPress(KeyEvent.VK_V);
		robot.keyRelease(KeyEvent.VK_V);
		robot.keyRelease(KeyEvent.VK_CONTROL);
		robot.keyPress(KeyEvent.VK_ENTER);
		robot.keyRelease(KeyEvent.VK_ENTER);
	}

	@Then("Verify popup for corruption")
	public void verify_popup_for_corruption() {

	}

	@When("User uploads a corrupted PDF PAN card less than 3MB")
	public void user_uploads_a_corrupted_pdf_pan_card_less_than_3mb() throws InterruptedException, AWTException {
		Thread.sleep(5000);

		driver.findElement(By.xpath("//label[contains(@class,'btn_upload secongbtn_upload')]")).click();
		Thread.sleep(2000);
		StringSelection s1 = new StringSelection(
				"C:\\Users\\Venkateshwaran\\Desktop\\Ekyc\\Pan_proof\\Pan_proof_L3M_CorruptedPDF");
		Toolkit.getDefaultToolkit().getSystemClipboard().setContents(s1, null);
//
		Robot robot = new Robot();
		robot.keyPress(KeyEvent.VK_CONTROL);
		robot.keyPress(KeyEvent.VK_V);
		robot.keyRelease(KeyEvent.VK_V);
		robot.keyRelease(KeyEvent.VK_CONTROL);
		robot.keyPress(KeyEvent.VK_ENTER);
		robot.keyRelease(KeyEvent.VK_ENTER);

		Thread.sleep(2000);

		StringSelection s2 = new StringSelection("Corrupted_File_2KB.pdf");
		Toolkit.getDefaultToolkit().getSystemClipboard().setContents(s2, null);

		robot.keyPress(KeyEvent.VK_CONTROL);
		robot.keyPress(KeyEvent.VK_V);
		robot.keyRelease(KeyEvent.VK_V);
		robot.keyRelease(KeyEvent.VK_CONTROL);
		robot.keyPress(KeyEvent.VK_ENTER);
		robot.keyRelease(KeyEvent.VK_ENTER);

	}

	@Then("Verify message {string}")
	public void verify_message(String string) throws InterruptedException {

		Thread.sleep(2000);

		WebElement element = driver.findElement(By.xpath("//div[text()='Your Proof was corrupted']"));
		String text = element.getText();
		System.out.println(text);
		if (string.contains(text)) {
			System.out.println("Verified File is Corrupted");
			Thread.sleep(1000);

			driver.findElement(By.xpath("//button[text()='OK']")).click();
		} else {
			System.out.println("Verified File is Not Corrupted");
		}
	}

	@When("User uploads a PAN card less than 3MB in PDF format")
	public void user_uploads_a_pan_card_less_than_3mb_in_pdf_format() throws AWTException, InterruptedException {

		Thread.sleep(5000);

		driver.findElement(By.xpath("//label[contains(@class,'btn_upload secongbtn_upload')]")).click();
		Thread.sleep(2000);
		StringSelection s1 = new StringSelection(
				"C:\\Users\\Venkateshwaran\\Desktop\\Ekyc\\Pan_proof\\Pan_proof_L3MPDF");
		Toolkit.getDefaultToolkit().getSystemClipboard().setContents(s1, null);

		Robot robot = new Robot();
		robot.keyPress(KeyEvent.VK_CONTROL);
		robot.keyPress(KeyEvent.VK_V);
		robot.keyRelease(KeyEvent.VK_V);
		robot.keyRelease(KeyEvent.VK_CONTROL);
		robot.keyPress(KeyEvent.VK_ENTER);
		robot.keyRelease(KeyEvent.VK_ENTER);

		Thread.sleep(2000);

		StringSelection s2 = new StringSelection("Pan_Positive.pdf");
		Toolkit.getDefaultToolkit().getSystemClipboard().setContents(s2, null);

		robot.keyPress(KeyEvent.VK_CONTROL);
		robot.keyPress(KeyEvent.VK_V);
		robot.keyRelease(KeyEvent.VK_V);
		robot.keyRelease(KeyEvent.VK_CONTROL);
		robot.keyPress(KeyEvent.VK_ENTER);
		robot.keyRelease(KeyEvent.VK_ENTER);

		Thread.sleep(2000);

		// driver.findElement(By.xpath("//button[text()='Use Orginal']")).click();

	}

	@When("User uploads a signature image more than 3MB")
	public void user_uploads_a_signature_image_more_than_3mb() throws InterruptedException, AWTException {

		Robot robot = new Robot();
		Thread.sleep(2000);

		robot.keyPress(KeyEvent.VK_DOWN);
		robot.keyRelease(KeyEvent.VK_DOWN);

		robot.keyPress(KeyEvent.VK_DOWN);
		robot.keyRelease(KeyEvent.VK_DOWN);

		robot.keyPress(KeyEvent.VK_DOWN);
		robot.keyRelease(KeyEvent.VK_DOWN);
		Thread.sleep(2000);

		robot.keyPress(KeyEvent.VK_DOWN);
		robot.keyRelease(KeyEvent.VK_DOWN);

		robot.keyPress(KeyEvent.VK_DOWN);
		robot.keyRelease(KeyEvent.VK_DOWN);

		robot.keyPress(KeyEvent.VK_DOWN);
		robot.keyRelease(KeyEvent.VK_DOWN);
		Thread.sleep(2000);

		robot.keyPress(KeyEvent.VK_DOWN);
		robot.keyRelease(KeyEvent.VK_DOWN);

		robot.keyPress(KeyEvent.VK_DOWN);
		robot.keyRelease(KeyEvent.VK_DOWN);

		Thread.sleep(1000);

		driver.findElement(By.xpath("//input[@id='sig-dataUrl']//parent::div")).click();
		Thread.sleep(1000);

		driver.findElement(By.xpath("//button[@id='upload_sign']")).click();
		Thread.sleep(1000);

		driver.findElement(By.xpath("//label[@id='drawimagerestcl']")).click();
		Thread.sleep(2000);

		StringSelection s1 = new StringSelection("C:\\Users\\Venkateshwaran\\Desktop\\Ekyc\\Signature_Proof\\ImageM3M");
		Toolkit.getDefaultToolkit().getSystemClipboard().setContents(s1, null);

		robot.keyPress(KeyEvent.VK_CONTROL);
		robot.keyPress(KeyEvent.VK_V);
		robot.keyRelease(KeyEvent.VK_V);
		robot.keyRelease(KeyEvent.VK_CONTROL);
		robot.keyPress(KeyEvent.VK_ENTER);
		robot.keyRelease(KeyEvent.VK_ENTER);

		Thread.sleep(2000);

		StringSelection s2 = new StringSelection("Signature_Negative_Image.jpg");
		Toolkit.getDefaultToolkit().getSystemClipboard().setContents(s2, null);

		robot.keyPress(KeyEvent.VK_CONTROL);
		robot.keyPress(KeyEvent.VK_V);
		robot.keyRelease(KeyEvent.VK_V);
		robot.keyRelease(KeyEvent.VK_CONTROL);
		robot.keyPress(KeyEvent.VK_ENTER);
		robot.keyRelease(KeyEvent.VK_ENTER);

		Thread.sleep(2000);

		driver.findElement(By.xpath("//button[text()='Use Orginal']")).click();

		Thread.sleep(2000);

		driver.findElement(By.xpath("(//span[@id='removeImage2'])[1]")).click();

	}

	@When("User uploads a signature image less than 3MB")
	public void user_uploads_a_signature_image_less_than_3mb() throws InterruptedException, AWTException {
		Robot robot = new Robot();
		Thread.sleep(2000);

		robot.keyPress(KeyEvent.VK_DOWN);
		robot.keyRelease(KeyEvent.VK_DOWN);

		robot.keyPress(KeyEvent.VK_DOWN);
		robot.keyRelease(KeyEvent.VK_DOWN);

		robot.keyPress(KeyEvent.VK_DOWN);
		robot.keyRelease(KeyEvent.VK_DOWN);
		Thread.sleep(2000);

		robot.keyPress(KeyEvent.VK_DOWN);
		robot.keyRelease(KeyEvent.VK_DOWN);

		robot.keyPress(KeyEvent.VK_DOWN);
		robot.keyRelease(KeyEvent.VK_DOWN);

		robot.keyPress(KeyEvent.VK_DOWN);
		robot.keyRelease(KeyEvent.VK_DOWN);
		Thread.sleep(2000);

		robot.keyPress(KeyEvent.VK_DOWN);
		robot.keyRelease(KeyEvent.VK_DOWN);

		robot.keyPress(KeyEvent.VK_DOWN);
		robot.keyRelease(KeyEvent.VK_DOWN);

		Thread.sleep(1000);

		driver.findElement(By.xpath("//input[@id='sig-dataUrl']//parent::div")).click();
		Thread.sleep(1000);

		driver.findElement(By.xpath("//button[@id='upload_sign']")).click();
		Thread.sleep(1000);

		driver.findElement(By.xpath("//label[@id='drawimagerestcl']")).click();
		Thread.sleep(2000);

		StringSelection s1 = new StringSelection("C:\\Users\\Venkateshwaran\\Desktop\\Ekyc\\Signature_Proof\\ImageL3M");
		Toolkit.getDefaultToolkit().getSystemClipboard().setContents(s1, null);

		robot.keyPress(KeyEvent.VK_CONTROL);
		robot.keyPress(KeyEvent.VK_V);
		robot.keyRelease(KeyEvent.VK_V);
		robot.keyRelease(KeyEvent.VK_CONTROL);
		robot.keyPress(KeyEvent.VK_ENTER);
		robot.keyRelease(KeyEvent.VK_ENTER);

		Thread.sleep(2000);

		StringSelection s2 = new StringSelection("Signature_Positive_Image.jpg");
		Toolkit.getDefaultToolkit().getSystemClipboard().setContents(s2, null);

		robot.keyPress(KeyEvent.VK_CONTROL);
		robot.keyPress(KeyEvent.VK_V);
		robot.keyRelease(KeyEvent.VK_V);
		robot.keyRelease(KeyEvent.VK_CONTROL);
		robot.keyPress(KeyEvent.VK_ENTER);
		robot.keyRelease(KeyEvent.VK_ENTER);

		Thread.sleep(2000);

		driver.findElement(By.xpath("//button[text()='Use Orginal']")).click();

		Thread.sleep(2000);

		driver.findElement(By.xpath("(//span[@id='removeImage2'])[1]")).click();

	}

	@When("User draws a signature and submits it")
	public void user_draws_a_signature_and_submits_it() throws InterruptedException, AWTException {

		driver.findElement(By.xpath("//input[@id='sig-dataUrl']//parent::div")).click();
		Thread.sleep(1000);

		WebElement canvas = driver.findElement(By.xpath("//canvas[@id='sigCanvas']"));
		Thread.sleep(1000);

		// Get canvas location and size
		int canvasX = canvas.getLocation().getX();
		int canvasY = canvas.getLocation().getY();
		int canvasWidth = canvas.getSize().getWidth();
		int canvasHeight = canvas.getSize().getHeight();

		// Adjust for browser window position and canvas offset
		int browserOffsetX = 10; // Adjust based on browser's left padding
		int browserOffsetY = 100; // Adjust based on browser's top padding

		int startX = canvasX + browserOffsetX + canvasWidth / 4; // Starting point on the canvas
		int startY = canvasY + browserOffsetY + canvasHeight / 4;

		Robot robot = new Robot();

		for (int i = 0; i < 500; i++) {

			// Add the first pull stop (dot)
			int dotX1 = startX + 2; // Adjust position for the first dot
			int dotY1 = startY + 20; // Slightly below the signature
			robot.mouseMove(dotX1, dotY1);
			robot.mousePress(InputEvent.BUTTON1_DOWN_MASK);
			Thread.sleep(50); // Hold for a small dot
			robot.mouseRelease(InputEvent.BUTTON1_DOWN_MASK);

			// Add the second pull stop (dot)
			int dotX2 = dotX1 + 30; // Space between the two dots
			int dotY2 = dotY1;
			robot.mouseMove(dotX2, dotY2);
			robot.mousePress(InputEvent.BUTTON1_DOWN_MASK);
			robot.mouseRelease(InputEvent.BUTTON1_DOWN_MASK);
		}

		driver.findElement(By.xpath("//button[text()='Submit Signature']")).click();

////////////////////////////////////////////////////////////////////////////////////////            

		// Wait to observe the result

	}

	@Then("Verify successful submission")
	public void verify_successful_submission() throws InterruptedException {

	}

	@Then("User clicks {string} and verifies the bank statement from the Account Aggregator")
	public void user_clicks_and_verifies_the_bank_statement_from_the_account_aggregator(String string) {

	}

	@When("Last three months' statement is fetched for Financial Statements")
	public void last_three_months_statement_is_fetched_for_financial_statements()
			throws InterruptedException, AWTException {

		Robot robot = new Robot();

		for (int i = 0; i < 100; i++) {
			robot.keyPress(KeyEvent.VK_DOWN);
			robot.keyPress(KeyEvent.VK_DOWN);
		}

		Thread.sleep(5000);

		WebElement element2 = driver.findElement(By.xpath("//span[@id='select2-finproof-container']"));
		String text = element2.getText();
		System.out.println("Fetched text: " + text);

		if (text.contains("6 Month Bank Statement ( Jul2024 - Jan2025 )")) {
			System.out.println("6 months Statement Not Fetched: " + text);
			driver.findElement(By.xpath("(//button[text()='View'])[2]")).click();
			driver.findElement(By.xpath("(//button[@class='close-button'])[1]")).click();
			Thread.sleep(1000);

			proceedWithUploadFS = false; // Do not proceed with upload steps
		} else {
			WebElement element = driver.findElement(By.xpath("(//span[@class='form-error'])[1]"));
			String text2 = element.getText();
			System.out.println("6 months Statement Not Fetched: " + text2);

			proceedWithUploadFS = true; // Proceed with upload steps
		}

	}

	@Then("User clicks {string} and verifies the Financial Statements from the Account Aggregator")
	public void user_clicks_and_verifies_the_financial_statements_from_the_account_aggregator(String string)
			throws InterruptedException {

	}

	@Then("User Click Financial Statements, Select {string} and Click upload")
	public void user_click_financial_statements_select_and_click_upload(String string)
			throws InterruptedException, AWTException {
		if (!proceedWithUploadFS) {
			System.out.println("Skipping upload step because the statement was fetched automatically.");
			return;
		}

		else {
			driver.findElement(
					By.xpath("//div[@class='select_field  ']//descendant::span[@class='select2-selection__arrow']"))
					.click();
			Thread.sleep(1000);

			driver.findElement(By.xpath("//li[text()='" + string + "']")).click();
		}
	}

	@When("User uploads a Financial Statements more than 3MB in PDF format")
	public void user_uploads_a_financial_statements_more_than_3mb_in_pdf_format()
			throws InterruptedException, AWTException {
		if (!proceedWithUploadFS) {
			System.out.println("Skipping upload step because the statement was fetched automatically.");
			return;
		}

		else {
			Thread.sleep(5000);

			driver.findElement(By.xpath("(//label[contains(@class,'btn_upload')])[3]")).click();
			Thread.sleep(2000);
			StringSelection s1 = new StringSelection(
					"C:\\Users\\Venkateshwaran\\Desktop\\Ekyc\\Bank_Proof\\Bank_Proof_MT3PDF");
			Toolkit.getDefaultToolkit().getSystemClipboard().setContents(s1, null);

			Robot robot = new Robot();
			robot.keyPress(KeyEvent.VK_CONTROL);
			robot.keyPress(KeyEvent.VK_V);
			robot.keyRelease(KeyEvent.VK_V);
			robot.keyRelease(KeyEvent.VK_CONTROL);
			robot.keyPress(KeyEvent.VK_ENTER);
			robot.keyRelease(KeyEvent.VK_ENTER);

			Thread.sleep(2000);

			StringSelection s2 = new StringSelection("Bank_Pass_Book_Entries_Negative.pdf");
			Toolkit.getDefaultToolkit().getSystemClipboard().setContents(s2, null);

			robot.keyPress(KeyEvent.VK_CONTROL);
			robot.keyPress(KeyEvent.VK_V);
			robot.keyRelease(KeyEvent.VK_V);
			robot.keyRelease(KeyEvent.VK_CONTROL);
			robot.keyPress(KeyEvent.VK_ENTER);
			robot.keyRelease(KeyEvent.VK_ENTER);

			Thread.sleep(2000);
		}

	}

	@When("User uploads a Financial Statements more than 3MB in image format")
	public void user_uploads_a_financial_statements_more_than_3mb_in_image_format()
			throws InterruptedException, AWTException {

		if (!proceedWithUploadFS) {
			System.out.println("Skipping upload step because the statement was fetched automatically.");
			return;
		}

		else {

			Thread.sleep(5000);

			driver.findElement(By.xpath("(//label[contains(@class,'btn_upload')])[3]")).click();
			Thread.sleep(2000);
			StringSelection s1 = new StringSelection(
					"C:\\Users\\Venkateshwaran\\Desktop\\Ekyc\\Bank_Proof\\Bank_Proof_MT3Image");
			Toolkit.getDefaultToolkit().getSystemClipboard().setContents(s1, null);

			Robot robot = new Robot();
			robot.keyPress(KeyEvent.VK_CONTROL);
			robot.keyPress(KeyEvent.VK_V);
			robot.keyRelease(KeyEvent.VK_V);
			robot.keyRelease(KeyEvent.VK_CONTROL);
			robot.keyPress(KeyEvent.VK_ENTER);
			robot.keyRelease(KeyEvent.VK_ENTER);

			Thread.sleep(2000);

			StringSelection s2 = new StringSelection("Signature_Negative_Image.jpg");
			Toolkit.getDefaultToolkit().getSystemClipboard().setContents(s2, null);

			robot.keyPress(KeyEvent.VK_CONTROL);
			robot.keyPress(KeyEvent.VK_V);
			robot.keyRelease(KeyEvent.VK_V);
			Thread.sleep(2000);

			robot.keyRelease(KeyEvent.VK_CONTROL);
			robot.keyPress(KeyEvent.VK_ENTER);
			robot.keyRelease(KeyEvent.VK_ENTER);

			Thread.sleep(2000);

			driver.findElement(By.xpath("//button[text()='Use Orginal']")).click();

			Thread.sleep(2000);

			driver.findElement(By.xpath("//div[@class='rmvebtn']//descendant::span[@id='removeImage5']")).click();
		}
	}

	@When("User uploads a protected PDF Financial Statements more than 3MB")
	public void user_uploads_a_protected_pdf_financial_statements_more_than_3mb()
			throws InterruptedException, AWTException {
		if (!proceedWithUploadFS) {
			System.out.println("Skipping upload step because the statement was fetched automatically.");
			return;
		}

		else {

			Thread.sleep(5000);

			driver.findElement(By.xpath("(//label[contains(@class,'btn_upload')])[3]")).click();
			Thread.sleep(2000);
			StringSelection s1 = new StringSelection(
					"C:\\Users\\Venkateshwaran\\Desktop\\Ekyc\\Bank_Proof\\Bank_Proof_MT3_Protected");
			Toolkit.getDefaultToolkit().getSystemClipboard().setContents(s1, null);

			Robot robot = new Robot();
			robot.keyPress(KeyEvent.VK_CONTROL);
			robot.keyPress(KeyEvent.VK_V);
			robot.keyRelease(KeyEvent.VK_V);
			robot.keyRelease(KeyEvent.VK_CONTROL);
			robot.keyPress(KeyEvent.VK_ENTER);
			robot.keyRelease(KeyEvent.VK_ENTER);

			Thread.sleep(2000);

			StringSelection s2 = new StringSelection("Bank_Proof_protected_5MB.pdf");
			Toolkit.getDefaultToolkit().getSystemClipboard().setContents(s2, null);

			robot.keyPress(KeyEvent.VK_CONTROL);
			robot.keyPress(KeyEvent.VK_V);
			robot.keyRelease(KeyEvent.VK_V);
			robot.keyRelease(KeyEvent.VK_CONTROL);
			Thread.sleep(2000);

			robot.keyPress(KeyEvent.VK_ENTER);
			robot.keyRelease(KeyEvent.VK_ENTER);

			Thread.sleep(2000);
		}
	}

	@Then("Verify popup for size limit Financial Statements")
	public void verify_popup_for_size_limit_financial_statements() throws InterruptedException, AWTException {
		if (!proceedWithUploadFS) {
			System.out.println("Skipping upload step because the statement was fetched automatically.");
			return;
		}

		else {

			Thread.sleep(5000);

			driver.findElement(By.xpath("(//label[contains(@class,'btn_upload')])[3]")).click();
			Thread.sleep(2000);
			StringSelection s1 = new StringSelection(
					"C:\\Users\\Venkateshwaran\\Desktop\\Ekyc\\Bank_Proof\\Bank_Proof_LT3_Protected");
			Toolkit.getDefaultToolkit().getSystemClipboard().setContents(s1, null);

			Robot robot = new Robot();
			robot.keyPress(KeyEvent.VK_CONTROL);
			robot.keyPress(KeyEvent.VK_V);
			robot.keyRelease(KeyEvent.VK_V);
			robot.keyRelease(KeyEvent.VK_CONTROL);
			robot.keyPress(KeyEvent.VK_ENTER);
			robot.keyRelease(KeyEvent.VK_ENTER);

			Thread.sleep(2000);

			StringSelection s2 = new StringSelection("Bank_proof_protected_2kb.pdf");
			Toolkit.getDefaultToolkit().getSystemClipboard().setContents(s2, null);

			robot.keyPress(KeyEvent.VK_CONTROL);
			robot.keyPress(KeyEvent.VK_V);
			robot.keyRelease(KeyEvent.VK_V);
			robot.keyRelease(KeyEvent.VK_CONTROL);
			Thread.sleep(2000);

			robot.keyPress(KeyEvent.VK_ENTER);
			robot.keyRelease(KeyEvent.VK_ENTER);
		}
	}

	@When("User uploads a protected PDF Financial Statements less than 3MB")
	public void user_uploads_a_protected_pdf_financial_statements_less_than_3mb()
			throws InterruptedException, AWTException {

		if (!proceedWithUploadFS) {
			System.out.println("Skipping upload step because the statement was fetched automatically.");
			return;
		}

		else {

			Thread.sleep(5000);

			driver.findElement(By.xpath("(//label[contains(@class,'btn_upload')])[3]")).click();
			Thread.sleep(2000);
			StringSelection s1 = new StringSelection(
					"C:\\Users\\Venkateshwaran\\Desktop\\Ekyc\\Bank_Proof\\Bank_Proof_LT3_Protected");
			Toolkit.getDefaultToolkit().getSystemClipboard().setContents(s1, null);

			Robot robot = new Robot();
			robot.keyPress(KeyEvent.VK_CONTROL);
			robot.keyPress(KeyEvent.VK_V);
			robot.keyRelease(KeyEvent.VK_V);
			robot.keyRelease(KeyEvent.VK_CONTROL);
			robot.keyPress(KeyEvent.VK_ENTER);
			robot.keyRelease(KeyEvent.VK_ENTER);

			Thread.sleep(2000);

			StringSelection s2 = new StringSelection("Bank_proof_protected_2kb.pdf");
			Toolkit.getDefaultToolkit().getSystemClipboard().setContents(s2, null);

			robot.keyPress(KeyEvent.VK_CONTROL);
			robot.keyPress(KeyEvent.VK_V);
			robot.keyRelease(KeyEvent.VK_V);
			robot.keyRelease(KeyEvent.VK_CONTROL);

			Thread.sleep(2000);

			robot.keyPress(KeyEvent.VK_ENTER);
			robot.keyRelease(KeyEvent.VK_ENTER);
		}

	}

	@When("User uploads a corrupted PDF Financial Statements more than 3MB")
	public void user_uploads_a_corrupted_pdf_financial_statements_more_than_3mb()
			throws InterruptedException, AWTException {
		Thread.sleep(5000);

		if (!proceedWithUploadFS) {
			System.out.println("Skipping upload step because the statement was fetched automatically.");
			return;
		}

		else {

			Thread.sleep(5000);

			driver.findElement(By.xpath("(//label[contains(@class,'btn_upload')])[3]")).click();
			Thread.sleep(2000);
			StringSelection s1 = new StringSelection(
					"C:\\Users\\Venkateshwaran\\Desktop\\Ekyc\\Bank_Proof\\Bank_Proof_MT3_Corrupted");
			Toolkit.getDefaultToolkit().getSystemClipboard().setContents(s1, null);

			Robot robot = new Robot();
			robot.keyPress(KeyEvent.VK_CONTROL);
			robot.keyPress(KeyEvent.VK_V);
			robot.keyRelease(KeyEvent.VK_V);
			robot.keyRelease(KeyEvent.VK_CONTROL);
			robot.keyPress(KeyEvent.VK_ENTER);
			robot.keyRelease(KeyEvent.VK_ENTER);

			Thread.sleep(2000);

			StringSelection s2 = new StringSelection("Corrupted_5MB.pdf");
			Toolkit.getDefaultToolkit().getSystemClipboard().setContents(s2, null);

			robot.keyPress(KeyEvent.VK_CONTROL);
			robot.keyPress(KeyEvent.VK_V);
			robot.keyRelease(KeyEvent.VK_V);
			robot.keyRelease(KeyEvent.VK_CONTROL);
			Thread.sleep(2000);

			robot.keyPress(KeyEvent.VK_ENTER);
			robot.keyRelease(KeyEvent.VK_ENTER);
		}
	}

	@When("User uploads a corrupted PDF Financial Statements less than 3MB")
	public void user_uploads_a_corrupted_pdf_financial_statements_less_than_3mb()
			throws InterruptedException, AWTException {

		Thread.sleep(5000);

		if (!proceedWithUploadFS) {
			System.out.println("Skipping upload step because the statement was fetched automatically.");
			return;
		}

		else {

			Thread.sleep(1000);

			driver.findElement(By.xpath("(//label[contains(@class,'btn_upload')])[3]")).click();
			Thread.sleep(2000);
			StringSelection s1 = new StringSelection(
					"C:\\Users\\Venkateshwaran\\Desktop\\Ekyc\\Bank_Proof\\Bank_Proof_LT3_Corrupted");
			Toolkit.getDefaultToolkit().getSystemClipboard().setContents(s1, null);
//
			Robot robot = new Robot();
			robot.keyPress(KeyEvent.VK_CONTROL);
			robot.keyPress(KeyEvent.VK_V);
			robot.keyRelease(KeyEvent.VK_V);
			robot.keyRelease(KeyEvent.VK_CONTROL);
			robot.keyPress(KeyEvent.VK_ENTER);
			robot.keyRelease(KeyEvent.VK_ENTER);

			Thread.sleep(2000);

			StringSelection s2 = new StringSelection("Crypted_File_2KB.pdf");
			Toolkit.getDefaultToolkit().getSystemClipboard().setContents(s2, null);

			robot.keyPress(KeyEvent.VK_CONTROL);
			robot.keyPress(KeyEvent.VK_V);
			robot.keyRelease(KeyEvent.VK_V);
			robot.keyRelease(KeyEvent.VK_CONTROL);
			Thread.sleep(2000);

			robot.keyPress(KeyEvent.VK_ENTER);
			robot.keyRelease(KeyEvent.VK_ENTER);
		}
	}

	@Then("Verify message {string} for Financial Statements")
	public void verify_message_for_financial_statements(String string) throws InterruptedException {
		Thread.sleep(2000);

		WebElement element = driver.findElement(By.xpath("//div[text()='Your Proof was corrupted']"));
		String text = element.getText();
		System.out.println(text);
		if (string.contains(text)) {
			System.out.println("Verified File is Corrupted");
			Thread.sleep(1000);

			driver.findElement(By.xpath("//button[text()='OK']")).click();
		} else {
			System.out.println("Verified File is Not Corrupted");
		}
	}

	@When("User uploads a Financial Statements less than 3MB in PDF format")
	public void user_uploads_a_financial_statements_less_than_3mb_in_pdf_format()
			throws InterruptedException, AWTException {
		if (!proceedWithUploadFS) {
			System.out.println("Skipping upload step because the statement was fetched automatically.");
			return;
		}

		else {

			Thread.sleep(5000);

			driver.findElement(By.xpath("(//label[contains(@class,'btn_upload')])[3]")).click();
			Thread.sleep(2000);
			StringSelection s1 = new StringSelection(
					"C:\\Users\\Venkateshwaran\\Desktop\\Ekyc\\Bank_Proof\\Bank_Proof_LT3_PDF");
			Toolkit.getDefaultToolkit().getSystemClipboard().setContents(s1, null);

			Robot robot = new Robot();
			robot.keyPress(KeyEvent.VK_CONTROL);
			robot.keyPress(KeyEvent.VK_V);
			robot.keyRelease(KeyEvent.VK_V);
			robot.keyRelease(KeyEvent.VK_CONTROL);
			robot.keyPress(KeyEvent.VK_ENTER);
			robot.keyRelease(KeyEvent.VK_ENTER);

			Thread.sleep(2000);

			StringSelection s2 = new StringSelection("Bank_Pass_Book_Entries_Positive.pdf");
			Toolkit.getDefaultToolkit().getSystemClipboard().setContents(s2, null);

			robot.keyPress(KeyEvent.VK_CONTROL);
			robot.keyPress(KeyEvent.VK_V);
			robot.keyRelease(KeyEvent.VK_V);
			robot.keyRelease(KeyEvent.VK_CONTROL);

			Thread.sleep(2000);

			robot.keyPress(KeyEvent.VK_ENTER);
			robot.keyRelease(KeyEvent.VK_ENTER);

			Thread.sleep(2000);
		}

	}

	@Then("Verify popup for size limit Financial Proof")
	public void verify_popup_for_size_limit_financial_proof() throws InterruptedException {
		if (!proceedWithUploadFS) {
			System.out.println("Skipping upload step because the statement was fetched automatically.");
			return;
		}

		else {

			Thread.sleep(2000);

			WebElement element = driver.findElement(By.xpath("//div[@id='popmodel']//descendant::p"));
			String text = element.getText();
			System.out.println(text);

			if (text.contains("3")) {
				System.out.println(text + "Popup Shown");

				driver.findElement(By.xpath("//ancestor::div[@id='popmodel']//descendant::a[text()='Okay']")).click();
			} else {
				System.out.println("Popup Not Shown");
			}
		}

	}

	@Then("Accept the file Financial Proof")
	public void accept_the_file_financial_proof() throws InterruptedException {
		if (!proceedWithUploadFS) {
			System.out.println("Skipping upload step because the statement was fetched automatically.");
			return;
		}

		else {
			Thread.sleep(2000);

			driver.findElement(By.xpath("//input[@id='input-password']")).sendKeys("Testing");

			Thread.sleep(2000);

			driver.findElement(By.xpath("//button[text()='PROCEED']")).click();

			driver.findElement(By.xpath("//div[@class='rmvebtn']//descendant::span[@id='removeImage5']")).click();
			Thread.sleep(1000);
		}
	}

	@When("User enables {string}")
	public void user_enables(String string) {

		driver.findElement(By.xpath("(//label[@class='switch-paddle'])[1]")).click();

	}

	@Then("Verify the segment is always ticked")
	public void verify_the_segment_is_always_ticked() {

		List<WebElement> elements = driver.findElements(By.xpath("//div[@id='segments']//descendant::input"));
		int size2 = elements.size();
		System.out.println(size2);
		if (size2 == 3) {
			System.out.println("Verifed all segments is already ticked");
		} else {
			System.out.println("Verifed all segments is not ticked");

		}
		for (WebElement webElement : elements) {
			String text = webElement.getText();
			Dimension size = webElement.getSize();

			System.out.println(text);
			System.out.println(size);
		}

	}

	@When("User disables {string}")
	public void user_disables(String string) {

		driver.findElement(By.xpath("(//label[@class='switch-paddle'])[1]")).click();

	}

	@Then("Verify financial statement is disabled")
	public void verify_financial_statement_is_disabled() {
		driver.findElement(By.xpath("(//label[@class='switch-paddle'])[1]")).click();

	}

	@When("User selects {string}")
	public void user_selects(String string) throws AWTException, InterruptedException {
		Robot robot = new Robot();

		for (int i = 0; i < 100; i++) {
			robot.keyPress(KeyEvent.VK_DOWN);
			robot.keyPress(KeyEvent.VK_DOWN);
		}

		Thread.sleep(2000);
		driver.findElement(By.xpath("//label[text()='" + string + "']//preceding-sibling::input")).click();

	}

	@When("User deselects {string}")
	public void user_deselects(String string) throws InterruptedException {
		Thread.sleep(2000);

		driver.findElement(By.xpath("//label[text()='" + string + "']//preceding-sibling::input")).click();

	}

	@When("User deselects all three options and clicks {string}")
	public void user_deselects_all_three_options_and_clicks(String string) throws InterruptedException {
		Thread.sleep(1000);

		driver.findElement(By.xpath("(//button[@type='submit'])[1]")).click();
	}

	@When("User clicks Add Nominee Button")
	public void user_clicks_add_nominee_button() {

		driver.findElement(By.xpath("//button[text()='Add Nominee']")).click();

	}

	@Then("Verify functionality")
	public void verify_functionality() {
	}

	@When("User does not enter nominee details")
	public void user_does_not_enter_nominee_details() throws AWTException {

		Robot robot = new Robot();

		for (int i = 0; i < 100; i++) {
			robot.keyPress(KeyEvent.VK_DOWN);
			robot.keyPress(KeyEvent.VK_DOWN);
		}

		driver.findElement(By.xpath("(//button[@type='submit'])[1]")).click();

	}

	@Then("Verify all error popups")
	public void verify_all_error_popups() {
		JavascriptExecutor js = (JavascriptExecutor) driver;

		WebElement element = driver.findElement(By.xpath("//input[@name='nominee_name1']//following-sibling::span"));
		String text = element.getText();
		js.executeScript("arguments[0].style.backgroundColor = 'yellow'", element);

		System.err.println(text);

		WebElement element1 = driver.findElement(By.xpath("//input[@name='nominee_mobile1']//following-sibling::span"));
		String text1 = element1.getText();

		System.err.println(text1);
		js.executeScript("arguments[0].style.backgroundColor = 'yellow'", element1);

		WebElement element2 = driver
				.findElement(By.xpath("(//span[text()='Please enter Relation with Account holder'])[1]"));
		String text2 = element2.getText();

		System.out.println(text2);
		js.executeScript("arguments[0].style.backgroundColor = 'yellow'", element2);

		WebElement element3 = driver
				.findElement(By.xpath("(//input[@name='nominee_dob1']//following-sibling::span)[1]"));
		String text3 = element3.getText();

		System.out.println(text3);
		js.executeScript("arguments[0].style.backgroundColor = 'yellow'", element3);

		WebElement element4 = driver
				.findElement(By.xpath("(//input[@name='nominee_email1']//following-sibling::span)[1]"));
		String text4 = element4.getText();

		System.out.println(text4);
		js.executeScript("arguments[0].style.backgroundColor = 'yellow'", element4);
	}

	@Then("Verify popup message for {string} icon")
	public void verify_popup_message_for_icon(String string) throws AWTException, InterruptedException {

		Robot robot = new Robot();

		for (int i = 0; i < 100; i++) {
			robot.keyPress(KeyEvent.VK_UP);
			robot.keyPress(KeyEvent.VK_UP);
		}

		Thread.sleep(2000);

		WebElement element = driver.findElement(By.xpath("(//i[@data-events='resize'])[1]"));
		Actions ac = new Actions(driver);
		ac.moveToElement(element).perform();

		WebElement element2 = driver.findElement(By.xpath("//div[@id='oggggi-tooltip']"));
		String text = element2.getText();
		System.out.println(text);
		js.executeScript("arguments[0].style.backgroundColor = 'red'", element2);
	}

	@When("User enters details for Nominee {int}:")
	public void user_enters_details_for_nominee(Integer int1, io.cucumber.datatable.DataTable dataTable)
			throws InterruptedException {

		Map<String, String> nomineeDetails = dataTable.asMap(String.class, String.class);
		if (nomineeDetails.containsKey("PAN/Aadhaar Number")) {

			Thread.sleep(1000);
			WebElement panField = driver.findElement(By.name("nominee_pan1"));
			panField.sendKeys(nomineeDetails.get("PAN/Aadhaar Number"));
		}

		// Enter Name
		if (nomineeDetails.containsKey("Name")) {

			Thread.sleep(1000);

			WebElement nameField = driver.findElement(By.name("nominee_name1"));
			nameField.sendKeys(nomineeDetails.get("Name"));
		}

		// Enter Mobile Number
		if (nomineeDetails.containsKey("Mobile")) {

			Thread.sleep(1000);

			WebElement mobileField = driver.findElement(By.name("nominee_mobile1"));
			mobileField.sendKeys(nomineeDetails.get("Mobile"));
		}

		// Enter Address
		if (nomineeDetails.containsKey("Address")) {

			WebElement element = driver.findElement(By.xpath("//input[@id='clientadrs']"));
			element.click();

			Thread.sleep(2000);

			WebElement addressField = driver.findElement(By.name("nominee_address1"));
			addressField.sendKeys(nomineeDetails.get("Address"));
		}

		// Enter Pin Code
		if (nomineeDetails.containsKey("Pin Code")) {

			Thread.sleep(1000);

			WebElement pinCodeField = driver.findElement(By.name("nominee_pincode1"));
			pinCodeField.sendKeys(nomineeDetails.get("Pin Code"));
		}

		// Enter Relation
		if (nomineeDetails.containsKey("Relation")) {
			Thread.sleep(1000);

			WebElement relationField = driver.findElement(By.xpath("(//span[@class='select2-selection__arrow'])[3]"));
			relationField.click();

			WebElement element = driver.findElement(By.xpath("//span[@class='select2-results']"));

			Select s = new Select(element);
			s.selectByVisibleText(nomineeDetails.get("Relation"));

		}

		// Enter Date of Birth
		if (nomineeDetails.containsKey("Date of Birth")) {

			Thread.sleep(1000);

			WebElement dobField = driver.findElement(By.name("nominee_dob1"));
			dobField.sendKeys(nomineeDetails.get("Date of Birth"));
		}

		// Enter Email ID
		if (nomineeDetails.containsKey("Email ID")) {

			Thread.sleep(1000);

			WebElement emailField = driver.findElement(By.name("nominee_email1"));
			emailField.sendKeys(nomineeDetails.get("Email ID"));
		}
	}

	@When("User does not enter nominee {int} details")
	public void user_does_not_enter_nominee_details(Integer int1) {
	}

	@When("User verifies that share percentage is equally distributed")
	public void user_verifies_that_share_percentage_is_equally_distributed() {
	}

	@When("User removes a nominee and clicks {string} on the document upload page")
	public void user_removes_a_nominee_and_clicks_on_the_document_upload_page(String string) {
	}

	@Then("Verify functionality and spelling")
	public void verify_functionality_and_spelling() {
	}

	@Given("User Launch The {string} Url")
	public void user_launch_the_url(String string) throws InterruptedException {

		Thread.sleep(3000);
		switch (string) {

		
		case "Sign up (Phone No)":

			driver.navigate().to("https://open.navia.co.in/");
			break;

		case "OTP page":

			driver.navigate().to("https://open.navia.co.in/verify_otp.php");
			break;

		case "Digi Locker(Mobile)":

			driver.navigate().to("https://accounts.digitallocker.gov.in/signin/smart_v2/482aa6b65602478b22606ccfc49d4e36--en");
			break;

		case "Digi Locker(User Name)":

			driver.navigate().to("https://accounts.digitallocker.gov.in/signin/username_login/482aa6b65602478b22606ccfc49d4e36--en");
			break;

		case "Digi Locker(Aadhar)":

			driver.navigate().to("https://accounts.digitallocker.gov.in/signin/uid_login/482aa6b65602478b22606ccfc49d4e36--en");
			break;
			
		case "Digi Locker(Aadhar) Otp":

			driver.navigate().to("https://accounts.digitallocker.gov.in/signin/auth/signin_request_uid");
			break;

		case "Digi Locker (Security Pin)":

			driver.navigate().to("https://accounts.digitallocker.gov.in/signin/auth/verify_uid_otp");
			break;

		case "Digi Locker&Pan( Allow& deny)":

			driver.navigate().to("https://consent.digilocker.gov.in/consent-form?app_id=YL5E2CCA4E&jwt=eyJ0eXAiOiJKV1QiLCJhbGciOiJSUzI1NiIsImtpZCI6IjFhYWY2MGMyMTk5ZjkxMTI2ZjcxMzFiMGJjNDk3OGI5In0.eyJhcHBfaWQiOiJZTDVFMkNDQTRFIiwiYWNrX2lkIjoiMDRjMmU5MmYtMjkwYS00ZjdkLTg5MzMtYmMwMmY1M2IyM2FhIiwiY2FsbGJhY2tfdXJsIjoiaHR0cHM6XC9cL2FwaS5kaWdpdGFsbG9ja2VyLmdvdi5pblwvcHVibGljXC9vYXV0aDJcL2NvbnNlbnRfY2FsbGJhY2siLCJpYXQiOjE3MTY4NzU0NzAsIm5iZiI6MTcxNjg3NTQ3MCwiZXhwIjoxNzE2ODc2OTcwfQ.msOYonrhbTx5t5nRjuJmaWwQhct8ca7SjWMn_tVD6DgeGVtsIvh_e0qTOARGah3RHfGfX5PxwCfQfR1ZVzqmXWBQezdCqH025ICHt7oy9JLzq6AxbJaaMOJa-0_RDfPVapF9y_vmvk0RSBjRmOXDRDCwv9FNawTan05XrGih9pFw9HTqOiPjagZz_wm5K7QxKon6Mvag8zJpMzkJI5yD5DFyYg4ua9EZGEOk6KGgbckVDeWTjX0OMR6wRi-Px_eiQrnB5F_13OfduztfU775pfuTr4uOIIk79G_b-oFwcg7z1itu5jzfkaCfD2S3hw1iw6ezsp_zoE2XFI3OydXMVg");
			break;

		case "Aadhar Verification (Click her for Aadhar Verification":

			driver.navigate().to("https://open.navia.co.in/aadhar_upload.php");
			break;

		case "Pan Verification":
			Thread.sleep(1000);
			driver.navigate().to("https://open.navia.co.in/pan_card.php");
			break;
			
		case "Bank Verification ":

			driver.navigate().to("https://open.navia.co.in/bank_details.php");
			break;

		case "Contact detail Verification":

			driver.navigate().to("https://open.navia.co.in/dateofbirth.php");
			break;

		case "Personal & FATCA Details (Fetched from AADHAAR)":

			driver.navigate().to("https://open.navia.co.in/personal_data.php");
			break;

		case "Document Upload page":

			driver.navigate().to("https://open.navia.co.in/proof_upload.php");
			break;

		case "Photo Capturing":

			driver.navigate().to("https://open.navia.co.in/photo_capturing.php");
			break;
			
		case "Continue To Esign Pdf":

			driver.navigate().to("https://open.navia.co.in/uuid.php");
			break;

		case "Protean Aadhar number page":

			driver.navigate().to("https://esign.egov-nsdl.com/nsdl-esp/authenticate/auth-ra;jsessionid=654981055B4E680E2E8249E902623677.tomcat128?authMod=1#no-back-button");
			break;
			
		case "Otp page":

			driver.navigate().to("https://esign.egov-nsdl.com/nsdl-esp/authenticate/auth-ra;jsessionid=654981055B4E680E2E8249E902623677.tomcat128?authMod=1#no-back-button");
			break;

		case "Congrats page":

			driver.navigate().to("https://open.navia.co.in/congrats.php");
			break;
			
		case "Final Esigned Pdf":

			driver.navigate().to("https://open.navia.co.in/unsignedforms/rocket/NESIGN0000039442BQOPV3374B_signedFinal.pdf");
			break;

		default:
			
			System.out.println("Invalid Your URL Name");
			break;
		}

		Thread.sleep(3000);
	}
	
	@When("User Select The One Money OTP")
	public void user_select_the_one_money_otp() throws InterruptedException {
	    
		Thread.sleep(3000);
		
		driver.findElement(By.xpath("//button[text()=' Send OTP ']")).click();
		Thread.sleep(7000);
		
		Set<String> windowHandles1 = driver.getWindowHandles();
		ArrayList<String> li1 = new ArrayList<String>(windowHandles1);

		driver.switchTo().window(li1.get(1));

		Thread.sleep(13000);

		WebElement refresh = driver.findElement(By.xpath("//button[@id='refresh']"));
		refresh.click();
		
		Thread.sleep(3000);

		WebElement refresh1 = driver.findElement(By.xpath("//button[@id='refresh']"));
		refresh1.click();

		WebElement iframe = driver.findElement(By.xpath("//iframe[@id='ifmail']"));

		driver.switchTo().frame(iframe);

		Thread.sleep(3000);

		WebElement otp1 = driver.findElement(By.xpath("//div[@id='mail']//child::pre"));
		if (otp1.isDisplayed()) {

			String text = otp1.getText();
			System.err.println(text);
			Thread.sleep(1000);

			// Directly capture the first occurrence of a 6-digit number
			String otp = null;
			Thread.sleep(1000);
			Pattern pattern = Pattern.compile("\\b\\d{6}\\b"); // Matches six consecutive digits
			Thread.sleep(2000);
			Matcher matcher = pattern.matcher(text);
			if (matcher.find()) {
				Thread.sleep(1000);
				otp = matcher.group(); // Capture the first match
			}
			Thread.sleep(1000);

			System.out.println("OTP: " + otp);

			driver.switchTo().window(li1.get(0));

			Thread.sleep(7000);

			driver.findElement(By.xpath("//input[@id='enterotp0']")).sendKeys(otp);
			Thread.sleep(2000);

			driver.findElement(By.xpath("//button[text()=' Login ']")).click();

			Thread.sleep(1000);
		
		
	}
	}
	
	@When("User Select {string} One Money Account")
	public void user_select_one_money_account(String string) throws InterruptedException {
	  
		Thread.sleep(7000);
		
		WebElement element = driver.findElement(By.xpath("(//div[@class='each__card cursor--pointer selected'])[1]"));
		
		if (element.isDisplayed()) {
			
			Thread.sleep(2000);
			driver.findElement(By.xpath("//div[text()=' Approve ']")).click();
			
			Thread.sleep(2000);
			driver.findElement(By.xpath("//button[text()='Confirm']")).click();
			Thread.sleep(1000);
		} 
		
		else {
			
			Thread.sleep(1000);
			
			WebElement element2 = driver.findElement(By.xpath("(//div[text()=' Add Accounts '])[1]"));
			
			Actions s=new Actions(driver);
			Thread.sleep(1000);
			s.moveToElement(element2).perform();
			Thread.sleep(1000);
			s.click(element2).perform();
			
			Thread.sleep(3000);
			driver.findElement(By.xpath("//input[@class='FI__list__search--input mobile--hide']")).click();
			Thread.sleep(1000);
			driver.findElement(By.xpath("//input[@class='FI__list__search--input mobile--hide']")).sendKeys(string);
			
			JavascriptExecutor js = (JavascriptExecutor) driver;
			js.executeScript("window.scrollBy(0,500);");
			Thread.sleep(1000);
			js.executeScript("window.scrollBy(0,500);");
			
			Thread.sleep(3000);
			driver.findElement(By.xpath("(//div[@class='fi__small__card--icon']//parent::section)[1]")).click();
			
			Thread.sleep(2000);
			driver.findElement(By.xpath("//button[text()=' Continue ']")).click();
			
			Thread.sleep(2000);
			driver.findElement(By.xpath("//button[text()=' Skip ']")).click();

		}
		
		Thread.sleep(2000);
		
	}
	
	@When("User Click The Protean OTP")
	public void user_click_the_protean_otp() throws InterruptedException {
	   
		
		Thread.sleep(4000);
		
		Set<String> windowHandles1 = driver.getWindowHandles();
		ArrayList<String> li1 = new ArrayList<String>(windowHandles1);

		driver.switchTo().window(li1.get(1));

		Thread.sleep(6000);

		WebElement refresh = driver.findElement(By.xpath("//button[@id='refresh']"));
		refresh.click();
		
		Thread.sleep(11000);

		WebElement refresh1 = driver.findElement(By.xpath("//button[@id='refresh']"));
		refresh1.click();

		WebElement iframe = driver.findElement(By.xpath("//iframe[@id='ifmail']"));

		driver.switchTo().frame(iframe);

		Thread.sleep(3000);

		WebElement otp1 = driver.findElement(By.xpath("//div[@id='mail']//child::pre"));
		if (otp1.isDisplayed()) {

			String text = otp1.getText();
			System.err.println(text);
			Thread.sleep(1000);

			// Directly capture the first occurrence of a 6-digit number
			String otp = null;
			Thread.sleep(1000);
			Pattern pattern = Pattern.compile("\\b\\d{6}\\b"); // Matches six consecutive digits
			Thread.sleep(2000);
			Matcher matcher = pattern.matcher(text);
			if (matcher.find()) {
				Thread.sleep(1000);
				otp = matcher.group(); // Capture the first match
			}
			Thread.sleep(1000);

			System.out.println("OTP: " + otp);

			driver.switchTo().window(li1.get(0));

			Thread.sleep(7000);
			
			JavascriptExecutor js = (JavascriptExecutor) driver;
		    js.executeScript("window.scrollBy(0,500);");
		    js.executeScript("window.scrollBy(0,500);");
		    
		    Thread.sleep(2000);
		    driver.findElement(By.xpath("//button[text()='OK']")).click();
			Thread.sleep(2000);
			
		    Thread.sleep(1000);
			driver.findElement(By.xpath("//input[@id=':r0:']")).click();
			Thread.sleep(2000);
			
			driver.findElement(By.xpath("//input[@id=':r0:']")).sendKeys(otp);
			Thread.sleep(2000);

			driver.findElement(By.xpath("//button[text()='Continue']")).click();

			Thread.sleep(1000);
		
	}
		
	}
	
	@When("User Click The Disable {string} Bank")
	public void user_click_the_disable_bank(String string) throws InterruptedException {
	    
		Thread.sleep(4000);
		
		WebElement element = driver.findElement(By.xpath("(//p[text()='"+string+"']//ancestor::div)[6]//descendant::button"));
		
		Thread.sleep(2000);
		
		JavascriptExecutor js = (JavascriptExecutor) driver;
	    js.executeScript("arguments[0].scrollIntoView();", element);
		
	    Thread.sleep(2000);
	    js.executeScript("arguments[0].click();", element);
		
	    Thread.sleep(2000);
	    
         List<WebElement> elements = driver.findElements(By.xpath("(//p[text()='Yes Bank Ltd']//ancestor::div)[6]//descendant::button"));
		
		for (WebElement webElement : elements) {
			
			JavascriptExecutor js1 = (JavascriptExecutor) driver;
		    js1.executeScript("arguments[0].scrollIntoView();", webElement);
			
		    Thread.sleep(2000);
		    js1.executeScript("arguments[0].click();", webElement);
			
			
		}
	    
		Thread.sleep(2000);
	    
	    
		driver.findElement(By.xpath("//button[text()='Continue']")).click();
		
		Thread.sleep(2000);
		driver.findElement(By.xpath("//button[text()='Accept']")).click();
		
		Thread.sleep(8000);
		
	}
	
	
	
	@When("User Select The {string} button")
	public void user_select_the_button(String string) throws InterruptedException {
	    
		Thread.sleep(4000);
		WebElement element = driver.findElement(By.xpath("//div[@class='nomino-cunt']"));
		
		if (element.isDisplayed()){
			
			driver.findElement(By.xpath("//a[text()='Proceed Anyway']")).click();
			
		}
		
		else {
			
			System.err.println("Name mismatch detected between PAN and Bank.");
		}
		
		Thread.sleep(2000);
	}
	
	
	
	

}
