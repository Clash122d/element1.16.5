// 
// Decompiled by Procyon v0.6.0
// 

package com.janboerman.invsee.spigot;

import org.bukkit.Server;
import com.janboerman.invsee.spigot.internal.version.LegacyVersions;
import com.janboerman.invsee.spigot.internal.version.SupportedServerSoftware;
import com.janboerman.invsee.spigot.internal.version.ServerSoftware;
import com.janboerman.invsee.spigot.internal.OpenSpectatorsCache;
import com.janboerman.invsee.spigot.internal.NamesAndUUIDs;
import com.janboerman.invsee.spigot.api.Scheduler;
import org.bukkit.plugin.Plugin;
import com.janboerman.invsee.spigot.api.OfflinePlayerProvider;
import com.janboerman.invsee.spigot.internal.InvseePlatform;

public interface Setup
{
    InvseePlatform platform();
    
    default OfflinePlayerProvider offlinePlayerProvider() {
        return OfflinePlayerProvider.Dummy.INSTANCE;
    }
    
    default Setup setup(final Plugin plugin, final Scheduler scheduler, final NamesAndUUIDs lookup, final OpenSpectatorsCache cache) {
        final Server server = plugin.getServer();
        final ServerSoftware serverSoftware = ServerSoftware.detect(server);
        if (serverSoftware == null) {
            throw new RuntimeException(SupportedServerSoftware.getUnsupportedPlatformMessage(server));
        }
        final SetupProvider provider = SetupImpl.SUPPORTED.getImplementationProvider(serverSoftware);
        if (provider == null) {
            final String supportedVersionsMessage = SetupImpl.SUPPORTED.getUnsupportedVersionMessage(serverSoftware.getPlatform(), server);
            final String legacyVersionsMessage = LegacyVersions.getLegacyVersionMessage(serverSoftware.getVersion());
            if (legacyVersionsMessage != null) {
                plugin.getLogger().severe(legacyVersionsMessage);
            }
            throw new RuntimeException(supportedVersionsMessage);
        }
        return provider.provide(plugin, lookup, scheduler, cache);
    }
}
