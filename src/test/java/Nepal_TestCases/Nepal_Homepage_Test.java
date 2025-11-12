package Nepal_TestCases;

import java.time.Duration;
import org.openqa.selenium.JavascriptExecutor;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import Nepal_PageObjects.Nepal_Homepage;
import io.qameta.allure.Description;
import io.qameta.allure.Feature;
import nepal_Base_Classes.Nepal_BaseClass;

public class Nepal_Homepage_Test extends Nepal_BaseClass{

	Nepal_Homepage nepal_Homepage;

	@BeforeClass
	public void setup() 
	{
		driver.get("https://www.ultraviolette.com/np");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		nepal_Homepage= new Nepal_Homepage(driver);
	}

	//	@Test(description=".",priority=0)
	//	@Feature("")
	//	@Description(".")
	//	public void TestRideNow_Button() throws InterruptedException
	//	{
	//		waitForElementToBeVisible(nepal_Homepage.TestRideNow_Button);
	//		waitForElementToBeClickable(nepal_Homepage.TestRideNow_Button);
	//		nepal_Homepage.testRideNow_Button();
	//		Thread.sleep(3000);
	//		navigateback();
	//		Thread.sleep(3000);
	//
	//	} 

		@Test(description=".",priority=0)
		@Feature("")
		@Description(".")
		public void Superstreet_Register_Interest() throws InterruptedException
		{
			waitForElementToBeVisible(nepal_Homepage.Superstreet_Register_Interest);
			waitForElementToBeClickable(nepal_Homepage.Superstreet_Register_Interest);
			nepal_Homepage.superstreet_Register_Interest();
			Thread.sleep(4000);
			navigateback();
			Thread.sleep(4000);
		}
	
		@Test(description=".",priority=1)
		@Feature("")
		@Description(".")
		public void Mach2_Configure() throws InterruptedException
		{
			waitForElementToBeVisible(nepal_Homepage.Mach2_Configure);
			waitForElementToBeClickable(nepal_Homepage.Mach2_Configure);
			nepal_Homepage.mach2_Configure();
			Thread.sleep(4000);
			navigateback();
			Thread.sleep(4000);
		}

	//	@Test(description=".",priority=3)
	//	@Feature("")
	//	@Description(".")
	//	public void Superstreet_Testride() throws InterruptedException
	//	{
	//		waitForElementToBeVisible(nepal_Homepage.Superstreet_Testride);
	//		waitForElementToBeClickable(nepal_Homepage.Superstreet_Testride);
	//		nepal_Homepage.superstreet_Testride();
	//		Thread.sleep(4000);
	//		navigateback();
	//		Thread.sleep(4000);
	//	}
	//
	//	@Test(description=".",priority=4)
	//	@Feature("")
	//	@Description(".")
	//	public void Mach2_Testride() throws InterruptedException
	//	{
	//		waitForElementToBeVisible(nepal_Homepage.Mach2_Testride);
	//		waitForElementToBeClickable(nepal_Homepage.Mach2_Testride);
	//		nepal_Homepage.mach2_Testride();
	//		Thread.sleep(4000);
	//		navigateback();
	//		Thread.sleep(4000);
	//	}

		@Test(description=".",priority=2)
		@Feature("")
		@Description(".")
		public void Tesseract_Register_Interest() throws InterruptedException
		{
			waitForElementToBeVisible(nepal_Homepage.Tesseract_Register_Interest);
			waitForElementToBeClickable(nepal_Homepage.Tesseract_Register_Interest);
			nepal_Homepage.tesseract_Register_Interest();
			Thread.sleep(4000);
			navigateback();
			Thread.sleep(4000);
		}
	
		@Test(description=".",priority=3)
		@Feature("")
		@Description(".")
		public void Shockwave_Register_Interest() throws InterruptedException
		{
			waitForElementToBeVisible(nepal_Homepage.Shockwave_Register_Interest);
			waitForElementToBeClickable(nepal_Homepage.Shockwave_Register_Interest);
			nepal_Homepage.shockwave_Register_Interest();
			Thread.sleep(4000);
			navigateback();
			Thread.sleep(4000);
		}

