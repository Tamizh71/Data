


import java.time.Duration;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Booktopia {
	public static void main(String[] args) {
		// Set ChromeDriver path
		System.setProperty("webdriver.chrome.drive","C:\\Users\\tamiz\\eclipse-workspace\\Mywebsite\\Driver\\chromedriver.exe");
	    // Launch Browser
		WebDriver driver =new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofMinutes(5));
		// Open Booktopia website
		driver.get("https://www.booktopia.com.au/");
		// Verify Page Title
		String title = driver.getTitle();
		System.out.println("Page Title: " + title);
		// Verify Search book (using INPUT tag)
		WebElement searchBox = driver.findElement(By.tagName("input"));
		searchBox.sendKeys("Harry Potter");
		// Verify Click Search button (using BUTTON tag)
		WebElement searchButton = driver.findElement(By.tagName("button"));
		searchButton.click();
		// Verify Select first product (using A tag)
	    List<WebElement> productLinks = driver.findElements(By.tagName("a"));
	    productLinks.get(1).click();
	   // Validate product title (using H1 tag)
	    WebElement productTitle = driver.findElement(By.tagName("h1"));
	    System.out.println("Book Name: " + productTitle.getText());
	    driver.quit();

		 
	}

}
