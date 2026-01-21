package util;


import com.aventstack.extentreports.ExtentTest;

public class ExtentTestManager {

    private static ThreadLocal<ExtentTest> scenario = new ThreadLocal<>();
    private static ThreadLocal<ExtentTest> step = new ThreadLocal<>();

    public static void setScenario(ExtentTest test) {
        scenario.set(test);
    }

    public static ExtentTest getScenario() {
        return scenario.get();
    }

    public static void setStep(ExtentTest test) {
        step.set(test);
    }

    public static ExtentTest getStep() {
        return step.get();
    }
}
