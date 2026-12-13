package tutorials;

import com.microsoft.playwright.*;
import com.microsoft.playwright.options.AriaRole;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import tests.BaseTest;

import java.nio.file.Paths;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class Practice2Test extends BaseTest {

    BrowserContext context;

    @BeforeMethod(alwaysRun = true)
    public void setUpContext(){
        context = browser.newContext();

        context.tracing().start(new Tracing.StartOptions()
                .setScreenshots(true)
                .setSnapshots(true));

        page = context.newPage();
        page.navigate("https://rahulshettyacademy.com/loginpagePractise/");
    }

    @Test
    public void childWindowHandler(){
        Locator blinkingText = page.locator(".blinkingText");
        Page newPage = context.waitForPage(()-> blinkingText.first().click());
        newPage.waitForLoadState();
        String childText = newPage.locator(".red").textContent();
        String emailId = childText.split("at ")[1].split(" ")[0];
        System.out.println(emailId);

        page.getByLabel("Username:").fill(emailId);
        page.getByLabel("Password:").fill("Password:");
        //page.waitForTimeout(3000);

    }


    @Test(groups = "smoke")
    public void UIControls(){
        Locator userRdBtn = page.getByRole(AriaRole.RADIO, new Page.GetByRoleOptions().setName("user"));
        userRdBtn.click();
        page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Okay")).click();
        //Assert.assertTrue(userRdBtn.isChecked());
        assertThat(userRdBtn).isChecked();
        Locator checkBoxTerms = page.getByRole(AriaRole.CHECKBOX, new Page.GetByRoleOptions().setName("I Agree to the terms and conditions"));
        checkBoxTerms.check();
        assertThat(checkBoxTerms).isChecked();
        page.getByRole(AriaRole.COMBOBOX).selectOption("Teacher");





    }


    @AfterMethod(alwaysRun = true)
    public void tearDown(){
        context.tracing().stop(new Tracing.StopOptions()
                .setPath(Paths.get("trace.zip")));
    }

}