	@Test(description=".",priority=4)
	@Feature("")
	@Description(".")
	public void geek_Out() throws InterruptedException
	{
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollTo(0,4500)");
		Thread.sleep(4000);

		waitForElementToBeVisible(nepal_Homepage.Geek_Out);
		waitForElementToBeClickable(nepal_Homepage.Geek_Out);
		nepal_Homepage.geek_Out();
		Thread.sleep(2000); 
	}

	@Test(description="The 'Advanced 5 Levels of Safety' 1st video play button is clickable, and after clicking, it plays smoothly without any interruptions",priority=5)
	@Feature("Advanced 5levels of safety 1st video play button")
	@Description("The 'Advanced 5 Levels of Safety' 1st video play button is clickable, and after clicking, it plays smoothly without any interruptions")
	public void  Advanced_5Levels_Of_Safety_1st_Video()throws InterruptedException 
	{
		waitForElementToBeVisible(nepal_Homepage.Advanced_5Levels_Of_Safety_1st_Video);
		waitForElementToBeClickable(nepal_Homepage.Advanced_5Levels_Of_Safety_1st_Video);
		nepal_Homepage. advanced_5Levels_Of_Safety_1st_Video();
		Thread.sleep(3000);
		waitForElementToBeClickable(nepal_Homepage.Advanced_5Levels_Of_Safety_Videos_Forword_Arrow_Button);
		nepal_Homepage.advanced_5Levels_Of_Safety_Videos_Forword_Arrow_Button();
		Thread.sleep(3000);
	}     

	@Test(description="The 'Advanced 5 Levels of Safety' 2nd video play button is clickable, and after clicking, it plays smoothly without any interruptions",priority=6)
	@Feature("Advanced 5levels of safety 2nd video play button")
	@Description("The 'Advanced 5 Levels of Safety' 2nd video play button is clickable, and after clicking, it plays smoothly without any interruptions")
	public void Advanced5LevelsOfSafety2ndVideo()throws InterruptedException 
	{

		waitForElementToBeVisible(nepal_Homepage.Advanced_5Levels_Of_Safety_2nd_Video);
		waitForElementToBeClickable(nepal_Homepage.Advanced_5Levels_Of_Safety_2nd_Video);
		nepal_Homepage.advanced_5Levels_Of_Safety_2nd_Video();
		Thread.sleep(3000);
		waitForElementToBeClickable(nepal_Homepage.Advanced_5Levels_Of_Safety_Videos_Forword_Arrow_Button);
		nepal_Homepage.advanced_5Levels_Of_Safety_Videos_Forword_Arrow_Button();
		Thread.sleep(3000);

	}

	@Test(description="The 'Advanced 5 Levels of Safety' 3rd video play button is clickable, and after clicking, it plays smoothly without any interruptions",priority=7)
	@Feature("Advanced 5levels of safety 3rd video play button")
	@Description("The 'Advanced 5 Levels of Safety' 3rd video play button is clickable, and after clicking, it plays smoothly without any interruptions")
	public void Advanced5LevelsOfSafety3rdVideo()throws InterruptedException 
	{

		waitForElementToBeVisible(nepal_Homepage.Advanced_5Levels_Of_Safety_3rd_Video);
		waitForElementToBeClickable(nepal_Homepage.Advanced_5Levels_Of_Safety_3rd_Video);
		nepal_Homepage.advanced_5Levels_Of_Safety_3rd_Video();
		Thread.sleep(3000);

	}

