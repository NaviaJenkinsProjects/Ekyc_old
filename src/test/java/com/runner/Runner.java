package com.runner;


import org.junit.BeforeClass;
import org.junit.runner.RunWith;
import org.openqa.selenium.WebDriver;

import com.baseclass.BaseClass;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

 
@RunWith(Cucumber.class)
@CucumberOptions(features={
		
		
		     //"C:\\Users\\Kanniappan\\eclipse-workspace\\Ekyc\\src\\test\\java\\com\\feature\\Positive_Flow.feature"
		
		
		              //"C:\\Users\\Kanniappan\\eclipse-workspace\\Ekyc\\src\\test\\java\\com\\feature\\One_Money.feature"
		              "C:\\Users\\Kanniappan\\eclipse-workspace\\Ekyc\\src\\test\\java\\com\\feature\\Protean_Page.feature"
		
		
		
		           //"C:\\Users\\Venkateshwaran\\eclipse-workspace\\Ekyc\\src\\test\\java\\com\\feature\\Pan_Verification.feature",
		             // "C:\\Users\\Venkateshwaran\\eclipse-workspace\\Ekyc\\src\\test\\java\\com\\feature\\Mobile_Verification.feature"
		           //"C:\\Users\\Venkateshwaran\\eclipse-workspace\\Ekyc\\src\\test\\java\\com\\feature\\Aadhar_Verification.feature",
		             // "C:\\Users\\Venkateshwaran\\eclipse-workspace\\Ekyc\\src\\test\\java\\com\\feature\\Personal_Details.feature",
		           // "C:\\Users\\Venkateshwaran\\eclipse-workspace\\Ekyc\\src\\test\\java\\com\\feature\\Douments_Upload.feature"
		           //"C:\\Users\\Venkateshwaran\\eclipse-workspace\\Ekyc\\src\\test\\java\\com\\feature\\Douments_Upload2.feature",
                 //"C:\\Users\\Venkateshwaran\\eclipse-workspace\\Ekyc\\src\\test\\java\\com\\feature\\Positive_Flow.feature"
},
                  glue ={"com.stepdefinition"} , 
                //tags="@tools2",
                  plugin = {"pretty",
                		  "com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:",
                		  //"html:target/HtmlReports1/report.html",
                           //"json:target/JSONReports/report.json",
                           //"junit:target/JUnitReports/report.xml"
                		  })
public class Runner {
	
	public static WebDriver driver;

	@BeforeClass
	public static void browserLaunch(){
		
		driver=BaseClass.launchBroswer("Chrome");
	}
}

