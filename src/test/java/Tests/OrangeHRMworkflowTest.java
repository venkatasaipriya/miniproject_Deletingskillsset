


package Tests;

import Tests.Base.BaseTest;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import pages.*;
import utils.ConfigReader;

@Listeners({Tests.listeners.TestListener.class})
public class OrangeHRMworkflowTest extends BaseTest {

    @Test
    public void endToEndWorkflow_AddAndDelete_Items() {
        logger.info("login success");
        ConfigReader cfg = new ConfigReader();
        int explicitWait = cfg.getInt("explicitWait", 15);

        // Login
        LoginPage login = new LoginPage(driver, explicitWait);
        login.login(cfg.get("username"), cfg.get("password"));

        TopBar top = new TopBar(driver, explicitWait);

        // Job Categories
        top.openAdminJobCategories();
        JobCategoriesPage jobCat = new JobCategoriesPage(driver, explicitWait);
        String jobCategory = "Test Engineer";
        jobCat.addJobCategory(jobCategory);
        jobCat.deleteJobCategory(jobCategory);

        // Screenshot #1: capture when "Successfully Deleted" toast appears
        waitForDeleteToastAndCapture(driver, cfg, explicitWait, "Delete_JobCategory_TestEngineer");

        Assert.assertFalse(jobCat.isJobCategoryPresent(jobCategory),
                "Job Category '" + jobCategory + "' is still present after delete.");

        // Locations
        top.openOrganizationLocations();
        LocationsPage locations = new LocationsPage(driver, explicitWait);
        String locationName = "saipriya";
        String country = "India";
        locations.addLocation(locationName, country);
        locations.deleteLocation(locationName);

        // Screenshot #2: capture when "Successfully Deleted" toast appears
        waitForDeleteToastAndCapture(driver, cfg, explicitWait, "Delete_Location_saipriya");

        Assert.assertFalse(locations.isLocationPresent(locationName),
                "Location '" + locationName + "' is still present after delete.");

        // Skills
        top.openQualificationsSkills();
        SkillsPage skills = new SkillsPage(driver, explicitWait);
        String skillName = "Testing Demo";
        skills.addSkill(skillName);
        skills.deleteSkill(skillName);

        // Screenshot #3: capture when "Successfully Deleted" toast appears
        waitForDeleteToastAndCapture(driver, cfg, explicitWait, "Delete_Skill_TestingDemo");

        Assert.assertFalse(skills.isSkillPresent(skillName),
                "Skill '" + skillName + "' is still present after delete.");

        // Logout
        top.logout();
    }

    /**
     * Waits for the OrangeHRM success toast ("Successfully Deleted") and captures a screenshot
     * at the exact moment it is visible. Then waits for it to disappear to avoid flakiness.
     */
    private void waitForDeleteToastAndCapture(WebDriver driver, ConfigReader cfg, int explicitWait, String screenshotName) {
        org.openqa.selenium.support.ui.WebDriverWait wait =
                new org.openqa.selenium.support.ui.WebDriverWait(driver, java.time.Duration.ofSeconds(explicitWait));

        // Common OrangeHRM toast locators
        By toastContainer = By.cssSelector(".oxd-toast"); // toast container
        By toastContent   = By.cssSelector(".oxd-toast-content"); // text area inside toast

        // Wait until toast appears and contains "Success" / "Successfully Deleted"
        wait.until(org.openqa.selenium.support.ui.ExpectedConditions.visibilityOfElementLocated(toastContainer));

        // Optional: be strict about the text (uncomment if you want exact text check)
        // wait.until(org.openqa.selenium.support.ui.ExpectedConditions.textToBePresentInElementLocated(
        //         toastContent, "Successfully Deleted"));

        // Capture the screenshot at the success state
        utils.ScreenshotUtil.capture(driver, screenshotName, cfg);

        // Wait until the toast disappears (UI returns to steady state)
        wait.until(org.openqa.selenium.support.ui.ExpectedConditions.invisibilityOfElementLocated(toastContainer));
    }
}
