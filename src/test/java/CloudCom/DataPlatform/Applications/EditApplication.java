package CloudCom.DataPlatform.Applications;
import CloudCom.Login.LogIn_Page;
import CloudCom.Login.TestBase_TC;
import org.testng.Assert;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class EditApplication extends TestBase_TC {
    String URL = "https://staging.cloudcom.me/ExcutiveDashboard";
    LogIn_Page login;
    EditApplication_Page App;


    @BeforeTest
    public void SignIn () throws InterruptedException {
        login = new LogIn_Page(driver);
        login.EnterUserName("cloudcomai@gmail.com");
        login.EnterPassword("Test@2025");
        login.ClickRememberMe();
        login.ClickOnLoginButton();
        App = new EditApplication_Page(driver);
        Thread.sleep(20000);
        App.ClickOnDataPlatform();
        App.ClickOnApplication();

    }
    @Test (priority = 1)
    public void AssertOnRequiredFields() throws InterruptedException {
        App = new EditApplication_Page(driver);
        App.ClickOnEdit();
        driver.element().clear(App.TXT_ApplicationName);
        driver.element().clear(App.TXT_Description);
        driver.element().clear(App.TXT_ServiceId);
        driver.element().clear(App.TXT_AccountId);
        driver.element().clear(App.TXT_ShortCode);
        driver.element().clear(App.TXT_UserName);
        driver.element().clear(App.TXT_Password);

        App.ClickOnSubmit();
        driver.element().assertThat(App.Validation_ApplicationName).isVisible().perform();
//        driver.element().assertThat(App.Validation_ApplicationType).isVisible().perform();
        driver.element().assertThat(App.Validation_ServiceId).isVisible().perform();
        driver.element().assertThat(App.Validation_ShortCode).isVisible().perform();
        driver.element().assertThat(App.Validation_UserName).isVisible().perform();
        driver.element().assertThat(App.Validation_AccountId).isVisible().perform();
        driver.element().assertThat(App.Validation_Password).isVisible().perform();

    }
    @Test (priority = 2)
    public void EditeApplicationValid() throws InterruptedException {
        String ExpectedResult = "Muahmed2";
        App = new EditApplication_Page(driver);
        driver.browser().refreshCurrentPage();
        App.ClickOnEdit();
        driver.element().clear(App.TXT_ApplicationName);
        driver.element().clear(App.TXT_Description);
        driver.element().clear(App.TXT_ServiceId);
        driver.element().clear(App.TXT_AccountId);
        driver.element().clear(App.TXT_ShortCode);
        driver.element().clear(App.TXT_UserName);
        driver.element().clear(App.TXT_Password);
        App.EnterApplicationName(ExpectedResult);
        App.EnterDescription("mabsdhhgfduygsyuyhbfycusb");
        App.EnterServiceID("5465");
        App.EnterAccountID("6566");
        App.EnterShortCode("4");
        App.EnterUserName("cloudcomai@gmail.com");
        App.EnterPassword("Test@2025");
//        App.ClickOnActive();
        App.ClickOnSubmit();
        String ActualResult = driver.element().getText(App.AssertName);
        Assert.assertEquals(ExpectedResult,ActualResult,"True Edition");
    }


}