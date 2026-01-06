package framework.driversettings;

import org.openqa.selenium.chrome.ChromeOptions;

import java.util.HashMap;

public class ChromeSettings {

    private ChromeSettings() {}

    public static ChromeOptions returnChromeOptions() {

        ChromeOptions optionsChrome = new ChromeOptions();
        var browserPrefs = new HashMap<String, Object>();

        final String[] arguments = {
                "--disable-extensions",
                "--proxy-server='direct://'",
                "--proxy-bypass-list=*",
//                "--headless",
                "--disable-gpu",
                "--incognito",
                "--disable-dev-shm-usage",
                "--no-sandbox",
                "--disable-browser-side-navigation",
                "--ignore-certificate-errors",
                "--disable-popup-blocking",
                "--disable-blink-features",
                "--remote-allow-origins=*",
                "--disable-blink-features=AutomationControlled"
        };

        optionsChrome.addArguments(arguments);
//        browserPrefs.put("download.default_directory", getPathToDownloads());
        browserPrefs.put("safebrowsing.enabled", "false");
        browserPrefs.put("disk-cache-size", 0);
        optionsChrome.setExperimentalOption("prefs", browserPrefs);
        optionsChrome.setExperimentalOption("excludeSwitches", new String[]{"enable-automation"});
        return optionsChrome;
    }
}
