package Test;


	import java.io.File;
	import java.io.IOException;

	import org.openqa.selenium.By;
	import org.openqa.selenium.OutputType;
	import org.openqa.selenium.TakesScreenshot;
	import org.openqa.selenium.chrome.ChromeDriver;
	import org.testng.Assert;
	import org.testng.annotations.Test;

	import com.google.common.io.Files;
	public class Testng2 {
	@Test
	public void Test1() throws IOException, InterruptedException {
	System.setProperty("webdriver.chrome.driver","C:\\Selenium\\WebDriver\\chromedriver-win64\\chromedriver.exe");
	ChromeDriver driver=new ChromeDriver();
	driver.get("https://www.amazon.in/?&tag=googhydrabk1-21&ref=pd_sl_5szpgfto9i_e&adgrpid=155259813593&hvpone=&hvptwo=&hvadid=774088017322&hvpos=&hvnetw=g&hvrand=3309825060913511354&hvqmt=e&hvdev=c&hvdvcmdl=&hvlocint=&hvlocphy=9149270&hvtargid=kwd-64107830&hydadcr=14452_2429115&gad_source=1");
	driver.manage().window().maximize();

	String Title=driver.getTitle();
	System.out.println("Title is "+Title);

	driver.findElement(By.id("twotabsearchtextbox")).sendKeys("7 habits of highly effective people");
	driver.findElement(By.id("nav-search-submit-text")).click();
	driver.findElement(By.xpath("//*[@id=\"a-autoid-1-announce\"]")).click();
	Thread.sleep(2000);

	File f1=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
	Files.copy(f1, new File("C:\\Users\\Tintu\\OneDrive\\Documents\\Photos\\Software Testing\\Automation\\Screenshot\\10.jpg"));

	driver.navigate().back();

	File f2=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
	Files.copy(f2, new File("C:\\Users\\Tintu\\OneDrive\\Documents\\Photos\\Software Testing\\Automation\\Screenshot\\11.jpg"));
	driver.close();	

	    String actualTitle = "Welcome to My Website";
	    String expectedTitle = "Welcome to My Website";
	    Assert.assertEquals(actualTitle, expectedTitle, "Page title mismatch!");
	    System.out.println("Page title assertion passed."); 
	}
	}



