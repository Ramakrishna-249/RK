import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.Assert;
import org.testng.annotations.*;
import java.nio.file.Path;

public class UIValidationTest {
    private WebDriver driver;

    @BeforeMethod
    public void setup() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--headless=new", "--no-sandbox", "--disable-dev-shm-usage", "--window-size=1280,900");
        String binary = System.getenv("CHROME_BIN");
        if (binary != null && !binary.isBlank()) options.setBinary(binary);
        driver = new ChromeDriver(options);
        driver.get(Path.of("src/main/resources/registration.html").toAbsolutePath().toUri().toString());
    }

    private WebElement field(String id) { return driver.findElement(By.id(id)); }
    private void enter(String id, String value) { field(id).clear(); field(id).sendKeys(value); }
    private void submit() { field("register").click(); }
    private void defect(String description, boolean reproduced) {
        Assert.assertTrue(reproduced, "Expected seeded defect not reproduced: " + description);
        System.out.println("DEFECT REPRODUCED: " + description);
    }

    @Test public void verifyControls() {
        for (String id : new String[]{"username","password","confirmPassword","name","email","country","verification","register"})
            Assert.assertTrue(field(id).isDisplayed(), id);
        Assert.assertTrue(field("register").isEnabled());
    }
    @Test public void titleTypo() { defect("Incomplete registration title", driver.getTitle().equals("New Registratio")); }
    @Test public void exposedPassword() { defect("Confirmation password visible", "text".equals(field("confirmPassword").getDomAttribute("type"))); }
    @Test public void blankFields() {
        for (String id : new String[]{"username","password","confirmPassword","name","email","verification"}) field(id).clear();
        submit(); defect("Blank mandatory fields accepted", field("status").getText().equals("Registration successful"));
    }
    @Test public void invalidEmail() { enter("email", "invalid-email"); enter("verification", "7342"); submit(); defect("Invalid email accepted", field("status").getText().equals("Registration successful")); }
    @Test public void mismatchedPasswords() { enter("email", "tester@example.com"); enter("confirmPassword", "different123"); enter("verification", "7342"); submit(); defect("Mismatched passwords accepted", field("status").getText().equals("Registration successful")); }
    @Test public void invalidCaptcha() { enter("email", "tester@example.com"); enter("verification", "r"); submit(); defect("Invalid verification accepted", field("status").getText().equals("Registration successful")); }
    @Test public void missingPlaceholder() { defect("Username placeholder missing", field("username").getDomAttribute("placeholder") == null); }
    @Test public void inconsistentWidths() { defect("Name field wider than username", field("name").getSize().getWidth() != field("username").getSize().getWidth()); }
    @Test public void mobileOverflow() {
        driver.manage().window().setSize(new Dimension(375, 800));
        Boolean overflow = (Boolean)((JavascriptExecutor)driver).executeScript("return document.documentElement.scrollWidth > window.innerWidth");
        defect("Horizontal overflow on narrow viewport", Boolean.TRUE.equals(overflow));
    }
    @AfterMethod(alwaysRun=true) public void cleanup() { if (driver != null) driver.quit(); }
}
