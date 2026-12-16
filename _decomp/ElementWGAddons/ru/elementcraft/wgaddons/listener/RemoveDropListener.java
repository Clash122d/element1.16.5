// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.wgaddons.listener;

import org.bukkit.event.player.PlayerAttemptPickupItemEvent;
import org.bukkit.event.EventPriority;
import org.bukkit.event.EventHandler;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Item;
import org.bukkit.event.entity.EntitySpawnEvent;
import ru.elementcraft.commons.__libraries__.jakarta.inject.Inject;
import kotlin.jvm.internal.Intrinsics;
import ru.elementcraft.wgaddons.configuration.Configuration;
import ru.elementcraft.commons.universal.configuration.provider.ConfigurationProvider;
import org.bukkit.Server;
import org.jetbrains.annotations.NotNull;
import org.bukkit.plugin.Plugin;
import kotlin.Metadata;
import org.bukkit.event.Listener;

@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u00006
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0006
                                                   \u0002\u0010\u0002
                                                   \u0002\b\u0002
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b	\u0010
                                                   J\u0006\u0010\u000e\u001a\u00020\u000fJ\u0010\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u0012H\u0007J\u0010\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u0014H\u0007R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u0014\u0010\u000b\u001a\u00020\b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010¨\u0006\u0015""" }, d2 = { "Lru/elementcraft/wgaddons/listener/RemoveDropListener;", "Lorg/bukkit/event/Listener;", "plugin", "Lorg/bukkit/plugin/Plugin;", "server", "Lorg/bukkit/Server;", "configurationProvider", "Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;", "Lru/elementcraft/wgaddons/configuration/Configuration;", "<init>", "(Lorg/bukkit/plugin/Plugin;Lorg/bukkit/Server;Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;)V", "config", "getConfig", "()Lru/elementcraft/wgaddons/configuration/Configuration;", "setup", "", "onEntitySpawn", "event", "Lorg/bukkit/event/entity/EntitySpawnEvent;", "onPlayerPickupItem", "Lorg/bukkit/event/player/PlayerAttemptPickupItemEvent;", "element-wg-addons" })
public final class RemoveDropListener implements Listener
{
    @NotNull
    private final Plugin plugin;
    @NotNull
    private final Server server;
    @NotNull
    private final ConfigurationProvider<Configuration> configurationProvider;
    
    @Inject
    public RemoveDropListener(@NotNull final Plugin plugin, @NotNull final Server server, @NotNull final ConfigurationProvider<Configuration> configurationProvider) {
        Intrinsics.checkNotNullParameter((Object)plugin, "plugin");
        Intrinsics.checkNotNullParameter((Object)server, "server");
        Intrinsics.checkNotNullParameter((Object)configurationProvider, "configurationProvider");
        this.plugin = plugin;
        this.server = server;
        this.configurationProvider = configurationProvider;
    }
    
    private final Configuration getConfig() {
        return (Configuration)this.configurationProvider.get();
    }
    
    public final void setup() {
        if (!this.getConfig().getRemoveDrop().getEnabled()) {
            return;
        }
        this.server.getPluginManager().registerEvents((Listener)this, this.plugin);
    }
    
    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    public final void onEntitySpawn(@NotNull final EntitySpawnEvent event) {
        Intrinsics.checkNotNullParameter((Object)event, "event");
        final Entity entity2 = event.getEntity();
        Intrinsics.checkNotNullExpressionValue((Object)entity2, "getEntity(...)");
        final Entity entity = entity2;
        if (!(entity instanceof Item)) {
            return;
        }
        if (this.getConfig().getRemoveDrop().getExclusions().contains(((Item)entity).getItemStack().getType())) {
            return;
        }
        entity.remove();
    }
    
    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    public final void onPlayerPickupItem(@NotNull final PlayerAttemptPickupItemEvent event) {
        Intrinsics.checkNotNullParameter((Object)event, "event");
        if (!((Configuration)this.configurationProvider.get()).getRemoveDrop().getExclusions().contains(event.getItem().getItemStack().getType())) {
            event.setCancelled(true);
            event.getItem().remove();
        }
    }
}
