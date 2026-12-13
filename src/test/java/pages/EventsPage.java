package pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class EventsPage {

    Page page;

    public  EventsPage(Page page){
        this.page = page;
    }


    public void goTo(){
        page.locator("#nav-events").click();
    }


    public Locator waitForEventsToLoad(){
        Locator newEvents = page.getByTestId("event-card");
        assertThat(newEvents.first()).isVisible();
        return newEvents;
    }

    public Locator findEventsCard(String titleCard){
        Locator newEvents = waitForEventsToLoad();
        Locator targetCard = newEvents.filter(new Locator.FilterOptions().setHasText(titleCard));
        assertThat(targetCard).isVisible();
        return targetCard;
    }

    public int getSeatsCount(Locator targetCard){
        //assertThat(targetCard).isVisible();

        String seatsText = targetCard.getByText(" seats available").innerText();
        System.out.println("Seats Available Before: " +seatsText);
        return Integer.parseInt(seatsText.split(" ")[0]);
    }

    public BookingFormPage proceedToBooking(Locator targetCard) {
        targetCard.getByTestId("book-now-btn").click();
        return new BookingFormPage(page);
    }

}
