package pages;



	

	import org.openqa.selenium.*;
	import org.openqa.selenium.support.FindBy;
	import org.openqa.selenium.support.PageFactory;

	public class HomePage {

	    WebDriver driver;

	    public HomePage(WebDriver driver) {

	        this.driver = driver;

	        PageFactory.initElements(driver, this);
	    }

	    @FindBy(id = "src")
	    WebElement source;

	    @FindBy(id = "dest")
	    WebElement destination;

	    @FindBy(id = "onwardCal")
	    WebElement datePicker;

	    @FindBy(xpath = "//button[text()='Search Buses']")
	    WebElement searchButton;

	    public void enterSource(String src) {

	        source.sendKeys(src);

	        source.sendKeys(Keys.ENTER);
	    }

	    public void enterDestination(String dest) {

	        destination.sendKeys(dest);

	        destination.sendKeys(Keys.ENTER);
	    }

	    public void selectDate() {

	        datePicker.click();

	        driver.findElement(
	                By.xpath("//span[text()='25']"))
	                .click();
	    }

	    public void clickSearch() {

	        searchButton.click();
	    }
	
		

	}


