// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.config.velocityplatform;

import com.velocitypowered.api.plugin.PluginContainer;
import java.time.Duration;
import java.util.concurrent.TimeUnit;
import java.util.ArrayList;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.Module;
import java.util.List;
import java.nio.file.Path;
import org.slf4j.Logger;
import com.velocitypowered.api.proxy.ProxyServer;
import ru.cwcode.tkach.config.base.ConfigPlatform;

public class VelocityPluginConfigPlatform implements ConfigPlatform
{
    private final Object plugin;
    private final ProxyServer server;
    private final Logger logger;
    private final Path dataDirectory;
    private final List<Module> modules;
    
    public VelocityPluginConfigPlatform(final Object plugin, final ProxyServer server, final Logger logger, final Path dataDirectory) {
        this.modules = new ArrayList<Module>();
        this.plugin = plugin;
        this.server = server;
        this.logger = logger;
        this.dataDirectory = dataDirectory;
    }
    
    @Override
    public List<Module> additionalJacksonModules() {
        return this.modules;
    }
    
    @Override
    public void info(final String message) {
        this.logger.info(message);
    }
    
    @Override
    public void warning(final String message) {
        this.logger.warn(message);
    }
    
    @Override
    public void runAsync(final Runnable runnable) {
        this.server.getScheduler().buildTask(this.plugin, runnable).delay(0L, TimeUnit.MICROSECONDS).schedule();
    }
    
    @Override
    public void schedule(final Runnable runnable, final Duration frequency, final boolean async) {
        this.server.getScheduler().buildTask(this.plugin, runnable).repeat(frequency).schedule();
    }
    
    @Override
    public Path dataFolder() {
        return this.dataDirectory;
    }
    
    @Override
    public void disable() {
        this.logger.error("A critical error has occurred, the plugin cannot continue its correct operation.");
    }
    
    @Override
    public String name() {
        final PluginContainer pluginContainer = this.server.getPluginManager().ensurePluginContainer(this.plugin);
        return pluginContainer.getDescription().getName().orElse(pluginContainer.getDescription().getId());
    }
}
