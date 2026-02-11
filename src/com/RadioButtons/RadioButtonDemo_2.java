package com.RadioButtons;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

//Write a selenium program to count number of radio buttons on easemytrip also print text content
public class RadioButtonDemo_2 {

	public WebDriver driver;

	@Test
	public void countButton() throws Exception {

		driver = new ChromeDriver();

		driver.navigate().to("https://www.easemytrip.com/");
		Thread.sleep(5000);

		List<WebElement> radioBtnCount = driver.findElements(By.cssSelector("input[type='radio']"));

		System.out.println("Total number of radio buttons: "+radioBtnCount.size());
		// ArrayList<String> text = new ArrayList<>();

		for (WebElement ele : radioBtnCount) {
			System.out.println(ele.getText());
		}

	}
}
