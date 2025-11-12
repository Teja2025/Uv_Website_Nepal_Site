package Nepal_TestCases;

import org.openqa.selenium.JavascriptExecutor;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import Nepal_PageObjects.Nepal_Press_Page;
import io.qameta.allure.Description;
import io.qameta.allure.Feature;
import nepal_Base_Classes.Nepal_BaseClass;

public class Nepal_PressPage_Test extends Nepal_BaseClass{
	
	Nepal_Press_Page nepal_Press_Page;
	
	@BeforeClass
	public void setup() throws InterruptedException
	{
		driver.get("https://www.ultraviolette.com/np/press");
		//driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		Thread.sleep(5000);
		nepal_Press_Page=new Nepal_Press_Page(driver); 
	}  


	@Test(description="",priority = 0)
	@Feature("")
	@Description("")
	public void PageTitle() {
		nepal_Press_Page.pageTitle();

	}
	@Test(description="",priority = 1)
	@Feature("")
	@Description("")
	public void Top_News1() throws InterruptedException {
		waitForElementToBeVisible(nepal_Press_Page.Read_More_Selector_Line1);
		waitForElementToBeClickable(nepal_Press_Page.Read_More_Selector_Line1);
		nepal_Press_Page.read_More_Selector_Line1();
		waitForElementToBeVisible(nepal_Press_Page.Read_More_Button1);
		waitForElementToBeClickable(nepal_Press_Page.Read_More_Button1);
		parentToSwitch(nepal_Press_Page.Read_More_Button1);
		Thread.sleep(4000);
	}

	@Test(description="",priority = 2)
	@Feature("")
	@Description("")
	public void Top_News2() throws InterruptedException {
		waitForElementToBeVisible(nepal_Press_Page.Read_More_Selector_Line2);
		waitForElementToBeClickable(nepal_Press_Page.Read_More_Selector_Line2);
		nepal_Press_Page.read_More_Selector_Line2();
		waitForElementToBeVisible(nepal_Press_Page.Read_More_Selector_Line2);
		waitForElementToBeClickable(nepal_Press_Page.Read_More_Selector_Line2);
		parentToSwitch(nepal_Press_Page.Read_More_Button2);
		Thread.sleep(4000);
	}

	@Test(description="",priority = 3)
	@Feature("")
	@Description("")
	public void Top_News3() throws InterruptedException {
		waitForElementToBeVisible(nepal_Press_Page.Read_More_Selector_Line3);
		waitForElementToBeClickable(nepal_Press_Page.Read_More_Selector_Line3);
		nepal_Press_Page.read_More_Selector_Line3();
		waitForElementToBeVisible(nepal_Press_Page.Read_More_Selector_Line3);
		waitForElementToBeClickable(nepal_Press_Page.Read_More_Selector_Line3);
		parentToSwitch(nepal_Press_Page.Read_More_Button3);
		Thread.sleep(4000);
	}

	@Test(description="",priority = 4)
	@Feature("")
	@Description("")
	public void Top_News4() throws InterruptedException {
		waitForElementToBeVisible(nepal_Press_Page.Read_More_Selector_Line4);
		waitForElementToBeClickable(nepal_Press_Page.Read_More_Selector_Line4);
		nepal_Press_Page.read_More_Selector_Line4();
		waitForElementToBeVisible(nepal_Press_Page.Read_More_Selector_Line4);
		waitForElementToBeClickable(nepal_Press_Page.Read_More_Selector_Line4);
		parentToSwitch(nepal_Press_Page.Read_More_Button4);
		Thread.sleep(4000);
	}

	@Test(description="",priority = 5)
	@Feature("")
	@Description("")
	public void Top_News5() throws InterruptedException {
		waitForElementToBeVisible(nepal_Press_Page.Read_More_Selector_Line5);
		waitForElementToBeClickable(nepal_Press_Page.Read_More_Selector_Line5);
		nepal_Press_Page.read_More_Selector_Line5();
		waitForElementToBeVisible(nepal_Press_Page.Read_More_Selector_Line5);
		waitForElementToBeClickable(nepal_Press_Page.Read_More_Selector_Line5);
		parentToSwitch(nepal_Press_Page.Read_More_Button5);
		Thread.sleep(4000);
	}

