package pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import utilities.Driver;

import java.util.List;

public class Page {

    public Page() {
        PageFactory.initElements(Driver.getDriver(), this);
    }

    @FindBy(xpath = "//button[@aria-label='Dismiss']")
    public WebElement signInPopupCloseButton;
    @FindBy(xpath = "//button[normalize-space()='Accept']")
    public WebElement acceptCookiesButton;
    @FindBy(xpath = "//button[contains(@aria-label,'Date posted filter')]")
    public WebElement datePostedFilterButton;
    @FindBy(xpath = "//label[contains(normalize-space(),'Past 24 hours')]")
    public WebElement past24HoursOption;
    @FindBy(xpath = "//button[contains(@class,'filter__submit-button') and normalize-space()='Done']")
    public WebElement doneButton;
    @FindBy(xpath = "//ul[contains(@class,'jobs-search__results-list')]/li")
    public List<WebElement> jobCards;


}