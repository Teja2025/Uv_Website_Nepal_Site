package Nepal_TestCases;

import java.time.Duration;

import org.openqa.selenium.JavascriptExecutor;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import Nepal_PageObjects.Nepal_Location_Page;
import io.qameta.allure.Description;
import io.qameta.allure.Feature;
import nepal_Base_Classes.Nepal_BaseClass;

public class Nepal_LocationPage_Test extends Nepal_BaseClass {
	
	Nepal_Location_Page nepal_Location_Page;
	
	@BeforeClass
	public void setup() {
		driver.get("https://ultraviolette-main-git-testing-ultraviolette.vercel.app/np/location");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		nepal_Location_Page=new Nepal_Location_Page(driver);
	}
	
	
//	@Test(description="The actual page title perfectly matches the expected page title.",priority=0)
//	@Feature("PageTitle")
//	@Description("The actual page title perfectly matches the expected page title.")
//	public void PageTitle()
//	{
//		newLocationPage.pageTitle();
//	}
	
	@Test(description="The actual page heading perfectly matches the expected page heading.",priority=0)
	@Feature("PageHeading")
	@Description("The actual page heading perfectly matches the expected page heading.")
	public void Uv_Space_Station_ArrowButtons() throws InterruptedException
	{

		for(int i=2; i<=2; i++)  {

			waitForElementToBeVisible(nepal_Location_Page.Uv_Space_Station_Farword_Arrow);
			waitForElementToBeClickable(nepal_Location_Page.Uv_Space_Station_Farword_Arrow);
			nepal_Location_Page.uv_Space_Station_Farword_Arrow();
		Thread.sleep(3000);
	}
	
		for(int i=2; i<=2; i++)  {
			waitForElementToBeVisible(nepal_Location_Page.Uv_Space_Station_Backword_Arrow);
			waitForElementToBeClickable(nepal_Location_Page.Uv_Space_Station_Backword_Arrow);
			nepal_Location_Page.uv_Space_Station_Backword_Arrow() ;
		Thread.sleep(3000);
	}}
	
		@Test(description=".",priority=1)
		@Feature("")
		@Description(".")
		public void Enter_The_Space() throws InterruptedException
		{
			waitForElementToBeVisible(nepal_Location_Page.Enter_The_Space);
			waitForElementToBeClickable(nepal_Location_Page.Enter_The_Space);
			nepal_Location_Page.enter_The_Space();
			Thread.sleep(4000);
			nepal_Location_Page.close_Button();
			
		}
	
		@Test(description=".",priority=2)
		@Feature("")
		@Description(".")
		public void test_Ride_Now() throws InterruptedException
		{
			waitForElementToBeVisible(nepal_Location_Page.Test_Ride_Now);
			waitForElementToBeClickable(nepal_Location_Page.Test_Ride_Now);
			nepal_Location_Page.test_Ride_Now();
			Thread.sleep(3000);
			navigateback();
		}
		
		@Test(description="The actual page heading perfectly matches the expected page heading.",priority=3)
		@Feature("PageHeading")
		@Description("The actual page heading perfectly matches the expected page heading.")
		public void TechDesign_Lifestyle_ArrowButtons() throws InterruptedException
		{
			
			JavascriptExecutor js = (JavascriptExecutor) driver;
			js.executeScript("window.scrollTo(0,4500)");
			for(int i=2; i<=2; i++)  {

				
				waitForElementToBeClickable(nepal_Location_Page.TechDesign_Lifestyle_Farword_Arrow);
				nepal_Location_Page.techDesign_Lifestyle_Farword_Arrow();
			Thread.sleep(4000);
		}
		
			for(int i=2; i<=2; i++)  {
			
				waitForElementToBeClickable(nepal_Location_Page.TechDesign_Lifestyle_Backword_Arrow);
				nepal_Location_Page.techDesign_Lifestyle_Backword_Arrow() ;
			Thread.sleep(4000);
		}}
		
		@Test(description=".",priority=4)
		@Feature("")
		@Description(".")
		public void Enquire_Now() throws InterruptedException
		{
			waitForElementToBeVisible(nepal_Location_Page.Enquire_Now);
			waitForElementToBeClickable(nepal_Location_Page.Enquire_Now);
			nepal_Location_Page.enquire_Now();
			Thread.sleep(3000);
			navigateback();
			Thread.sleep(3000);
		}
		
		@Test(description=".",priority=5)
		@Feature("")
		@Description(".")
		public void Book_Your_F77() throws InterruptedException
		{
			waitForElementToBeVisible(nepal_Location_Page.Book_Your_F77);
			waitForElementToBeClickable(nepal_Location_Page.Book_Your_F77);
			nepal_Location_Page.book_Your_F77();
			Thread.sleep(3000);
			navigateback();
			Thread.sleep(3000);
			
		}

}
