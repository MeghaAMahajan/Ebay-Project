package hooks;


import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import io.cucumber.java.*;
import util.ExtentManager;
import util.ExtentTestManager;

public class ExtentHooks {

    ExtentReports extent;

    @Before
    public void beforeScenario(Scenario scenario) {
        extent = ExtentManager.getExtentReport();
        ExtentTest scenarioTest =
                extent.createTest(scenario.getName());

        ExtentTestManager.setScenario(scenarioTest);
    }

    @BeforeStep
    public void beforeStep() {
        ExtentTest step =
                ExtentTestManager.getScenario()
                        .createNode("STEP");

        ExtentTestManager.setStep(step);
    }

    @AfterStep
    public void afterStep(Scenario scenario) {
        if (scenario.isFailed()) {
            ExtentTestManager.getStep().fail("Step Failed");
        } else {
            ExtentTestManager.getStep().pass("Step Passed");
        }
    }

    @After
    public void afterScenario() {
        extent.flush();
    }
}


