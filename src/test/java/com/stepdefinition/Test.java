package com.stepdefinition;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.baseclass.BaseClass;

import io.cucumber.java.en.Given;

public class Test extends BaseClass{

	
	public static void main(String[] args) throws InterruptedException {
		
		launchBroswer("chrome");
		driver.get("https://yopmail.com/en/");
		WebElement yopMail = driver.findElement(By.xpath("//input[@placeholder='Enter your inbox here']"));
		yopMail.sendKeys("naviaautomationekyc@yopmail.com");

		Thread.sleep(1000);
		driver.findElement(By.xpath("//i[@class='material-icons-outlined f36']")).click();
		Thread.sleep(6000);
		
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
		
		WebElement element = driver.findElement(By.xpath("//div[@id='mail']"));
		String text = element.getText();
		System.out.println(text);
		
		if (text.contains("OTP to verify your Mobile Number")) {

			 WebElement element3 = driver.findElement(By.xpath("//pre[contains(text(),'OTP to verify your Mobile Number')]"));
            String text2 = element3.getText();
            System.out.println("The OTP Message is "+text2);
        
    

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
	          
			  WebElement element6 = driver.findElement(By.xpath("//pre[contains(text(),'OTP to verify your Mobile Number')]"));

			  String text2 = element6.getText();
                System.out.println("The OTP Message is "+text2);
            
        

                String otp = "";
                Pattern pattern = Pattern.compile("\\b\\d{6}\\b");
                Matcher matcher = pattern.matcher(text2);

               
		}


		
	}
}
