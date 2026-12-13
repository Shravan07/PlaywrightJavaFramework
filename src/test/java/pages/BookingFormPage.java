package pages;

import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class BookingFormPage {

    Page page;
    private static final String fullNameLabel = "Full Name";
    private static final String emailId = "Email";
    private static final String phoneLabel = "#phone";

    public BookingFormPage(Page page){
        this.page = page;
    }

    public void fillAndConfirm(String fullName, String email, String phone){
        page.getByLabel(fullNameLabel).fill(fullName);
        page.getByLabel(emailId).fill(email);
        page.locator(phoneLabel).fill(phone);
        page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Confirm Booking")).click();
        assertThat(page.getByText("Booking Confirmed!")).isVisible();

    }
}
