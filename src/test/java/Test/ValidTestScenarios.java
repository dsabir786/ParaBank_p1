package Test;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

import Page.Page1;

public class ValidTestScenarios extends TestBase {

	@Test
	void Register_Test(){
		Page1 pb = new Page1();

		WebElement element =driver.findElement(By.linkText("Register"));
		pb.Click(element);		
		driver.findElement(By.id("customer.firstName")).sendKeys("John");
		driver.findElement(By.id("customer.lastName")).sendKeys("wick");
		driver.findElement(By.id("customer.address.street")).sendKeys("#6775, 2Block");
		WebElement element1 =driver.findElement(By.name("customer.address.city"));
		pb.type(element1, "cht");
		driver.findElement(By.id("customer.address.state")).sendKeys("Newyork");
		driver.findElement(By.cssSelector("input[id=\"customer.address.zipCode\"]")).sendKeys("7867860");
		driver.findElement(By.cssSelector("input[name=\"customer.phoneNumber\"]")).sendKeys("9087654435");
		driver.findElement(By.xpath("//input[@name=\"customer.ssn\"]")).sendKeys("786786");
		driver.findElement(By.xpath("//input[@name=\"customer.username\"]")).sendKeys("jw007");
		driver.findElement(By.name("customer.password")).sendKeys("jw@786");
		driver.findElement(By.id("repeatedPassword")).sendKeys("jw@786");
		List<WebElement> sub =driver.findElements(By.cssSelector("input[class=\"button\"]"));
		for(WebElement i:sub) {
			System.out.println(i.getText());
		}
		driver.findElement(By.xpath("(//input[@class=\"button\"])[2]")).click();
	}
	@Test
	void Login_Test() {
		driver.findElement(By.name("username")).sendKeys("jw007");
		driver.findElement(By.name("password")).sendKeys("jw@786");
		driver.findElement(By.xpath("(//input[@class=\"button\"])[1]")).click();
	}
	@Test
	void Contact_Test() {
		driver.findElement(By.xpath("//a[contains(text(),'contact')]")).click();
		JavascriptExecutor js = (JavascriptExecutor)driver;
		js.executeScript("window.scrollBy(0,500)");
		Page1 pb = new Page1();
		WebElement element=driver.findElement(By.id("name"));
		pb.type(element, "shabirkhan");
		driver.findElement(By.id("email")).sendKeys("khan@gmail.com");
		driver.findElement(By.cssSelector("input[name=\"phone\"]")).sendKeys("5557678678");
		WebElement msg=driver.findElement(By.xpath("//textarea[@name=\"message\"]"));
		pb.type(msg, "hi i am shabir khan i have 2 years manual experience and 1 year in automation hands on Experience in deloitte");
		//driver.findElement(By.xpath("(//input[@class=\"button\"])[2]")).click();
		
		//https://thinking-tester-contact-list.herokuapp.com/login 
	}
	
}
