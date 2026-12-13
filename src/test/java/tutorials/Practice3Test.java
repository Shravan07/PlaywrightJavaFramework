package tutorials;

import com.microsoft.playwright.*;
import com.microsoft.playwright.options.AriaRole;
import org.testng.annotations.Test;
import tests.BaseTest;

import java.nio.file.Paths;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class Practice3Test extends BaseTest {

    @Test(groups = "smoke")
    public void popupValidations(){

        page.navigate("https://rahulshettyacademy.com/AutomationPractice/");
        assertThat(page.getByPlaceholder("Hide/Show Example")).isVisible();
        page.locator("#hide-textbox").click();
        assertThat(page.getByPlaceholder("Hide/Show Example")).isHidden();

        //To Accept the Popup
        page.onDialog(dialog -> dialog.accept());
        page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Alert")).click();
        page.waitForTimeout(2000);

        page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Mouse Hover")).hover();
        page.waitForTimeout(3000);
        //page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("Top")).click();
        FrameLocator framePage = page.frameLocator("#courses-iframe");
        framePage.getByRole(AriaRole.LINK, new FrameLocator.GetByRoleOptions().setName("Learning paths")).click();
        String textCheck = framePage.locator(".inner-box h1").textContent();
        System.out.println(textCheck);
    }


    @Test
    public void screenShot(){
        page.navigate("https://rahulshettyacademy.com/AutomationPractice/");
        //Taking Screenshot at Page Level
        page.screenshot(new Page.ScreenshotOptions().setPath(Paths.get("pageScreenshot1.png")));

        //Taking Screenshot at Locator Level
        Locator displayEditBox = page.getByPlaceholder("Hide/Show Example");
        displayEditBox.screenshot(new Locator.ScreenshotOptions().setPath(Paths.get("locatorScreenshot1.png")));
        page.locator("#hide-textbox").click();
        page.screenshot(new Page.ScreenshotOptions().setPath(Paths.get("pageScreenshot1.png")));
    }

}
