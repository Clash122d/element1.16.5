// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shared.plugin;

import net.skinsrestorer.shadow.javax.inject.Inject;
import net.skinsrestorer.shared.exception.InitializeException;
import java.io.InputStream;
import java.nio.file.Path;
import java.io.IOException;
import java.nio.file.CopyOption;
import java.nio.file.OpenOption;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.io.Reader;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.nio.file.attribute.FileAttribute;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import net.skinsrestorer.shared.log.SRLogger;

public class SRServerPlugin
{
    private final SRPlugin plugin;
    private final SRServerAdapter<?, ?> serverAdapter;
    private final SRLogger logger;
    private boolean proxyMode;
    
    public void checkProxyMode() {
        this.proxyMode = this.checkProxy();
        try {
            final Path warning = this.plugin.getDataFolder().resolve("(README) Use proxy config for settings! (README).txt");
            if (this.proxyMode) {
                if (!Files.isDirectory(this.plugin.getDataFolder(), new LinkOption[0])) {
                    Files.createDirectories(this.plugin.getDataFolder(), (FileAttribute<?>[])new FileAttribute[0]);
                }
                try (final InputStream inputStream = this.serverAdapter.getResource("proxy_warning.txt")) {
                    if (inputStream == null) {
                        throw new IllegalStateException("Could not find proxy_warning.txt in resources!");
                    }
                    final String proxyWarning = new BufferedReader(new InputStreamReader(inputStream, StandardCharsets.UTF_8)).lines().collect(Collectors.joining("\n"));
                    if (Files.exists(warning, new LinkOption[0])) {
                        final String existingWarning = new String(Files.readAllBytes(warning), StandardCharsets.UTF_8);
                        if (!existingWarning.equals(proxyWarning)) {
                            Files.write(warning, proxyWarning.toString().getBytes(StandardCharsets.UTF_8), new OpenOption[0]);
                        }
                    }
                    else {
                        Files.copy(inputStream, warning, new CopyOption[0]);
                    }
                }
            }
            else {
                Files.deleteIfExists(warning);
            }
        }
        catch (final IOException e) {
            this.logger.severe("Failed to create proxy warning file", e);
        }
        if (this.proxyMode) {
            this.logger.info("-------------------------/Warning\\-------------------------");
            this.logger.info("This plugin is running in PROXY mode!");
            this.logger.info("You have to do all configuration at config file");
            this.logger.info("inside your BungeeCord/Velocity server.");
            this.logger.info("(<proxy>/plugins/SkinsRestorer/)");
            this.logger.info("-------------------------\\Warning/-------------------------");
        }
    }
    
    private boolean checkProxy() {
        final Path proxyModeEnabled = this.plugin.getDataFolder().resolve("enableProxyMode.txt");
        final Path proxyModeDisabled = this.plugin.getDataFolder().resolve("disableProxyMode.txt");
        return Files.exists(proxyModeEnabled, new LinkOption[0]) || (!Files.exists(proxyModeDisabled, new LinkOption[0]) && this.serverAdapter.determineProxy());
    }
    
    public void startupPlatform(final SRServerPlatformInit init) throws InitializeException {
        init.initMetricsJoinListener();
        init.initPermissions();
        init.initGUIListener();
        init.initAdminInfoListener();
        if (this.proxyMode) {
            if (Files.exists(this.plugin.getDataFolder().resolve("enableSkinStorageAPI.txt"), new LinkOption[0])) {
                this.plugin.loadStorage();
                this.plugin.registerAPI();
                init.postAPIInitHook();
            }
            init.initMessageChannel();
        }
        else {
            this.plugin.loadStorage();
            this.plugin.registerAPI();
            init.postAPIInitHook();
            this.plugin.initCommands();
            init.initLoginProfileListener();
        }
    }
    
    @Inject
    public SRServerPlugin(final SRPlugin plugin, final SRServerAdapter<?, ?> serverAdapter, final SRLogger logger) {
        this.plugin = plugin;
        this.serverAdapter = serverAdapter;
        this.logger = logger;
    }
    
    public boolean isProxyMode() {
        return this.proxyMode;
    }
    
    public void setProxyMode(final boolean proxyMode) {
        this.proxyMode = proxyMode;
    }
}
