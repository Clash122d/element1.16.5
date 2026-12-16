// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.config.velocityplatform;

import com.velocitypowered.api.event.Subscribe;
import ru.cwcode.tkach.locale.platform.MiniLocale;
import ru.cwcode.tkach.locale.velocity.MiniLocaleVelocity;
import ru.cwcode.tkach.config.server.ServerPlatform;
import ru.cwcode.cwutils.l10n.L10nPlatform;
import ru.cwcode.cwutils.l10n.L10n;
import ru.cwcode.cwutils.l10n.VelocityL10nPlatform;
import com.velocitypowered.api.event.proxy.ProxyInitializeEvent;
import org.slf4j.Logger;
import com.velocitypowered.api.plugin.annotation.DataDirectory;
import java.nio.file.Path;
import com.google.inject.Inject;
import com.velocitypowered.api.proxy.ProxyServer;
import com.velocitypowered.api.plugin.Dependency;
import com.velocitypowered.api.plugin.Plugin;

@Plugin(id = "cwconfig", name = "CWConfig", version = "2.4.2", dependencies = { @Dependency(id = "cwcommands") })
public class VelocityPlatform
{
    @Inject
    ProxyServer proxyServer;
    @Inject
    @DataDirectory
    Path dataDirectory;
    @Inject
    Logger logger;
    @Inject
    ProxyServer server;
    
    @Subscribe
    public void initialize(final ProxyInitializeEvent event) {
        ServerPlatform.l10n = new L10n((L10nPlatform)new VelocityL10nPlatform((Object)this, this.dataDirectory, this.logger, this.server.getPluginManager().ensurePluginContainer((Object)this).getDescription().getSource().orElseThrow().toFile()));
        MiniLocale.setInstance(new MiniLocaleVelocity(this.proxyServer));
    }
}
