import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class create_xpath {

	WebDriver driver;
	
	@Before
	
	public void setup() {
		driver=new ChromeDriver();
		driver.manage().window().maximize();
		}
	
	@Test
	
	public void navigatetowallpaper() throws InterruptedException {
		driver.get("https://www.wallpaperflare.com/");
		Thread.sleep(4000);
		driver.findElement(By.xpath("/html/body/header/div/div/div/form/input[1]")).click();
		driver.findElement(By.xpath("/html/body/header/div/div/div/form/input[1]")).sendKeys("Intersteller 4k");
	}
	
	}


