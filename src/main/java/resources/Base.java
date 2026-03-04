package resources;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Base {
	protected WebDriver driver;
	public Properties prop;   
public WebDriver intializeDriver() throws IOException {
	 prop =new Properties();
	String proPath =System.getProperty("user.dir")+"\\src\\main\\java\\resources\\data.properties";
	FileInputStream fis =new FileInputStream(proPath);
	prop.load(fis);
	String browser =prop.getProperty("browser"); 
	if(browser.equalsIgnoreCase("chrome")) {
		WebDriverManager.chromedriver().setup();
		 driver =new ChromeDriver();
	}
	else if(browser.equalsIgnoreCase("firefox")) {
		WebDriverManager.firefoxdriver().setup();
		driver=new FirefoxDriver();
	}
	driver.manage().window().maximize(); 
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
	return driver;
}
}
