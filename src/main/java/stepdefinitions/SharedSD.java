package stepdefinitions;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.ResourceBundle;

public class SharedSD {
    static WebDriver driver;
    ResourceBundle rb = ResourceBundle.getBundle("config");

    @Before
    public void openUrl()
    {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get(rb.getString("url"));
    }


    @After
    public void closeBrowser()
    {
       //  driver.quit();
    }

  public static WebDriver getDriver()
  {
      return driver;
  }
}
