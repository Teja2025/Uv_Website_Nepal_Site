package Nepal_TestCases;

import java.time.Duration;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import Nepal_PageObjects.Nepal_Careers_Page;
import io.qameta.allure.Description;
import io.qameta.allure.Feature;
import nepal_Base_Classes.Nepal_BaseClass;

public class Nepal_Careers_Page_Test extends Nepal_BaseClass {
	
	Nepal_Careers_Page nepal_Careers_Page;

	@BeforeClass
	public void setup()
	{
		driver.get("https://www.ultraviolette.com/np/careers");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		nepal_Careers_Page=new Nepal_Careers_Page(driver);
	}


	@Test(description=".",priority = 0)
	@Feature("")
	@Description("")
	public void Work_With_Us_Button() throws InterruptedException
	{
		nepal_Careers_Page.work_With_Us_Button();
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollTo(2000,0)");
		Thread.sleep(1000);
	}

	@Test(description=".",priority = 1)
	@Feature("")
	@Description("")
	public void Step_Into_The_Future_Video_Button() throws InterruptedException
	{	
		waitForElementToBeVisible(nepal_Careers_Page.Step_Into_The_Future_Video_Button);
		waitForElementToBeClickable(nepal_Careers_Page.Step_Into_The_Future_Video_Button);
		nepal_Careers_Page.step_Into_The_Future_Video_Button();
	}

	@Test(description=".",priority = 2)
	@Feature("")
	@Description("")
	public void First_Image_Arrow_Buttons() throws InterruptedException
	{
		for(int i=3;i<=3; i++)
		{
			waitForElementToBeVisible(nepal_Careers_Page.First_Image_Farword_Arrow);
			waitForElementToBeClickable(nepal_Careers_Page.First_Image_Farword_Arrow);
			nepal_Careers_Page.first_Image_Farword_Arrow();
			Thread.sleep(2000);
		}

		for(int i=3;i<=3; i++)
		{
			waitForElementToBeVisible(nepal_Careers_Page.First_Image_Backword_Arrow);
			waitForElementToBeClickable(nepal_Careers_Page.First_Image_Backword_Arrow);
			nepal_Careers_Page.first_Image_Backword_Arrow();
			Thread.sleep(2000);
		}
	}

	@Test(description=".",priority = 3)
	@Feature("")
	@Description("")
	public void Second_Image_Arrow_Buttons() throws InterruptedException
	{
		for(int i=3;i<=3; i++)
		{
			waitForElementToBeVisible(nepal_Careers_Page.Second_Image_Backword_Arrow);
			waitForElementToBeClickable(nepal_Careers_Page.Second_Image_Backword_Arrow);
			nepal_Careers_Page.second_Image_Backword_Arrow();
			Thread.sleep(2000);
		}

		for(int i=3;i<=3; i++)
		{
			waitForElementToBeVisible(nepal_Careers_Page.Second_Image_Farword_Arrow);
			waitForElementToBeClickable(nepal_Careers_Page.Second_Image_Farword_Arrow);
			nepal_Careers_Page.second_Image_Farword_Arrow();
			Thread.sleep(2000);
		}
	}

	@Test(description=".",priority = 4)
	@Feature("")
	@Description("")
	public void Search_Field() throws InterruptedException
	{	
		waitForElementToBeVisible(nepal_Careers_Page.Search_Field);
		waitForElementToBeClickable(nepal_Careers_Page.Search_Field);
		nepal_Careers_Page.Search_Field.sendKeys("Lead");
		Thread.sleep(2000);
		nepal_Careers_Page.Search_Field.sendKeys(Keys.chord(Keys.CONTROL,"a"));
		nepal_Careers_Page.Search_Field.sendKeys(Keys.BACK_SPACE);
		Thread.sleep(2000);
		nepal_Careers_Page.Search_Field.sendKeys("hgvdxhgvcj");
		Thread.sleep(2000);
		nepal_Careers_Page.Search_Field.clear();
		Thread.sleep(2000);
		nepal_Careers_Page.Search_Field.sendKeys("Lead");
		Thread.sleep(2000);	
	}

	@Test(description=".",priority = 5)
	@Feature("")
	@Description("")
	public void Lead() throws InterruptedException
	{	
		waitForElementToBeVisible(nepal_Careers_Page.Lead);
		waitForElementToBeClickable(nepal_Careers_Page.Lead);
		nepal_Careers_Page.lead();
	}


}
