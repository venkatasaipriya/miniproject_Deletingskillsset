

package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;
import utils.WaitUtils;

public class LoginPage {
    private final WaitUtils wait;

    // Prefer stable locators over placeholder text
    private static final By USERNAME_INPUT = By.name("username");
    private static final By PASSWORD_INPUT = By.name("password");
    private static final By LOGIN_BUTTON   = By.cssSelector("button[type='submit']");

    public LoginPage(WebDriver driver, int explicitWaitSec) {
        this.wait = new WaitUtils(driver, explicitWaitSec);
        PageFactory.initElements(driver, this);
    }

    public void login(String user, String pass) {
        // Wait until username is visible, then type
        wait.waitForVisibility(USERNAME_INPUT).clear();
        wait.type(USERNAME_INPUT, user);

        // Wait until password is visible, then type
        wait.waitForVisibility(PASSWORD_INPUT).clear();
        wait.type(PASSWORD_INPUT, pass);

        // Click login after it becomes clickable
        wait.click(LOGIN_BUTTON);
    }
}

