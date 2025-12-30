package CloudCom.DataPlatform.Applications;
import CloudCom.Login.LogIn_Page;
import CloudCom.Login.TestBase_TC;
import com.shaft.driver.SHAFT;
import org.apache.commons.math3.analysis.function.Exp;
import org.testng.Assert;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class DeleteApplication extends TestBase_TC {
    String URL = "https://staging.cloudcom.me/ExcutiveDashboard";
    LogIn_Page login;
    DeleteApplication_Page App;


    @BeforeTest
    public void SignIn () throws InterruptedException {
        login = new LogIn_Page(driver);
        login.EnterUserName("cloudcomai@gmail.com");
        login.EnterPassword("Test@2025");
        login.ClickRememberMe();
        login.ClickOnLoginButton();
        App = new DeleteApplication_Page(driver);
        App.ClickOnDataPlatform();
        App.ClickOnApplication();

    }
    @Test (priority = 1)
    public void VerifyThatCancelButtonIsWorkingSuccessfully() throws InterruptedException {
        String ExpectedResult = "Muahmed4";
        App = new DeleteApplication_Page(driver);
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
        App.ClickOnDeleteButton();
        App.ClickOnCancel();
        Assert.assertEquals(ExpectedResult,ActualResult,"True Creation");
    }


    @Test (priority = 2)
    public void VerifyThatConfirmDeletionIsWorkingSuccessfully() throws InterruptedException {
        String ExpectedResult = "Muahmed5";
        App = new DeleteApplication_Page(driver);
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
        App.ClickOnDeleteButton();
        App.ClickOnApproveDeletion();
        Thread.sleep(5000);
        SHAFT.Validations.assertThat()
                .object(ActualResult)
                .isEqualTo(ExpectedResult)
                .perform();
    }


}