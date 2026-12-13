package pages;

import com.microsoft.playwright.Page;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class AdminEventsPage {

    Page page;
    private static final String eventTitleInput = "#event-title-input";
    private static final String descriptionTextArea = "#admin-event-form textarea";
    private static final String cityLabel = "city";
    private static final String venueLabel = "Venue";
    private static final String dateTimeLabel = "Event Date & Time";
    private static final String priceLabel = "Price ($)";
    private static final String totalSeatsLabel = "Total Seats";
    private static final String addEventBtn = "#add-event-btn";


    public AdminEventsPage(Page page){
        this.page = page;
    }

    public void goTo(){
        page.navigate("https://eventhub.rahulshettyacademy.com/admin/events");
    }

    public void createEvent(String title, String description, String city, String venue, String dateTime, String price, String totalSeats){

        page.locator(eventTitleInput).fill(title);
        page.locator(descriptionTextArea).fill(description);  ////CSS child tagname
        page.getByLabel("Category").selectOption("Concert");
        page.getByLabel(cityLabel).fill(city);
        page.getByLabel(venueLabel).fill(venue);
        page.getByLabel(dateTimeLabel).fill(dateTime);
        page.getByLabel(priceLabel).fill(price);
        page.getByLabel(totalSeatsLabel).fill(totalSeats);
        page.locator(addEventBtn).click();
        assertThat(page.getByText("Event created!")).isVisible();

    }

}
