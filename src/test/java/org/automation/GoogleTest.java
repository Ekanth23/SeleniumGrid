package org.automation;

import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.Test;

public class GoogleTest {
	
	
	@Test
	public void homePageCheck() throws MalformedURLException, URISyntaxException
	{
		DesiredCapabilities caps = new  DesiredCapabilities();
		caps.setBrowserName("chrome");
//		caps.setCapability(CapabilityType.ACCEPT_INSECURE_CERTS, true);
	
		
		WebDriver driver = new RemoteWebDriver(new URI("http://localhost:4444").toURL(), caps);
		driver.get("https://www.google.com/");
		System.out.println(driver.getTitle());
		driver.findElement(By.name("q")).sendKeys("Ekanth"); 
		driver.quit();
		
	}

}
