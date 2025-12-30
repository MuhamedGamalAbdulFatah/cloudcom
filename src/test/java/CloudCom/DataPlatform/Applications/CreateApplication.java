package CloudCom.DataPlatform.Applications;
import CloudCom.Login.LogIn_Page;
import CloudCom.Login.TestBase_TC;
import io.cucumber.java.bs.A;
import org.testng.Assert;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class CreateApplication extends TestBase_TC {
    String URL = "https://staging.cloudcom.me/ExcutiveDashboard";
    LogIn_Page login;
    CreateApplication_Page App;


    @BeforeTest
    public void SignIn () throws InterruptedException {
        login = new LogIn_Page(driver);
        login.EnterUserName("cloudcomai@gmail.com");
        login.EnterPassword("Test@2025");
        login.ClickRememberMe();
        login.ClickOnLoginButton();
        App = new CreateApplication_Page(driver);
        App.ClickOnDataPlatform();
        App.ClickOnApplication();

    }
    @Test (priority = 1)
    public void AssertOnRequiredFields() throws InterruptedException {
        App = new CreateApplication_Page(driver);
        App.ClickOnAdd();
        App.ClickOnSubmit();
        driver.element().assertThat(App.Validation_ApplicationName).isVisible().perform();
        driver.element().assertThat(App.Validation_ApplicationType).isVisible().perform();
        driver.element().assertThat(App.Validation_ServiceId).isVisible().perform();
        driver.element().assertThat(App.Validation_ShortCode).isVisible().perform();
        driver.element().assertThat(App.Validation_UserName).isVisible().perform();
        driver.element().assertThat(App.Validation_AccountId).isVisible().perform();
        driver.element().assertThat(App.Validation_Password).isVisible().perform();

    }
    @Test (priority = 2)
    public void CreateApplicationValid() throws InterruptedException {
        String ExpectedResult = "Muahmed1";
        App = new CreateApplication_Page(driver);
        driver.browser().refreshCurrentPage();
        App.ClickOnAdd();
        App.EnterApplicationName(ExpectedResult);
        //Choose 1=webapp , 2=androidapp , 3=iosapp , 4=shopify
        App.ChooseTypeOfApplication("1");
        App.EnterAppSource("https://www.linkedin.com");
        App.EnterDescription("mabsdhhgfduygsyuyhbfycusb");
        App.EnterServiceID("5465");
        App.EnterAccountID("6566");
        App.EnterShortCode("4");
        App.EnterUserName("cloudcomai@gmail.com");
        App.EnterPassword("Test@2025");
//        App.ClickOnActive();
        App.ClickOnSubmit();
        String ActualResult = driver.element().getText(App.AssertName);
        Assert.assertEquals(ExpectedResult,ActualResult,"True Creation");
    }


}