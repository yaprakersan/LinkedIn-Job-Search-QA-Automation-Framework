package stepdefinitions;

import io.cucumber.java.en.*;
import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.Keys;
import pages.Page;
import utilities.ConfigReader;
import utilities.Driver;
import utilities.ReusableMethods;

public class Stepdefinitions {

    Page page = new Page();



    @Given("the user opens LinkedIn job search results for {string} in {string}")
    public void the_user_opens_linkedin_job_search_results_for_in(String jobTitle, String location) {

        String url = "https://www.linkedin.com/jobs/search/?keywords="
                + jobTitle.replace(" ", "%20")
                + "&location="
                + location.replace(" ", "%20");

        Driver.getDriver().get(url);
    }
    @When("the user closes the sign in pop up if it appears")
    public void the_user_closes_the_sign_in_pop_up_if_it_appears() {
        try {
            ReusableMethods.pressEsc();
        } catch (Exception ignored) {
        }

        ReusableMethods.clickIfVisible(page.signInPopupCloseButton, 5);
    }
    @When("the user accepts cookies if it appears")
    public void the_user_accepts_cookies_if_it_appears() {
        ReusableMethods.clickIfVisible(page.acceptCookiesButton, 5);
    }
    @When("the user selects post date {string}")
    public void the_user_selects_post_date(String postDate) {
        ReusableMethods.waitForClickable(page.datePostedFilterButton, 10);
        ReusableMethods.clickWithJS(page.datePostedFilterButton);

        ReusableMethods.waitForClickable(page.past24HoursOption, 10);
        ReusableMethods.clickWithJS(page.past24HoursOption);

        ReusableMethods.waitForClickable(page.doneButton, 10);
        ReusableMethods.clickWithJS(page.doneButton);
    }
    @Then("job results should be displayed")
    public void job_results_should_be_displayed() {
        ReusableMethods.waitForListSizeGreaterThan(page.jobCards, 0, 10);
        Assertions.assertTrue(page.jobCards.size() > 0, "No job cards were displayed.");
    }





}