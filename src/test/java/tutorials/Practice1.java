package tutorials;

import com.microsoft.playwright.*;
import com.microsoft.playwright.options.AriaRole;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class Practice1 {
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
        //PlaywrightAssertions.setDefaultAssertionTimeout(7000);  //Overriding the default Wait Time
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
        page.locator("#event-title-input").fill("QA Summit Shashi");
        //page.locator("#event-title-input").fill("QA Summit Shashi", new Locator.FillOptions().setTimeout(3000));
        page.locator("#admin-event-form textarea").fill("QA Summit Descpr1");  ////CSS child tagname
        page.getByLabel("Category").selectOption("Concert");
        page.getByLabel("city").fill("Bengaluru");
        page.getByLabel("Venue").fill("Bengaluru City");
        page.getByLabel("Event Date & Time").fill("2026-12-23T19:41");
        page.getByLabel("Price ($)").fill("500");
        page.getByLabel("Total Seats").fill("150");
        page.locator("#add-event-btn").click();
        //page.locator("#add-event-btn").click(new Locator.ClickOptions().setTimeout(3000));
        assertThat(page.getByText("Event created!")).isVisible();

        //Step2: Check if Event is created
        page.locator("#nav-events").click();
        Locator newEvents = page.getByTestId("event-card");
        Locator targetCard = newEvents.filter(new Locator.FilterOptions().setHasText("QA Summit Shashi"));
        assertThat(targetCard).isVisible();
        //assertThat(targetCard).isVisible(new LocatorAssertions.IsVisibleOptions().setTimeout(10000));  //Overriding the default Wait Time ONLY for this Step

        //Step3: Check No. of Seats available for newly created Event & click Book Now
        String seatsText = targetCard.getByText(" seats available").innerText();
        System.out.println(seatsText);
        int seatsNumBeforeBook = Integer.parseInt(seatsText.split(" ")[0]);
        targetCard.getByTestId("book-now-btn").click();

        page.getByLabel("Full Name").fill("Test Booking Name");
        page.getByLabel("Email").fill("TestBooking@email.com");
        page.locator("#phone").fill("+91 1234512345");
        page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Confirm Booking")).click();
        assertThat(page.getByText("Booking Confirmed!")).isVisible();
        String bookReference = page.locator(".booking-ref").innerText();
        page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("View My Bookings")).click();

        //My Bookins page
        Locator myBookings = page.locator("#booking-card");
        Locator targetMyBookings = myBookings.filter(new Locator.FilterOptions().setHasText(bookReference));
        assertThat(targetMyBookings).isVisible();

        //Seat count Reduction Check
        page.locator("#nav-events").click();
        page.waitForTimeout(1000);
        Locator newEventsAfterBooking = page.getByTestId("event-card");
        Locator targetCardAfterBooking = newEventsAfterBooking.filter(new Locator.FilterOptions().setHasText("QA Summit Shashi"));
        assertThat(targetCardAfterBooking).isVisible();
       //Check No. of Seats available for newly created Event & click Book Now
        String seatsTextAfterBooking = targetCardAfterBooking.getByText(" seats available").innerText();
        System.out.println(seatsTextAfterBooking);
        int seatsNumAfterBook = Integer.parseInt(seatsTextAfterBooking.split(" ")[0]);
        Assert.assertTrue(seatsNumBeforeBook > seatsNumAfterBook);



















    }


}