	@Test(description="",priority = 6)
	@Feature("")
	@Description("")
	public void Top_News6() throws InterruptedException {
		waitForElementToBeVisible(nepal_Press_Page.Read_More_Selector_Line6);
		waitForElementToBeClickable(nepal_Press_Page.Read_More_Selector_Line6);
		nepal_Press_Page.read_More_Selector_Line6();
		waitForElementToBeVisible(nepal_Press_Page.Read_More_Selector_Line6);
		waitForElementToBeClickable(nepal_Press_Page.Read_More_Selector_Line6);
		parentToSwitch(nepal_Press_Page.Read_More_Button6);
		Thread.sleep(4000);
	}

	@Test(description="",priority = 7)
	@Feature("")
	@Description("")
	public void Top_News7() throws InterruptedException {
		waitForElementToBeVisible(nepal_Press_Page.Read_More_Selector_Line7);
		waitForElementToBeClickable(nepal_Press_Page.Read_More_Selector_Line7);
		nepal_Press_Page.read_More_Selector_Line7();
		waitForElementToBeVisible(nepal_Press_Page.Read_More_Selector_Line7);
		waitForElementToBeClickable(nepal_Press_Page.Read_More_Selector_Line7);
		parentToSwitch(nepal_Press_Page.Read_More_Button7);
		Thread.sleep(4000);
	}

	@Test(description="",priority = 8)
	@Feature("")
	@Description("")
	public void Top_News8() throws InterruptedException {
		waitForElementToBeVisible(nepal_Press_Page.Read_More_Selector_Line8);
		waitForElementToBeClickable(nepal_Press_Page.Read_More_Selector_Line8);
		nepal_Press_Page.read_More_Selector_Line8();
		waitForElementToBeVisible(nepal_Press_Page.Read_More_Selector_Line8);
		waitForElementToBeClickable(nepal_Press_Page.Read_More_Selector_Line8);
		parentToSwitch(nepal_Press_Page.Read_More_Button8);
		Thread.sleep(4000);
	}

	@Test(description="",priority = 9)
	@Feature("")
	@Description("")
	public void Top_News9() throws InterruptedException {
		waitForElementToBeVisible(nepal_Press_Page.Read_More_Selector_Line9);
		waitForElementToBeClickable(nepal_Press_Page.Read_More_Selector_Line9);
		nepal_Press_Page.read_More_Selector_Line9();
		waitForElementToBeVisible(nepal_Press_Page.Read_More_Selector_Line9);
		waitForElementToBeClickable(nepal_Press_Page.Read_More_Selector_Line9);
		parentToSwitch(nepal_Press_Page.Read_More_Button9);
		Thread.sleep(4000);
	}

	@Test(description="",priority = 10)
	@Feature("")
	@Description("")
	public void Top_News10() throws InterruptedException {
		waitForElementToBeVisible(nepal_Press_Page.Read_More_Selector_Line10);
		waitForElementToBeClickable(nepal_Press_Page.Read_More_Selector_Line10);
		nepal_Press_Page.read_More_Selector_Line10();
		waitForElementToBeVisible(nepal_Press_Page.Read_More_Selector_Line10);
		waitForElementToBeClickable(nepal_Press_Page.Read_More_Selector_Line10);
		parentToSwitch(nepal_Press_Page.Read_More_Button10);
		Thread.sleep(4000);
	}


		@Test(description="",priority = 11)
		@Feature("")
		@Description("")
		public void Uv_Stories_1st_Image() throws InterruptedException {
			scrollToElement(nepal_Press_Page.Uv_Stories_1st_Image);
			parentToSwitch(nepal_Press_Page.Uv_Stories_1st_Image);
		}
	
		@Test(description="",priority = 12)
		@Feature("")
		@Description("")
		public void Uv_Stories_2nd_Image() throws InterruptedException {
			parentToSwitch(nepal_Press_Page.Uv_Stories_2nd_Image);
		}
	
		@Test(description="",priority = 13)
		@Feature("")
		@Description("")
		public void Uv_Stories_3rd_Image() throws InterruptedException {
			parentToSwitch(nepal_Press_Page.Uv_Stories_3rd_Image);
		}
	
		@Test(description="",priority = 14)
		@Feature("")
		@Description("")
		public void Uv_Stories_4th_Image() throws InterruptedException {
			scrollToElement(nepal_Press_Page.Uv_Stories_4th_Image);
			parentToSwitch(nepal_Press_Page.Uv_Stories_4th_Image);
		}
	
		@Test(description="",priority = 15)
		@Feature("")
		@Description("")
		public void Uv_Stories_5th_Image() throws InterruptedException {
			parentToSwitch(nepal_Press_Page.Uv_Stories_5th_Image);
		}
	
