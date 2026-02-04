package testBase;

import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.net.URL;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;
import java.util.Properties;

import org.apache.commons.lang3.RandomStringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.Platform;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;

public class BaseClass {

public static WebDriver driver;
public Logger logger;		// import 'Logger' (org.apache.logging.log4j)
public Properties p;

	
	@BeforeClass(groups= {"Sanity","Regression","Master","Datadriven"})
	@Parameters({"os", "browser"})		//import 'Parameters' (org.testng.annotations)
	public void setup(String os, String br) throws IOException
	{
		FileReader file =new FileReader(".//src//test//resources//config.properties");
		p=new Properties();
		p.load(file);
		
		
		logger=LogManager.getLogger(this.getClass());	//import 'LogManager' (org.apache.logging.log4j)
		
		
		if(p.getProperty("execution_env").equalsIgnoreCase("remote"))
		{
			DesiredCapabilities cap = new DesiredCapabilities();
			
			//os
			if(os.equalsIgnoreCase("Windows"))
			{
				cap.setPlatform(Platform.WIN10);
			}
			else if(os.equalsIgnoreCase("linux"))
			{
				cap.setPlatform(Platform.LINUX);
			}
			else if(os.equalsIgnoreCase("Mac"))
			{
				cap.setPlatform(Platform.MAC);
			}
			else
			{
				System.out.println("No matching os");
				return;
			}
			
			//browser
			switch(br.toLowerCase())
			{
			case "chrome": cap.setBrowserName("chrome"); break;
			case "edge": cap.setBrowserName("MicrosoftEdge"); break;
			case "firefox": cap.setBrowserName("firefox");break;
			default: System.out.println("no matching browser");return;
			}
			
			driver=new RemoteWebDriver(new URL("http://localhost:4444/wd/hub"), cap);
			
		}


		
		 
		
		if(p.getProperty("execution_env").equalsIgnoreCase("local"))
		{
			switch(br.toLowerCase())
			{
			case "chrome" : driver=new ChromeDriver();break;
			case "edge" : driver=new EdgeDriver(); break;
			case "firefox" : driver=new FirefoxDriver();break;
			default : System.out.println("Invalid browser name ...");return;	//exit from the whole test
			}
		}
		
		
		
		
		driver.manage().deleteAllCookies();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	
		//driver.get("https://tutorialsninja.com/demo/");	//"http://localhost/opencart/upload/index.php"
		driver.get(p.getProperty("appUrl"));	//Reading url frome properties file.
		driver.manage().window().maximize();
	}
	
	@AfterClass(groups= {"Sanity","Regression","Master","Datadriven"})
	public void tearDown()
	{
		driver.quit();
	}
	
	//Generating random data	
	/*	
	public String randomString()
		{
			String generatedstring=RandomStringUtils.randomAlphabetic(5);
			return generatedstring;
		}	*/
		
		
		public String randomString() 
		{
		    return RandomStringUtils.randomAlphabetic(5);
		}

		
		
		
		public String randomnumber()
		{
			String generatednumb=RandomStringUtils.randomNumeric(10);
			return generatednumb;
			
		}
		
		public String randomalphanumeric()
		{
			String generatedalphnum=RandomStringUtils.randomAlphanumeric(6);
			return ("@"+generatedalphnum);
		}
		/*
		public String randomalphanumeric()
		{
			String generatedstring=RandomStringUtils.randomAlphabetic(5);
			String generatednumb=RandomStringUtils.randomNumeric(10);
			return (generatedstring+"@"+generatednumb);
		}*/
		
		public String captureScreen(String tname) {
			
			String timeStamp=new SimpleDateFormat("yyyyMMddhhmmss").format(new Date());	//time stamp
			
			TakesScreenshot takeScreenshot = (TakesScreenshot) driver;
			File sourceFile = takeScreenshot.getScreenshotAs(OutputType.FILE);
		
			String targetFilePath = System.getProperty("user.dir")+".\\screenshots\\"+ tname +"_"+timeStamp+".png";
			File targetFile = new File(targetFilePath);
			
			sourceFile.renameTo(targetFile);
			return targetFilePath;
		
		}
	
	
}
