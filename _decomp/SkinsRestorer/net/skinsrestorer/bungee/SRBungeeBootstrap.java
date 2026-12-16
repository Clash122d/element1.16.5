// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.bungee;

import java.util.logging.Logger;
import net.skinsrestorer.shadow.injector.Injector;
import java.util.function.Consumer;
import net.skinsrestorer.shared.plugin.SRPlatformInit;
import net.skinsrestorer.shared.plugin.SRPlatformAdapter;
import net.skinsrestorer.shared.log.SRPlatformLogger;
import net.skinsrestorer.shared.plugin.SRBootstrapper;
import net.skinsrestorer.shared.plugin.SRProxyPlugin;
import net.skinsrestorer.shared.log.JavaLoggerImpl;
import java.util.Objects;
import net.skinsrestorer.shadow.kyori.adventure.platform.bungeecord.BungeeAudiences;
import net.md_5.bungee.api.ProxyServer;
import net.md_5.bungee.api.plugin.Plugin;

public class SRBungeeBootstrap extends Plugin
{
    private Runnable shutdownHook;
    
    public void onEnable() {
        final ProxyServer proxy = this.getProxy();
        final Consumer<Runnable> shutdownHookConsumer = runnable -> this.shutdownHook = runnable;
        final Consumer<Injector> platformRegister = injector -> {
            injector.register(Plugin.class, this);
            injector.register(ProxyServer.class, proxy);
            injector.register(BungeeAudiences.class, BungeeAudiences.create(this));
            return;
        };
        final Logger logger = proxy.getLogger();
        Objects.requireNonNull(logger);
        SRBootstrapper.startPlugin(shutdownHookConsumer, platformRegister, new JavaLoggerImpl(logger::info, proxy.getLogger()), true, SRBungeeAdapter.class, SRProxyPlugin.class, this.getDataFolder().toPath(), SRBungeeInit.class);
    }
    
    public void onDisable() {
        this.shutdownHook.run();
    }
    
    public Runnable getShutdownHook() {
        return this.shutdownHook;
    }
}
