package utils;

import base.DriverManager;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

public final class ScreenshotUtils {
    private static final DateTimeFormatter FORMAT = DateTimeFormatter.ofPattern("yyyyMMdd-HHmmss-SSS");
    private ScreenshotUtils() { }

    public static Path capture(String testName, String searchValue, int attempt) throws IOException {
        Path directory = Path.of("target", "screenshots");
        Files.createDirectories(directory);
        String fileName = safe(testName) + "_" + safe(searchValue) + "_" + attempt + "_"
                + LocalDateTime.now().format(FORMAT) + ".png";
        Path destination = directory.resolve(fileName);
        Files.copy(((TakesScreenshot) DriverManager.getDriver()).getScreenshotAs(OutputType.FILE), destination);
        return destination;
    }

    private static String safe(String value) {
        return value == null ? "unknown" : value.replaceAll("[^a-zA-Z0-9.-]", "_");
    }
}
