package tutorials;

import com.microsoft.playwright.*;
import com.microsoft.playwright.assertions.LocatorAssertions;
import com.microsoft.playwright.assertions.PlaywrightAssertions;
import com.microsoft.playwright.options.AriaRole;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class Practice1_Copy {
    //Global Variables
    Playwright playwright;
    Browser browser;
    Page page;


    @BeforeMethod
    public void setUp() {
        playwright = Playwright.create();
        //To run on Chromium Engine (others are firefox and webkit)
        browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
        //To run on Local Chrome Browser
        //Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setChannel("chrome").setHeadless(false));
        page = browser.newPage();
        page.navigate("https://eventhub.rahulshettyacademy.com/login");
        PlaywrightAssertions.setDefaultAssertionTimeout(7000);  //Overriding the default Wait Time
    }


    @Test(description = "Create Event, Book and Verify")
    public void demoTest(){
        System.out.println(page.title());
        assertThat(page).hasTitle("EventHub — Discover & Book Events");
        //Login
        page.getByPlaceholder("you@email.com").fill("shashibs07@gmail.com");
        page.getByLabel("Password").fill("Shashibs@07");
        page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Sign In")).click();

        Locator eventLink = page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("Browse Events →"));
        assertThat(eventLink).isVisible();

        //Step1: Navigate to New Event page and Fill-in the details & Create Event
        page.navigate("https://eventhub.rahulshettyacademy.com/admin/events");
        //page.locator("#event-title-input").fill("QA Summit Shashi");
        page.locator("#event-title-input").fill("QA Summit Shashi", new Locator.FillOptions().setTimeout(3000));
        page.locator("#admin-event-form textarea").fill("QA Summit Descpr1");  ////CSS child tagname
        page.getByLabel("Category").selectOption("Concert");
        page.getByLabel("city").fill("Bengaluru");
        page.getByLabel("Venue").fill("Bengaluru City");
        page.getByLabel("Event Date & Time").fill("2026-12-23T19:41");
        page.getByLabel("Price ($)").fill("500");
        page.getByLabel("Total Seats").fill("150");
        //page.locator("#add-event-btn").click();
        page.locator("#add-event-btn").click(new Locator.ClickOptions().setTimeout(3000));
        assertThat(page.getByText("Event created!")).isVisible();
        
        //Step2: Check if Event is created
        page.locator("#nav-events").click();
        Locator newEvents = page.getByTestId("event-card");
        Locator targetCard = newEvents.filter(new Locator.FilterOptions().setHasText("QA Summit Shashi"));
        //assertThat(targetCard).isVisible();
        assertThat(targetCard).isVisible(new LocatorAssertions.IsVisibleOptions().setTimeout(10000));  //Overriding the default Wait Time ONLY for this Step












    }


}
