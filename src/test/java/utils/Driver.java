package utils;

import com.microsoft.playwright.*;

import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Arrays;

public class Driver {

    private static final ThreadLocal<Playwright> threadLocalPlaywright = ThreadLocal.withInitial(Playwright::create);
    private static final ThreadLocal<BrowserContext> threadLocalContext = new ThreadLocal<>();
    private static final ThreadLocal<Page> threadLocalPage = new ThreadLocal<>();

    public static Page get() {
        if (threadLocalPage.get() == null) {

            Playwright playwright = threadLocalPlaywright.get();

            Path profile = Paths.get("chrome-profile");

            BrowserType.LaunchPersistentContextOptions options =
                    new BrowserType.LaunchPersistentContextOptions()
                            .setHeadless(false)
                            .setSlowMo(Integer.parseInt(ConfigDataReader.getConfig("slow_mo")) * 1000)
                            .setViewportSize(1512, 982)
                            .setRecordVideoDir(Paths.get("videos/"))
                            .setRecordVideoSize(1512, 982)
                            .setArgs(Arrays.asList("--window-size=1512,982"));


            BrowserContext context = playwright.chromium().launchPersistentContext(profile, options);
            threadLocalContext.set(context);

            Page page = context.newPage();
            threadLocalPage.set(page);
        }

        return threadLocalPage.get();
    }

    public static void closeDriver() {
        if (threadLocalPage.get() != null) {
            threadLocalPage.get().close();
            threadLocalPage.remove();
        }
        if (threadLocalContext.get() != null) {
            threadLocalContext.get().close();
            threadLocalContext.remove();
        }
        if (threadLocalPlaywright.get() != null) {
            threadLocalPlaywright.get().close();
            threadLocalPlaywright.remove();
        }
    }
}
