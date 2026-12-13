package tests;

import com.microsoft.playwright.*;
import com.microsoft.playwright.options.AriaRole;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.*;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class FrameworkBuildTest extends BaseTest{

    @Test(groups = "Framework", description = "Create Event, Book and Verify")
    public void demoTest(){
        String eventTitle = "Playwright Framework Test";

        LoginPage loginPage = new LoginPage(page, base_url);
        DashboardPage dashboardPage = loginPage.loginToApplication();
        dashboardPage.waitForEventsToLoad();

        //Step1: Create an Event
        AdminEventsPage adminEventsPage = new AdminEventsPage(page);
        adminEventsPage.goTo();
        adminEventsPage.createEvent(eventTitle, "Playwright test Event", "Test City", "Test Venue", "2027-12-03T10:00", "500", "200");

        //Step2: Check if Event is created
        EventsPage eventsPage = new EventsPage(page);
        eventsPage.goTo();

        //Step3: Check No. of Seats available for newly created Event & click Book Now
        Locator targetCard = eventsPage.findEventsCard(eventTitle);
        int seatsNumBeforeBook = eventsPage.getSeatsCount(targetCard);
        BookingFormPage bookingFormPage = eventsPage.proceedToBooking(targetCard);
        bookingFormPage.fillAndConfirm("Test Student Name", "test.student@example.com", "1234567890");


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
