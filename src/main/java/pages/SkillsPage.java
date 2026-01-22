

package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import utils.WaitUtils;

public class SkillsPage {
    private final WebDriver driver;
    private final WaitUtils wait;

    //Locating the add button
    @FindBy(xpath = "//button[@class='oxd-button oxd-button--medium oxd-button--secondary']")
    private WebElement addBtn;

    //Locating the text field to add data
    @FindBy(xpath = "//form[@class='oxd-form']/descendant::input")
    private WebElement nameInput;

    //Locating the Save button
    @FindBy(xpath = "//button[@class='oxd-button oxd-button--medium oxd-button--secondary orangehrm-left-space']")
    private WebElement saveBtn;

    public SkillsPage(WebDriver driver, int explicitWaitSec) {
        this.driver = driver;
        this.wait = new WaitUtils(driver, explicitWaitSec);
        PageFactory.initElements(driver, this);
    }

    //Performing Actions
    public void addSkill(String skillName) {
        wait.waitForClickable(By.xpath("//button[@class='oxd-button oxd-button--medium oxd-button--secondary']"));
        addBtn.click();
        nameInput.clear();
        nameInput.sendKeys(skillName);
        saveBtn.click();
    }

    //deleting the Added data
    public void deleteSkill(String skillName) {
        By trash = By.xpath(String.format(
                "//div[@role='row'][.//div[normalize-space()='%s']]//button[.//i[contains(@class,'bi-trash')]]",
                skillName));
        wait.click(trash);
        wait.click(By.xpath("//button[normalize-space()='Yes, Delete']"));
    }

    //checking the data is deleted or not
    public boolean isSkillPresent(String skillName) {
        return !driver.findElements(By.xpath(
                String.format("//div[@role='row'][.//div[normalize-space()='%s']]", skillName)
        )).isEmpty();
    }
}
