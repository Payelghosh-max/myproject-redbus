package base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class BaseClass {

	
		
		 public WebDriver driver;

		    @BeforeMethod
		    public void setup() {
		    
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.redbus.in");
		driver.manage().window().maximize();

	}
		    
	
		    @AfterMethod
		    public void tearDown() {

		        if(driver != null) {

		            driver.quit();
		        }
		    }    

}
	

