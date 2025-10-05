package hooks;

import base.BaseTest;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import utils.ExtentManager;
import utils.LoggerClass;
import utils.ScreenshotUtil;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;

import java.io.IOException;

public class ApplicationHooks {
    private static ExtentReports extent;
    private static ThreadLocal<ExtentTest> test = new ThreadLocal<>();

    @Before
    public void setup(Scenario scenario) {
        LoggerClass.getLogger().info("===== Starting Scenario: " + scenario.getName() + " =====");
        BaseTest.initializeDriver();

        // Extent Reports init
        if (extent == null) {
            extent = ExtentManager.getInstance();
        }
        ExtentTest extentTest = extent.createTest(scenario.getName());
        test.set(extentTest);
    }

    @After
    public void tearDown(Scenario scenario) {
        if (scenario.isFailed()) {
            LoggerClass.getLogger().error("Scenario FAILED: " + scenario.getName());
            stepdefinitions.AllureHelper.logStep("FAILED: " + scenario.getName());
            stepdefinitions.AllureHelper.takeScreenshot(); // screenshot attached in allure report
        } else {
            LoggerClass.getLogger().info("Scenario PASSED: " + scenario.getName());
            stepdefinitions.AllureHelper.logStep("PASSED: " + scenario.getName());
        }

        BaseTest.quitDriver();
        extent.flush(); // extent report
    }

}