		@Test(description="",priority = 16)
		@Feature("")
		@Description("")
		public void Uv_Stories_6th_Image() throws InterruptedException {
			parentToSwitch(nepal_Press_Page.Uv_Stories_6th_Image);
		}
	
		@Test(description="",priority = 17)
		@Feature("")
		@Description("")
		public void  View_More_Button() throws InterruptedException {
			nepal_Press_Page.view_More_Button();
			waitForElementToBeClickable(nepal_Press_Page.View_More_Button);
			Thread.sleep(3000);
		}
	
		@Test(description="",priority = 18)
		@Feature("")
		@Description("")
		public void Uv_Stories_7th_Image() throws InterruptedException {
			scrollToElement(nepal_Press_Page.Uv_Stories_7th_Image);
			parentToSwitch(nepal_Press_Page.Uv_Stories_7th_Image);
		}
	
		@Test(description="",priority = 19)
		@Feature("")
		@Description("")
		public void Uv_Stories_8th_Image() throws InterruptedException {
			parentToSwitch(nepal_Press_Page.Uv_Stories_8th_Image);
		}
	
		@Test(description="",priority = 20)
		@Feature("")
		@Description("")
		public void Uv_Stories_9th_Image() throws InterruptedException {
			parentToSwitch(nepal_Press_Page.Uv_Stories_9th_Image);
		}
	
		@Test(description="",priority = 21)
		@Feature("")
		@Description("")
		public void Uv_Stories_10th_Image() throws InterruptedException {
			scrollToElement(nepal_Press_Page.Uv_Stories_10th_Image);
			parentToSwitch(nepal_Press_Page.Uv_Stories_10th_Image);
		}
	
		@Test(description="",priority = 22)
		@Feature("")
		@Description("")
		public void Uv_Stories_11th_Image() throws InterruptedException {
			nepal_Press_Page.view_More_Button();
			parentToSwitch(nepal_Press_Page.Uv_Stories_11th_Image);
		}
	
		@Test(description="",priority = 23)
		@Feature("")
		@Description("")
		public void Uv_Stories_12th_Image() throws InterruptedException {
			parentToSwitch(nepal_Press_Page.Uv_Stories_12th_Image);
			nepal_Press_Page.view_More_Button();
		}
	
		@Test(description="",priority = 24)
		@Feature("")
		@Description("")
		public void Uv_Stories_13th_Image() throws InterruptedException {
			scrollToElement(nepal_Press_Page.Uv_Stories_13th_Image);
			parentToSwitch(nepal_Press_Page.Uv_Stories_13th_Image);
		}
	
		@Test(description="",priority = 25)
		@Feature("")
		@Description("")
		public void Uv_Stories_14th_Image() throws InterruptedException {
			parentToSwitch(nepal_Press_Page.Uv_Stories_14th_Image);
		}
	
		@Test(description="",priority = 26)
		@Feature("")
		@Description("")
		public void Uv_Stories_15th_Image() throws InterruptedException {
			parentToSwitch(nepal_Press_Page.Uv_Stories_15th_Image);
		}
	
		@Test(description="",priority = 27)
		@Feature("")
		@Description("")
		public void Uv_Stories_16th_Image() throws InterruptedException {
			scrollToElement(nepal_Press_Page.Uv_Stories_16th_Image);
			parentToSwitch(nepal_Press_Page.Uv_Stories_16th_Image);
		}
	
		@Test(description="",priority = 28)
		@Feature("")
		@Description("")
		public void Uv_Stories_17th_Image() throws InterruptedException {
			parentToSwitch(nepal_Press_Page.Uv_Stories_17th_Image);
		}
		
	
		@Test(description="",priority = 32)
		@Feature("")
		@Description("")
		public void Read_More_Button() throws InterruptedException {
			scrollToElement(nepal_Press_Page.Read_More_Button);
			parentToSwitch(nepal_Press_Page.Read_More_Button);
			Thread.sleep(3000);
		}
		
		@Test(description="",priority = 33)
		@Feature("")
		@Description("")
		public void Award_Section() throws InterruptedException {
			JavascriptExecutor js = (JavascriptExecutor)driver;
			js.executeScript("window.scrollBy(450,500)");
			Thread.sleep(3000);
		}
	
		@Test(description="",priority = 34)
		@Feature("")
		@Description("")
		public void Choose_Your_Ride_Button() throws InterruptedException {
			scrollToElement(nepal_Press_Page.Choose_Your_Ride_Button);
			nepal_Press_Page.choose_Your_Ride_Button();
			Thread.sleep(3000);
			navigateback();
			Thread.sleep(3000);
		}

}
