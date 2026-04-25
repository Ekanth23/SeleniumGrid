package org.automation;

import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.remote.CapabilityType;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.Test;

public class RSATest {
	
	
	@Test
	public void homePageCheck() throws MalformedURLException, URISyntaxException
	{
		DesiredCapabilities caps = new  DesiredCapabilities();
	
//		caps.setCapability(CapabilityType.ACCEPT_INSECURE_CERTS, true);
		caps.setCapability(CapabilityType.BROWSER_NAME, "firefox");
	
		
		WebDriver driver = new RemoteWebDriver(new URI("http://localhost:4444").toURL(), caps);
		driver.get("https://rahulshettyacademy.com/");
		System.out.println(driver.getTitle());
		driver.quit();
		
	}

}
