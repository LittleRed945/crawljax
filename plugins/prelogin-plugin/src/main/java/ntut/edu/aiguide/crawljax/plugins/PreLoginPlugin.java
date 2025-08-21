package ntut.edu.aiguide.crawljax.plugins;

import com.crawljax.browser.EmbeddedBrowser;
import com.crawljax.core.plugin.PreCrawlingPlugin;
import com.crawljax.core.configuration.CrawljaxConfiguration;
import com.crawljax.core.state.Identification;
import java.net.URI;

public class PreLoginPlugin implements PreCrawlingPlugin {

    private final String serverName;
    private EmbeddedBrowser browser; // ✅ 共用瀏覽器注入

    public PreLoginPlugin(String serverName) {
        this.serverName = serverName;
    }

    // ✅ 提供 setter 讓主框架注入瀏覽器
    public void setBrowser(EmbeddedBrowser browser) {
        this.browser = browser;
    }

    @Override
    public void preCrawling(CrawljaxConfiguration config) {
        if (browser == null) {
            System.err.println("[PreLoginPlugin] Error: EmbeddedBrowser not injected!");
            return;
        }

        switch (serverName.toLowerCase()) {
            case "astuto":
                loginAstuto(browser);
                break;
            default:
                System.out.println("[PreLoginPlugin] No login logic for: " + serverName);
        }
    }

    private void loginAstuto(EmbeddedBrowser browser) {
        try {
            System.out.println("[PreLoginPlugin] Logging into astuto...");
            System.out.println("[PreLoginPlugin] Logging into astuto...");
            browser.goToUrl(new URI("http://localhost:3001/login"));
            browser.input(new Identification(Identification.How.xpath,
                    "/html/body/div/div[1]/form/div[1]/input"), "admin@example.com");
            browser.input(new Identification(Identification.How.xpath,
                    "/html/body/div/div[1]/form/div[2]/input"), "password");
            browser.getWebElement(new Identification(Identification.How.xpath,
                    "/html/body/div/div[1]/form/div[4]/input")).click();
            Thread.sleep(5000); // 等待 2 秒，可依實際情況調整

        } catch (Exception e) {
            System.err.println("[PreLoginPlugin] Login failed: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