	@Test(description="The 'Advanced 5 Levels of Safety' 4th video play button is clickable, and after clicking, it plays smoothly without any interruptions",priority=8)
	@Feature("Advanced 5levels of safety 4th video play button")
	@Description("The 'Advanced 5 Levels of Safety' 4th video play button is clickable, and after clicking, it plays smoothly without any interruptions")
	public void Advanced5LevelsOfSafety4rdVideo()throws InterruptedException 
	{

		waitForElementToBeVisible(nepal_Homepage.Advanced_5Levels_Of_Safety_4th_Video);
		waitForElementToBeClickable(nepal_Homepage.Advanced_5Levels_Of_Safety_4th_Video);
		nepal_Homepage.advanced_5Levels_Of_Safety_4th_Video();
		Thread.sleep(3000);
		for(int i=1;i<=2;i++) {
			waitForElementToBeVisible(nepal_Homepage.Advanced_5Levels_Of_Safety_Videos_Backword_Arrow_Button);
			waitForElementToBeClickable(nepal_Homepage.Advanced_5Levels_Of_Safety_Videos_Backword_Arrow_Button);
			nepal_Homepage.advanced_5Levels_Of_Safety_Videos_Backword_Arrow_Button();
			Thread.sleep(3000);
		}
	}
	//
	//	@Test(description=".",priority=12)
	//	@Feature("")
	//	@Description(".")
	//	public void Explore_Charging() throws InterruptedException
	//	{
	//		JavascriptExecutor js = (JavascriptExecutor) driver;
	//		js.executeScript("window.scrollTo(7000,9000)");
	//		waitForElementToBeVisible(nepal_Homepage.Explore_Charging);
	//		waitForElementToBeClickable(nepal_Homepage.Explore_Charging);
	//		nepal_Homepage.explore_Charging();
	//		Thread.sleep(3000);
	//	}
	//
	//	@Test(description=".",priority=13)
	//	@Feature("")
	//	@Description(".")
	//	public void charging_Simplified_Video_Button() throws InterruptedException
	//	{
	//
	//		waitForElementToBeVisible(nepal_Homepage.Charging_Simplified_Video_Button);
	//		waitForElementToBeClickable(nepal_Homepage.Charging_Simplified_Video_Button);
	//		nepal_Homepage.charging_Simplified_Video_Button();
	//		Thread.sleep(3000);
	//		waitForElementToBeVisible(nepal_Homepage.Charging_Simplified_Forward_Button);
	//		waitForElementToBeClickable(nepal_Homepage.Charging_Simplified_Forward_Button);
	//		nepal_Homepage.charging_Simplified_Forward_Button();
	//		Thread.sleep(3000);
	//		waitForElementToBeVisible(nepal_Homepage.Charging_Simplified_Backward_Button);
	//		waitForElementToBeClickable(nepal_Homepage.Charging_Simplified_Backward_Button);
	//		nepal_Homepage.charging_Simplified_Backward_Button();
	//		Thread.sleep(3000);
	//	}
	
	
		@Test(description=".",priority=9)
		@Feature("")
		@Description(".")
		public void Discover_Violette_Ai() throws InterruptedException
		{
	
			JavascriptExecutor js = (JavascriptExecutor) driver;
			js.executeScript("window.scrollTo(4500,7000)");
			waitForElementToBeVisible(nepal_Homepage.Discover_Violette_Ai);
			waitForElementToBeClickable(nepal_Homepage.Discover_Violette_Ai);
			nepal_Homepage.discover_Violette_Ai();
			navigateback();
			Thread.sleep(3000);
		}
	
		@Test(description=".",priority=10)
		@Feature("")
		@Description(".")
		public void connected_Experince_Forword_Arrow() throws InterruptedException
		{
			waitForElementToBeVisible(nepal_Homepage.Connected_Experince_Forward_Arrow);
			waitForElementToBeClickable(nepal_Homepage.Connected_Experince_Forward_Arrow);
			for(int i=0; i<=3; i++) {
				nepal_Homepage.connected_Experince_Forword_Arrow();
				Thread.sleep(3000);
			}
		}
	
		@Test(description=".",priority=11)
		@Feature("")
		@Description(".")
		public void Connected_Experince_Backword_Arrow() throws InterruptedException
		{
			waitForElementToBeVisible(nepal_Homepage.Connected_Experince_Backward_Arrow);
			waitForElementToBeClickable(nepal_Homepage.Connected_Experince_Backward_Arrow);
			for(int i=0; i<=3; i++) {
				nepal_Homepage.connected_Experince_Backword_Arrow();
				Thread.sleep(3000);
			}
		}
	
	
			@Test(description=".",priority=12)
			@Feature("")
			@Description(".")
			public void Expanding_Globally_Turkey() throws InterruptedException
			{
				JavascriptExecutor js = (JavascriptExecutor) driver;
				js.executeScript("window.scrollTo(7000,12000)");
				scrollToElement(nepal_Homepage.Expanding_Globally_Turkey);
				Thread.sleep(4000);
				waitForElementToBeVisible(nepal_Homepage.Expanding_Globally_Turkey);
				Thread.sleep(3000);
				waitForElementToBeClickable(nepal_Homepage.Expanding_Globally_Turkey);
				nepal_Homepage.expanding_Globally_Turkey();
				Thread.sleep(3000);
			}
		
