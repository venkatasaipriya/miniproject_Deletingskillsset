

package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import utils.WaitUtils;

public class LocationsPage {
    private final WebDriver driver;
    private final WaitUtils wait;

    //Locating the add button
    @FindBy(xpath = "//button[@class='oxd-button oxd-button--medium oxd-button--secondary']")
    private WebElement addBtn;

    //Locating the text field to add data
    @FindBy(xpath = "//form[@class='oxd-form']/descendant::input[1]")
    private WebElement nameInput;

    //Locating the text field to add data
    @FindBy(xpath = "//*[normalize-space(.)='Country']/ancestor::div[contains(@class,'oxd-input-group')]//div[contains(@class,'oxd-select-text')]")
    private WebElement countryDropdown;

    //Locating the Save button
    @FindBy(xpath = "//button[@class='oxd-button oxd-button--medium oxd-button--secondary orangehrm-left-space']")
    private WebElement saveBtn;

    public LocationsPage(WebDriver driver, int explicitWaitSec) {
        this.driver = driver;
        this.wait = new WaitUtils(driver, explicitWaitSec);
        PageFactory.initElements(driver, this);
    }

    //Performing Actions
    public void addLocation(String locationName, String countryName) {
        wait.waitForClickable(By.xpath("//button[@class='oxd-button oxd-button--medium oxd-button--secondary']"));
        addBtn.click();

        nameInput.clear();
        nameInput.sendKeys(locationName);

        countryDropdown.click();

        By optionLocator = By.xpath(String.format(
                "//div[contains(@class,'oxd-select-dropdown')]//*[normalize-space(.)='%s']", countryName));
        WebElement option = wait.waitForVisibility(optionLocator);
        wait.scrollIntoView(option);
        option.click();

        saveBtn.click();
    }

    //deleting the Added data
    public void deleteLocation(String locationName) {
        By trash = By.xpath(String.format(
                "//div[@role='row'][.//div[normalize-space()='%s']]//button[.//i[contains(@class,'bi-trash')]]",
                locationName));
        wait.click(trash);
        wait.click(By.xpath("//button[normalize-space()='Yes, Delete']"));
    }

    //checking the data is deleted or not
    public boolean isLocationPresent(String locationName) {
        return !driver.findElements(By.xpath(
                String.format("//div[@role='row'][.//div[normalize-space()='%s']]", locationName)
        )).isEmpty();
    }
}
