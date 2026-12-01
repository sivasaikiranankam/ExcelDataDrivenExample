
package com.automation.hooks;

import com.automation.utils.DriverFactory;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.nio.file.Files;
import java.nio.file.Path;

public class Hooks {

    public static WebDriver driver;

    @Before
    public void setUp() {
        driver = DriverFactory.createDriver();
    }

    @After
    public void tearDown(Scenario scenario) {

        if (driver != null) {

            try {
                // Capture screenshot if test fails
                if (scenario.isFailed()) {

                    byte[] screenshot =
                            ((TakesScreenshot) driver)
                                    .getScreenshotAs(OutputType.BYTES);

                    scenario.attach(
                            screenshot,
                            "image/png",
                            "Failure Screenshot"
                    );

                    Path folder = Path.of("target", "screenshots");
                    Files.createDirectories(folder);

                    String fileName = scenario.getName()
                            .replaceAll("[^a-zA-Z0-9-_]", "_");

                    Files.write(folder.resolve(fileName + ".png"), screenshot);
                }

            } catch (Exception e) {
                System.out.println(
                        "Screenshot error: " + e.getMessage()
                );

            } finally {

                // Always close the browser after execution
                driver.quit();
                driver = null;

                System.out.println("Browser closed successfully!");
            }
        }
    }
}