			@Test(description=".",priority=13)
			@Feature("")
			@Description(".")
			public void expanding_Globally_India() throws InterruptedException
			{
				waitForElementToBeVisible(nepal_Homepage.Expanding_Globally_India);
				waitForElementToBeClickable(nepal_Homepage.Expanding_Globally_India);
				nepal_Homepage.expanding_Globally_India();
				Thread.sleep(3000);
				waitForElementToBeClickable(nepal_Homepage.Expanding_Globally_Farword_Arrow_Button);
				nepal_Homepage.expanding_Globally_Farword_Arrow_Button();
				Thread.sleep(3000);
				waitForElementToBeClickable(nepal_Homepage.Expanding_Globally_Backword_Arrow_Button);
				nepal_Homepage.expanding_Globally_Backword_Arrow_Button();
				Thread.sleep(3000);
			}
		
			@Test(description=".",priority=14)
			@Feature("")
			@Description(".")
			public void Expanding_Globally_Europe() throws InterruptedException
			{
				waitForElementToBeVisible(nepal_Homepage.Expanding_Globally_Europe);
				waitForElementToBeClickable(nepal_Homepage.Expanding_Globally_Europe);
				nepal_Homepage.expanding_Globally_Europe();
				Thread.sleep(3000);
				waitForElementToBeClickable(nepal_Homepage.Expanding_Globally_Farword_Arrow_Button);
				nepal_Homepage.expanding_Globally_Farword_Arrow_Button();
				Thread.sleep(3000);
				waitForElementToBeClickable(nepal_Homepage.Expanding_Globally_Farword_Arrow_Button);
				nepal_Homepage.expanding_Globally_Backword_Arrow_Button();
				Thread.sleep(3000);
			}
		
			@Test(description=".",priority=15)
			@Feature("")
			@Description(".")
			public void Expanding_Globally_Nepal() throws InterruptedException
			{
				waitForElementToBeVisible(nepal_Homepage.Expanding_Globally_Nepal);
				waitForElementToBeClickable(nepal_Homepage.Expanding_Globally_Nepal);
				nepal_Homepage.expanding_Globally_Nepal();
				Thread.sleep(3000);
			}
		
			@Test(description=".",priority=16)
			@Feature("")
			@Description(".")
			public void View_All() throws InterruptedException
			{
				waitForElementToBeVisible(nepal_Homepage.View_All);
				waitForElementToBeClickable(nepal_Homepage.View_All);
				nepal_Homepage.view_All();
				Thread.sleep(3000);
				navigateback();
			}
		
				@Test(description=".",priority=17)
				@Feature("")
				@Description(".")
				public void Choose_Your_Ride() throws InterruptedException
				{
					waitForElementToBeVisible(nepal_Homepage.Choose_Your_Ride);
					waitForElementToBeClickable(nepal_Homepage.Choose_Your_Ride);
					nepal_Homepage.choose_Your_Ride();
					Thread.sleep(3000);	
					navigateback();
				}
	//			@Test(description=".",priority=23)
	//			@Feature("")
	//			@Description(".")
	//			public void Discover_Squadron() throws InterruptedException
	//			{
	//				waitForElementToBeVisible(nepal_Homepage.Discover_Squadron);
	//				waitForElementToBeClickable(nepal_Homepage.Discover_Squadron);
	//				nepal_Homepage.discover_Squadron();
	//				Thread.sleep(3000);	
	//				navigateback();
	//			}
	//		
	//			@Test(description=".",priority=24)
	//			@Feature("")
	//			@Description(".")
	//			public void Shop_Airspace() throws InterruptedException
	//			{
	//				waitForElementToBeVisible(nepal_Homepage.Shop_Airspace);
	//				waitForElementToBeClickable(nepal_Homepage.Shop_Airspace);
	//				nepal_Homepage.shop_Airspace();
	//				Thread.sleep(3000);	
	//				navigateback();
	//			}

}


