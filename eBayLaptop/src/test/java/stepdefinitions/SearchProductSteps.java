package stepdefinitions;

    import io.cucumber.java.en.*;
	import org.openqa.selenium.By;
	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.chrome.ChromeDriver;
	import org.testng.Assert;

	public class SearchProductSteps {

	    public static WebDriver driver;

	    @Given("user is on the home page")
	    public void user_is_on_home_page() {
	        driver = new ChromeDriver();
	        driver.manage().window().maximize();
	        driver.get("https://www.ebay.com/?msockid=22bc0b0f345d68162be11da435c469df");
	    }

	    @When("user searches for product {string}")
	    public void user_searches_for_product(String Laptop) {
	    	
	        driver.findElement(By.xpath("//input[@placeholder='Search for anything']")).sendKeys(Laptop);
	        driver.findElement(By.xpath("//button[@role='button' and @value='Search']")).click();
	    }

	    @Then("search results should display products related to {string}")
	    public void search_results_should_display_products_related_to(String Laptop) {
	        String pageTitle = driver.getTitle();
	        Assert.assertTrue(pageTitle.contains(Laptop));
	        System.out.println(pageTitle);
	        driver.quit();
	    
	    }

}