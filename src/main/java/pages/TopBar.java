

package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;
import utils.WaitUtils;

public class TopBar {
    private final WaitUtils wait;

    public TopBar(WebDriver driver, int explicitWaitSec) {
        this.wait = new WaitUtils(driver, explicitWaitSec);
        PageFactory.initElements(driver, this);
    }

    //opening job category
    public void openAdminJobCategories() {
        wait.click(By.linkText("Admin"));
        wait.click(By.xpath("//div[@class='oxd-topbar-body']/descendant::ul/child::li[2]"));
        wait.click(By.linkText("Job Categories"));
    }

    //opening locations
    public void openOrganizationLocations() {
        wait.click(By.xpath("//div[@class='oxd-topbar-body']/descendant::ul/child::li[3]"));
        wait.click(By.linkText("Locations"));
    }

    //opening qualifications
    public void openQualificationsSkills() {
        wait.click(By.xpath("//div[@class='oxd-topbar-body']/descendant::ul/child::li[4]"));
        wait.click(By.linkText("Skills"));
    }

    //logout
    public void logout() {
        wait.click(By.xpath("//div[@class='oxd-topbar-header-userarea']/descendant::li"));
        wait.click(By.linkText("Logout"));
    }
}
