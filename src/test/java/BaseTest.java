import Utils.ExcelFileManger;
import Utils.JSONFileManager;
import driver_factory.DriverFactory;
import org.example.LogInPage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.DataProvider;

import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

public class BaseTest {
    WebDriver driver;
    protected LogInPage logInPage ;
    public JSONFileManager jsonFileManager;
    public ExcelFileManger excelFileManger;

    @BeforeClass
    public void setup()
    {
        //ChromeOptions o = new ChromeOptions();
        // o.addArguments("--incognito");
        //Map<String,Object> prefs = new HashMap<>();
        //prefs.put("profile.password_manager_leak_detection",false);
        //o.setExperimentalOption("prefs",prefs);
        driver = DriverFactory.getWebDriver("fiox");
        //driver = new ChromeDriver(o);
        jsonFileManager =new JSONFileManager("src/main/resources/Credential.json");
        excelFileManger = new ExcelFileManger("src/main/resources/Products.xlsx","sheet1");

    }

    @DataProvider (name = "Checkout")
    public static Object [][] CheckoutTestdata()
    {
        return new Object [][]
                {
                        { "Ahmed" , "Tarek" , "123"},
                        { "Mohamed" , "Khalid" , "123"}

                };
    }
    @DataProvider( name = "Login_TestData")
    public static Object [][] Test_data()
    {
        return new Object[][]
                {
                        { "standard_user" , "secret_sauce"}
                };
    }

    @DataProvider ( name = "Invalid_Login_TestData")
    public static Object [][] Invalid_Test_data()
    {
        return new Object[][]
                {
                        { " standard_user" , "secret_sau"},
                        { " standard_u" , "secret_sauce"},
                        { " standard_er" , "secretuce"},
                };


    }

    @AfterClass
    public void teardown()
    {
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(70));
        //driver.close();
    }
}
