package ntut.edu.aiguide.crawljax.plugins;

import java.net.URI;
import java.util.Objects;

public final class PreLoginConfig {
    public final boolean enable;
    public final String username;
    public final String password;      // 若在意安全可改 char[]
    public final String usernameXpath;
    public final String passwordXpath;
    public final String submitXpath;
    public final URI loginUri;

    private PreLoginConfig(boolean enable, String username, String password,
                           String usernameXpath, String passwordXpath, String submitXpath,
                           URI loginUri) {
        this.enable = enable;
        this.username = username;
        this.password = password;
        this.usernameXpath = usernameXpath;
        this.passwordXpath = passwordXpath;
        this.submitXpath = submitXpath;
        this.loginUri = loginUri;
        if (enable) {
            Objects.requireNonNull(loginUri, "loginUri required when enable=true");
            Objects.requireNonNull(usernameXpath, "usernameXpath required when enable=true");
            Objects.requireNonNull(passwordXpath, "passwordXpath required when enable=true");
            Objects.requireNonNull(submitXpath,  "submitXpath required when enable=true");
        }
    }

    public static PreLoginConfig disabled() {
        return new PreLoginConfig(false, null, null, null, null, null, null);
    }

    public static PreLoginConfig enabled(URI loginUri,
                                         String username, String password,
                                         String usernameXpath, String passwordXpath, String submitXpath) {
        return new PreLoginConfig(true, username, password, usernameXpath, passwordXpath, submitXpath, loginUri);
    }
}
