import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.Assert;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class AlertTest {

    WebDriver driver;

    @Parameters("browser")
    @Test
    public void alertDemo(String browser) throws Exception {

        if(browser.equalsIgnoreCase("chrome")) {
            driver = new ChromeDriver();
        }
        else if(browser.equalsIgnoreCase("edge")) {
            driver = new EdgeDriver();
        }

        driver.manage().window().maximize();

        driver.get("https://the-internet.herokuapp.com/javascript_alerts");

        driver.findElement(By.xpath("//button[@onclick='jsAlert()']")).click();

        Alert a1 = driver.switchTo().alert();
        a1.accept();

        String result1 = driver.findElement(By.id("result1")).getText();
        Assert.assertEquals(result1, "You successfully clicked an alert");

        driver.findElement(By.xpath("//button[@onclick='jsConfirm()']")).click();

        Alert a2 = driver.switchTo().alert();
        a2.accept();

        String result2 = driver.findElement(By.id("result2")).getText();
        Assert.assertEquals(result2, "You clicked: Ok");

        driver.findElement(By.xpath("//button[@onclick='jsPrompt()']")).click();

        Alert a3 = driver.switchTo().alert();
        a3.sendKeys("Souvik");
        a3.accept();

        String result3 = driver.findElement(By.id("result2")).getText();
        Assert.assertEquals(result3, "You entered: Souvik");

        driver.quit();
    }
}
