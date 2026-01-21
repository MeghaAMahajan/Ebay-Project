package hooks;
import io.cucumber.java.After;
import io.cucumber.java.Scenario;
import org.openqa.selenium.*;
import stepdefinitions.SearchProductSteps;
import util.ExtentTestManager;
import java.io.File;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.Base64;

public class Hooks {

    @After
    public void tearDown(Scenario scenario) {

        if (scenario.isFailed()) {
            try {
                // Take screenshot
                TakesScreenshot ts =
                        (TakesScreenshot) SearchProductSteps.driver;

                File src = ts.getScreenshotAs(OutputType.FILE);

                // Create screenshots directory if not exists
                String screenshotDir =
                        System.getProperty("user.dir")
                        + "/target/screenshots/";

                Files.createDirectories(Paths.get(screenshotDir));

                // Screenshot file path
                String screenshotPath =
                        screenshotDir
                        + scenario.getName().replace(" ", "_")
                        + ".png";

                Files.copy(src.toPath(), Paths.get(screenshotPath));

                // Attach to Extent (Base64)
                byte[] screenshotBytes = Files.readAllBytes(src.toPath());
                String base64 =
                        Base64.getEncoder()
                              .encodeToString(screenshotBytes);

                ExtentTestManager.getStep()
                        .fail("Step Failed")
                        .addScreenCaptureFromBase64String(
                                base64,
                                "Failure Screenshot"
                        );

                // Attach to Cucumber report
                scenario.attach(
                        screenshotBytes,
                        "image/png",
                        "Failed Screenshot"
                );

            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        SearchProductSteps.driver.quit();
    }
}
