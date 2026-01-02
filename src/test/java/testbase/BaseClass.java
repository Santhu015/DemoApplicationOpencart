package testbase;

import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.net.URL;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;
import java.util.Properties;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.Platform;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;

public class BaseClass {

	private static ThreadLocal<WebDriver> tdriver = new ThreadLocal<WebDriver>();

	public WebDriver driver;
	public Properties p;

	public void setDriver(WebDriver driver) {
		tdriver.set(driver);
	}

	public WebDriver getDriver() {
		return tdriver.get();
	}

	@BeforeClass(groups = { "sanity", "regression", "datadriven", "master" })
	@Parameters({ "os", "browser" })
	public void setup(String os, String br) throws IOException {

		FileReader file = new FileReader("./src/test/resources/config.properties");
		p = new Properties();
		p.load(file);

		if (p.getProperty("execution_env").equalsIgnoreCase("remote")) {

			DesiredCapabilities capabilities = new DesiredCapabilities();

			if (os.equalsIgnoreCase("windows")) {
				capabilities.setPlatform(Platform.WIN10);
			} else if (os.equalsIgnoreCase("linux")) {
				capabilities.setPlatform(Platform.LINUX);
			} else if (os.equalsIgnoreCase("mac")) {
				capabilities.setPlatform(Platform.MAC);
			} else {
				System.out.println("Invalid Operating System");
				return;
			}

			switch (br.toLowerCase()) {
			case "chrome":
				capabilities.setBrowserName("chrome");
				break;
			case "edge":
				capabilities.setBrowserName("MicrosoftEdge");
				break;
			case "firefox":
				capabilities.setBrowserName("firefox");
				break;
			default:
				System.out.println("Invalid Browser");
				return;
			}

			
			driver = new RemoteWebDriver(new URL("http://LocalHost:4444/wd/hub"), capabilities);
			setDriver(driver);

		}

		if (p.getProperty("execution_env").equalsIgnoreCase("local")) {

			switch (br.toLowerCase()) {
			case "chrome":
				driver = new ChromeDriver();
				setDriver(driver);
				break;
			case "edge":
				driver = new EdgeDriver();
				setDriver(driver);
				break;
			case "firefox":
				driver = new FirefoxDriver();
				setDriver(driver);
				break;
			default:
				System.out.println("Invalid browser");
				return;
			}

		}

		getDriver().manage().window().maximize();
		getDriver().manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		getDriver().get(p.getProperty("appurl"));

	}

	@AfterClass(groups = { "sanity", "regression", "datadriven", "master" })
	public void teardown() {
		getDriver().quit();
	}

	public String Capturescreenshot(String tname) {

		String timestamp = new SimpleDateFormat("YYYY.MM.dd.HH.MM.ss").format(new Date());

		String targetfilepath = System.getProperty("user.dir") + "/screenshots/" + tname + timestamp + ".png";

		File targetfile = new File(targetfilepath);

		TakesScreenshot ts = (TakesScreenshot) getDriver();

		File sourecefile = ts.getScreenshotAs(OutputType.FILE);

		sourecefile.renameTo(targetfile);
		return targetfilepath;

	}

}
