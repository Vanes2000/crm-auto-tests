package crm.tests;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.WebDriverRunner;
import crm.adapters.pages.PersonalPage;
import crm.adapters.pages.notifications.CheckNotification;
import crm.preset.api.account.AccountApiClient;
import crm.preset.api.account.dto.RequestBodyFactory;
import crm.preset.generator.account.AccountPresetGenerator;
import crm.preset.lifecycle.PresetLifecycle;
import crm.precondition.PreconditionTestPersonal;
import crm.preset.lifecycle.PresetTestListener;
import crm.preset.registry.PresetRegistry;
import crm.utils.LoginHelper;
import org.openqa.selenium.Keys;
import org.openqa.selenium.interactions.Actions;
import org.testng.ITestContext;
import org.testng.annotations.*;

import static com.codeborne.selenide.Selenide.open;

@Listeners(PresetTestListener.class)
public class BasedTest {

	PresetLifecycle presetLifecycle = new PresetLifecycle();

	protected LoginHelper loginHelper;

	CheckNotification checkNotification = new CheckNotification();
	PreconditionTestPersonal preconditions = new PreconditionTestPersonal();
	PersonalPage.EmployeeErrorDataForm employeeErrorDataForm = new PersonalPage.EmployeeErrorDataForm();
	PersonalPage.EmployeeColorIndicatorLocators employeeColorIndicatorLocators = new PersonalPage.EmployeeColorIndicatorLocators();
	PersonalPage.EmployeeDataForm employeeDataForm = new PersonalPage.EmployeeDataForm();
	PersonalPage.EmployeeDocumentsForm employeeDocumentsForm = new PersonalPage.EmployeeDocumentsForm();

	@BeforeClass
	public void initLoginHelper(ITestContext ctx) {
		PresetRegistry registry = (PresetRegistry) ctx.getAttribute("presetRegistry");
		if (registry == null) throw new IllegalStateException("registry не был найден в ITestContext");
		AccountApiClient apiClient = new AccountApiClient();
		RequestBodyFactory factory = new RequestBodyFactory();
		AccountPresetGenerator generator = new AccountPresetGenerator(apiClient, registry, factory);
		this.loginHelper = new LoginHelper(generator, registry);
	}

	@AfterMethod
	public void closeForm( ) {
		Actions actions = new Actions(WebDriverRunner.getWebDriver());
		actions.sendKeys(Keys.ESCAPE).perform();
	}

	public static String URL_BASE = "https://crm-4.stand.personal-crm.ru";

	@BeforeClass
	public void setUp( ) {
		open("/login");
	}

	@BeforeTest
	public void globalSetUp( ) {
		Configuration.browser = "chrome";
		Configuration.browserSize = "1920x1080";
		Configuration.timeout = 10_000;
		Configuration.pageLoadTimeout = 60_000;
		Configuration.baseUrl = URL_BASE;
	}

	@AfterSuite
	public void tearDown( ) {
		Selenide.closeWebDriver();
	}

}