package tests;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import pages.*;
import utils.DataProviderUtil;

import java.io.IOException;
import java.util.HashMap;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class FrameworkBuildDataDrivenTest extends BaseTest{

    @DataProvider(name = "eventBookingData")
    public Object[][] eventBookingData() throws IOException {

        return DataProviderUtil.getJsonDataToMap("/src/test/resources/eventBookingData.json");
    }


    @Test(groups = "Framework", dataProvider = "eventBookingData", description = "Create Event, Book and Verify")
    public void demoTest(HashMap<String, String> data){
        //String eventTitle = "Playwright Framework Test";

        LoginPage loginPage = new LoginPage(page, base_url);
        DashboardPage dashboardPage = loginPage.loginToApplication();
        dashboardPage.waitForEventsToLoad();

        //Step1: Create an Event
        AdminEventsPage adminEventsPage = new AdminEventsPage(page);
        adminEventsPage.goTo();
        adminEventsPage.createEvent(
                data.get("titlePrefix"), data.get("description"), data.get("city"), data.get("venue"), data.get("dateTime"), data.get("price"), data.get("totalSeats"));

        //Step2: Check if Event is created
        EventsPage eventsPage = new EventsPage(page);
        eventsPage.goTo();

        //Step3: Check No. of Seats available for newly created Event & click Book Now
        Locator targetCard = eventsPage.findEventsCard(data.get("titlePrefix"));
        int seatsNumBeforeBook = eventsPage.getSeatsCount(targetCard);
        BookingFormPage bookingFormPage = eventsPage.proceedToBooking(targetCard);
        bookingFormPage.fillAndConfirm(data.get("fullName"), data.get("email"), data.get("phone"));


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
        Locator targetCardAfterBooking = newEventsAfterBooking.filter(new Locator.FilterOptions().setHasText(data.get("titlePrefix")));
        assertThat(targetCardAfterBooking).isVisible();
       //Check No. of Seats available for newly created Event & click Book Now
        String seatsTextAfterBooking = targetCardAfterBooking.getByText(" seats available").innerText();
        System.out.println(seatsTextAfterBooking);
        int seatsNumAfterBook = Integer.parseInt(seatsTextAfterBooking.split(" ")[0]);
        Assert.assertTrue(seatsNumBeforeBook > seatsNumAfterBook);

    }


}
