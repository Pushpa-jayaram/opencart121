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
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;

public class BaseClass {

    public  WebDriver driver;
    public Logger logger = LogManager.getLogger(this.getClass());

    public Properties p;

    @Parameters({"os","browser"})
    @BeforeMethod(groups= {"master","sanity"})
  
    public void setUp(String os,@Optional("chrome") String browser) throws IOException {

        // ✅ Fix properties
        p = new Properties();
        FileReader file = new FileReader(System.getProperty("user.dir")
                + "/src/test/resources/config.properties");
        p.load(file);

        logger.info("===== Test Execution Started =====");
        logger.info("Launching browser: " + browser);

        //Setting rempte execution 
        if(p.getProperty("execution_env").equalsIgnoreCase("remote"))
        {
					//setting os
					DesiredCapabilities capabilities = new DesiredCapabilities();
					
					if(os.equalsIgnoreCase("windows")) 
							{
								
								capabilities.setPlatform(Platform.WIN11);
							}
					else if(os.equalsIgnoreCase("mac"))
							{
								
								capabilities.setPlatform(Platform.MAC);
							}
					else 
							{
							System.out.println("no matching os");
							return;
							}
					//setting browser
					
					if(browser.equalsIgnoreCase("chrome"))
						{
							
						capabilities.setBrowserName("chrome");
						}
					else if(browser.equalsIgnoreCase("edge"))
						{
						capabilities.setBrowserName("MicrosoftEdge");
	
						
						}
					else
						{
						System.out.println("no match for browser");
						return;
					}
    
      driver = new RemoteWebDriver(new URL ("http://localhost:4444"),capabilities);
        }
        
        if(p.getProperty("execution_env").equalsIgnoreCase("local"))
        {

            if (browser.equalsIgnoreCase("chrome")) {

            
                driver = new ChromeDriver();

            } else if (browser.equalsIgnoreCase("edge")) {

            	 System.setProperty("webdriver.edge.driver",
            	            "C:\\drivers\\msedgedriver.exe");

            	    EdgeOptions options = new EdgeOptions();
            	    options.addArguments("--remote-allow-origins=*");

            	    driver = new EdgeDriver(options);

            } else {
                System.out.println("Invalid browser");
                return;
            }

            driver.manage().deleteAllCookies();
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
            driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(30));
            driver.manage().window().maximize();

            driver.get(p.getProperty("appURL"));
            logger.info("Application launched successfully");

        }
    }
    public String captureScreen(String testName) {
    	String timestamp = new SimpleDateFormat("yyyyMMddHHmmss").format(new Date());

    	String path = System.getProperty("user.dir") +
    	        "/screenshots/" + testName + "_" + timestamp + ".png";
        

        try {
            TakesScreenshot ts = (TakesScreenshot) driver;
            File src = ts.getScreenshotAs(OutputType.FILE);
            File target = new File(path);
            src.renameTo(target);

        } catch (Exception e) {
            e.printStackTrace();
        }

        return path;
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {

        try {
            if (driver != null) {
                driver.quit();
                logger.info("Browser closed successfully");
            }
        } catch (Exception e) {
            logger.error("Error during teardown: " + e.getMessage());
        }

        logger.info("===== Test Execution Finished =====");
    }

    public String randomString() {
        return RandomStringUtils.randomAlphabetic(5);
    }

    public String randomNum() {
        return RandomStringUtils.randomNumeric(10);
    }

    public String randomAlphaNum() {
        return RandomStringUtils.randomAlphabetic(4)
                + RandomStringUtils.randomNumeric(4) + "@A";
    }
}