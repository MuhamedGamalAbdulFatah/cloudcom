package CloudCom.DataPlatform.Applications;

//import PreferAirline.PreferAirLine;
import com.shaft.driver.SHAFT;
import org.openqa.selenium.By;
import org.testng.asserts.SoftAssert;

public class DeleteApplication_Page {
    SHAFT.GUI.WebDriver driver;
    private final SoftAssert softAssert;
    public DeleteApplication_Page(SHAFT.GUI.WebDriver driver) {
        this.driver = driver;
        this.softAssert = new SoftAssert();
    }


    final By BTN_Delete = By.xpath("(//i[@class=\"bx bx-trash\"])[1]");
    final By BTN_CancelDeletion = By.xpath("//button[@class=\"swal2-cancel btn btn-cancel-alert\"]");
    final By BTN_ApproveDelete = By.xpath("//button[@class=\"swal2-confirm btn btn-danger-alert me-3\"]");
    final By BTN_DataPlatform = By.xpath("(//a[@href=\"javascript:void(0)\"])[4]");
    final By BTN_Applications = By.xpath("//div[@data-i18n=\"Applications\"]");
    final By BTN_Add = By.xpath("//button[@class=\"dt-button add-new btn btn-primary\"]");
    final By TXT_ApplicationName = By.xpath("//input[@id=\"add-application-name\"]");
    final By Validation_ApplicationName = By.xpath("//div[@data-field=\"ApplicationName\"]");
    final By LST_ApplicationType = By.xpath("//span[@class=\"select2-selection__rendered\"]");
    final By Validation_ApplicationType = By.xpath("//div[@data-field=\"ApplicationTypeId\"]");
    final By TXT_AppSource = By.xpath("//input[@id=\"add-application-source\"]");
    final By TXT_Description = By.xpath("//textarea[@id=\"add-application-desc\"]");
    final By TXT_ServiceId = By.xpath("//input[@id=\"add-service-Id\"]");
    final By Validation_ServiceId = By.xpath("//div[@data-field=\"ServiceId\"]");
    final By TXT_AccountId = By.xpath("//input[@id=\"add-account-Id\"]");
    final By Validation_AccountId = By.xpath("//div[@data-field=\"MtAccountId\"]");
    final By TXT_ShortCode = By.xpath("//input[@id=\"add-Short-Code\"]");
    final By Validation_ShortCode = By.xpath("//div[@data-field=\"ShortCode\"]");
    final By TXT_UserName = By.xpath("//input[@id=\"add-user-Name\"]");
    final By Validation_UserName = By.xpath("//div[@data-field=\"UserName\"]");
    final By TXT_Password = By.xpath("//input[@id=\"add-password\"]");
    final By Validation_Password = By.xpath("//div[@data-field=\"password\"]");
    final By BTN_Active = By.xpath("//input[@name=\"ApplicationActive\"]");
    final By BTN_Submit = By.xpath("//button[@id=\"btnAddUpdateApplication\"]");
    final By BTN_Cancel = By.xpath("//button[@id=\"btnCancelAddingNewApplication\"]");
    final By AssertName = By.xpath("(//span[@class=\"fw-semibold\"])[1]");


    public DeleteApplication_Page ClickOnDataPlatform (){
        driver.element().click(BTN_DataPlatform);
        return this;
    }
    public DeleteApplication_Page ClickOnApplication (){
        driver.element().click(BTN_Applications);
        return this;
    }
    public DeleteApplication_Page ClickOnAdd (){
        driver.element().click(BTN_Add);
        return this;
    }
    public DeleteApplication_Page EnterApplicationName (String S) {
        driver.element().type(TXT_ApplicationName, S);
        return this;
    }
    public DeleteApplication_Page EnterAppSource (String S) {
        driver.element().type(TXT_AppSource, S);
        return this;
    }
    public DeleteApplication_Page EnterDescription (String S){
        driver.element().type(TXT_Description,S);
        return this;
    }
    public DeleteApplication_Page EnterServiceID (String S){
        driver.element().type(TXT_ServiceId,S);
        return this;
    }
    public DeleteApplication_Page EnterAccountID (String S){
        driver.element().type(TXT_AccountId,S);
        return this;
    }
    public DeleteApplication_Page EnterShortCode (String S){
        driver.element().type(TXT_ShortCode,S);
        return this;
    }
    public DeleteApplication_Page EnterUserName (String S){
        driver.element().type(TXT_UserName,S);
        return this;
    }
    public DeleteApplication_Page EnterPassword (String S){
        driver.element().type(TXT_Password,S);
        return this;
    }
    public DeleteApplication_Page ClickOnActive (){
        driver.element().click(BTN_Active);
        return this;
    }
    public DeleteApplication_Page ClickOnSubmit (){
        driver.element().click(BTN_Submit);
        return this;
    }
    public DeleteApplication_Page ClickOnDeleteButton (){
        driver.element().click(BTN_Delete);
        return this;
    }
    public DeleteApplication_Page ClickOnCancel (){
        driver.element().click(BTN_CancelDeletion);
        return this;
    }
    public DeleteApplication_Page ClickOnApproveDeletion (){
        driver.element().click(BTN_ApproveDelete);
        return this;
    }
    public DeleteApplication_Page ChooseTypeOfApplication (String S){
        driver.element().click(LST_ApplicationType);
        final By ClickingOnList = By.xpath("/html/body/div[2]/div[1]/div/div/div[1]/div[3]/div[2]/form/div[2]" +
                "/div[1]/span[2]/span/span[2]/ul/li["+S+"]");
        driver.element().click(ClickingOnList);
    return this;
    }
}