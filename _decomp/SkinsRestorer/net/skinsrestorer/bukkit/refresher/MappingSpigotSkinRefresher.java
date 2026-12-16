// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.bukkit.refresher;

import net.skinsrestorer.bukkit.mappings.ViaPacketData;
import java.util.function.Predicate;
import org.bukkit.entity.Player;
import net.skinsrestorer.shadow.javax.inject.Inject;
import java.util.Optional;
import net.skinsrestorer.bukkit.utils.MappingManager;
import net.skinsrestorer.shared.log.SRLogger;
import org.bukkit.Server;
import net.skinsrestorer.bukkit.mappings.IMapping;

public class MappingSpigotSkinRefresher implements SkinRefresher
{
    private final IMapping mapping;
    private final ViaRefreshProvider viaProvider;
    
    @Inject
    public MappingSpigotSkinRefresher(final Server server, final SRLogger logger, final ViaRefreshProvider viaProvider) {
        this.viaProvider = viaProvider;
        final Optional<IMapping> mapping = MappingManager.getMapping(server);
        if (mapping.isPresent() ^ true) {
            logger.severe(String.format("Your Minecraft version (%s) is not supported by this version of SkinsRestorer! Is there a newer version available? If not, join our discord server!", MappingManager.getVersion(server)));
            throw new IllegalStateException("No mapping found for this server version!");
        }
        this.mapping = mapping.get();
    }
    
    @Override
    public void refresh(final Player player) {
        this.mapping.accept(player, this.viaProvider);
    }
}
