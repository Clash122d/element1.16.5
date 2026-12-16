// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.velocity;

import com.velocitypowered.api.event.Subscribe;
import net.skinsrestorer.shared.plugin.SRPlatformInit;
import net.skinsrestorer.shared.plugin.SRPlatformAdapter;
import net.skinsrestorer.shared.log.SRPlatformLogger;
import net.skinsrestorer.shared.plugin.SRBootstrapper;
import net.skinsrestorer.shared.plugin.SRProxyPlugin;
import net.skinsrestorer.velocity.logger.Slf4jLoggerImpl;
import com.velocitypowered.api.event.proxy.ProxyInitializeEvent;
import org.slf4j.Logger;
import com.velocitypowered.api.plugin.annotation.DataDirectory;
import java.nio.file.Path;
import com.google.inject.Injector;
import com.google.inject.Inject;
import com.velocitypowered.api.proxy.ProxyServer;
import com.velocitypowered.api.plugin.Dependency;
import com.velocitypowered.api.plugin.Plugin;

@Plugin(id = "skinsrestorer", name = "SkinsRestorer", version = "15.0.13", description = "Ability to restore/change skins on servers!", url = "https://skinsrestorer.net", authors = { "knat", "AlexProgrammerDE", "Blackfire62", "McLive" }, dependencies = { @Dependency(id = "floodgate", optional = true) })
public class SRVelocityBootstrap
{
    @Inject
    private ProxyServer proxy;
    @Inject
    private Injector guiceInjector;
    @Inject
    @DataDirectory
    private Path dataFolder;
    @Inject
    private Logger logger;
    
    @Subscribe
    public void onProxyInitialize(final ProxyInitializeEvent event) {
        SRBootstrapper.startPlugin(runnable -> {}, injector -> {
            injector.register(ProxyServer.class, this.proxy);
            injector.register(Injector.class, this.guiceInjector);
            injector.register(SRVelocityBootstrap.class, this);
        }, new Slf4jLoggerImpl(this.logger), false, SRVelocityAdapter.class, SRProxyPlugin.class, this.dataFolder, SRVelocityInit.class);
    }
}
