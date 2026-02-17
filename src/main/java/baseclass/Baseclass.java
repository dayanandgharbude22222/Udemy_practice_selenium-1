package baseclass;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import io.github.bonigarcia.wdm.WebDriverManager;

public class Baseclass {
    public WebDriver driver;

    public void initialize() {
        // Use WebDriverManager to setup EdgeDriver
        WebDriverManager.edgedriver().setup();

        EdgeOptions ops = new EdgeOptions();
        // Add any desired options here

        // Create EdgeDriver instance with options
        driver = new EdgeDriver(ops);

//        driver.get("https://erphorizon.com/company/projv2sept/index.php?r=site%2Flogin");
        
        driver.get("https://www.erphorizon.com/company/projv3may/index.php?r=site%2Flogin");
        
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
    }
}