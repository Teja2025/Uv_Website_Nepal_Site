package nepal_Base_Classes;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;

public class Nepal_Basepage {

public WebDriver driver;
	
	public Nepal_Basepage(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}
	
}
