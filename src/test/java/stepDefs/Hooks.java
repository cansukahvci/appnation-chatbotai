package stepDefs;

import com.microsoft.playwright.Page;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import io.qameta.allure.Allure;
import utils.Driver;
import utils.RequestTrackingUtils;

import java.io.ByteArrayInputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.Map;

public class Hooks {
    private Page page;

    @Before
    public void setup() {
        page = Driver.get();
        page.setViewportSize(1920, 1080);
        RequestTrackingUtils.startTracking(page);
    }

    @After
    public void tearDown(Scenario scenario) {
        boolean isFailed = scenario.isFailed();
        String scenarioName = scenario.getName().replaceAll(" ", "_");

        if (isFailed) {
            addCapturedCorrelationIdsToAllure();
            takeScreenshot(scenario);
            attachVideo(scenario);
        }

        handleVideo(scenarioName, isFailed);

        Driver.closeDriver();
    }


    private void addCapturedCorrelationIdsToAllure() {
        List<Map<String, String>> capturedCorrelationIds = RequestTrackingUtils.getCapturedCorrelationIds();

        if (!capturedCorrelationIds.isEmpty()) {
            StringBuilder correlationData = new StringBuilder("Captured Correlation IDs:\n");
            capturedCorrelationIds.forEach(data -> {
                correlationData.append("URL: ").append(data.get("url"))
                        .append(", Correlation ID: ").append(data.get("correlationId"))
                        .append("\n");
            });
            Allure.addAttachment("Correlation IDs", "text/plain", correlationData.toString());
        } else {
            Allure.addAttachment("Correlation IDs", "text/plain", "No correlation IDs captured.");
        }

        RequestTrackingUtils.clearTrackingData();
    }

    private void handleVideo(String scenarioName, boolean isFailed) {
        try {
            if (page != null && page.video() != null) {
                Path videoPath = page.video().path();
                String uniqueFileName = scenarioName + "_" + System.currentTimeMillis() + ".webm";

                if (isFailed) {
                    Files.move(videoPath, Paths.get("videos", uniqueFileName));
                } else {
                    Files.deleteIfExists(videoPath);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void takeScreenshot(Scenario scenario) {
        try {
            if (page != null) {
                String uniqueFileName = scenario.getName().replaceAll(" ", "_") + "_" + System.currentTimeMillis() + ".png";
                Path screenshotPath = Paths.get("screenshots", uniqueFileName);

                page.screenshot(new Page.ScreenshotOptions().setPath(screenshotPath).setFullPage(true));

                byte[] screenshot = Files.readAllBytes(screenshotPath);
                Allure.addAttachment("Screenshot", new ByteArrayInputStream(screenshot));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void attachVideo(Scenario scenario) {
        try {
            if (page != null && page.video() != null) {
                Path videoPath = page.video().path();

                Path finalVideoPath = Paths.get("videos", scenario.getName().replaceAll(" ", "_") + ".webm");
                Files.move(videoPath, finalVideoPath);

                String videoLink = "file://" + finalVideoPath.toAbsolutePath().toString();

                Allure.addAttachment("Video", "text/plain", videoLink);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
