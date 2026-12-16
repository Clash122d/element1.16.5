// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.comets.watcher.handler;

import org.bukkit.event.player.PlayerBucketFillEvent;
import org.bukkit.event.EventPriority;
import org.bukkit.event.EventHandler;
import org.bukkit.Location;
import org.bukkit.event.player.PlayerBucketEmptyEvent;
import org.bukkit.event.HandlerList;
import ru.elementcraft.commons.__libraries__.com.google.inject.Inject;
import kotlin.jvm.internal.Intrinsics;
import ru.elementcraft.commons.__libraries__.com.google.inject.assistedinject.Assisted;
import ru.elementcraft.comets.comet.Comet;
import ru.elementcraft.commons.paper.area.Area;
import ru.elementcraft.comets.configuration.Configuration;
import ru.elementcraft.commons.universal.configuration.provider.ConfigurationProvider;
import org.bukkit.plugin.Plugin;
import org.jetbrains.annotations.NotNull;
import org.bukkit.Server;
import kotlin.Metadata;
import org.bukkit.event.Listener;

@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000B
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0003
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0010\u0002
                                                   \u0002\b\u0003
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000\u0018\u00002\u00020\u0001B1\b\u0007\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020
                                                   0	¢\u0006\u0004\b\u000b\u0010\fJ\u0006\u0010\u000f\u001a\u00020\u0010J\u0006\u0010\u0011\u001a\u00020\u0010J\u0010\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0014H\u0007J\u0010\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0016H\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020
                                                   0	X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002
                                                   \u0000¨\u0006\u0017""" }, d2 = { "Lru/elementcraft/comets/watcher/handler/CometLiquidProtectionHandler;", "Lorg/bukkit/event/Listener;", "comet", "Lru/elementcraft/comets/comet/Comet;", "server", "Lorg/bukkit/Server;", "plugin", "Lorg/bukkit/plugin/Plugin;", "configurationProvider", "Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;", "Lru/elementcraft/comets/configuration/Configuration;", "<init>", "(Lru/elementcraft/comets/comet/Comet;Lorg/bukkit/Server;Lorg/bukkit/plugin/Plugin;Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;)V", "area", "Lru/elementcraft/commons/paper/area/Area;", "start", "", "stop", "onPlayerBucketEmpty", "event", "Lorg/bukkit/event/player/PlayerBucketEmptyEvent;", "onPlayerBucketFill", "Lorg/bukkit/event/player/PlayerBucketFillEvent;", "element-comets" })
public final class CometLiquidProtectionHandler implements Listener
{
    @NotNull
    private final Server server;
    @NotNull
    private final Plugin plugin;
    @NotNull
    private final ConfigurationProvider<Configuration> configurationProvider;
    @NotNull
    private final Area area;
    
    @Inject
    public CometLiquidProtectionHandler(@Assisted @NotNull final Comet comet, @NotNull final Server server, @NotNull final Plugin plugin, @NotNull final ConfigurationProvider<Configuration> configurationProvider) {
        Intrinsics.checkNotNullParameter((Object)comet, "comet");
        Intrinsics.checkNotNullParameter((Object)server, "server");
        Intrinsics.checkNotNullParameter((Object)plugin, "plugin");
        Intrinsics.checkNotNullParameter((Object)configurationProvider, "configurationProvider");
        this.server = server;
        this.plugin = plugin;
        this.configurationProvider = configurationProvider;
        this.area = new Area(comet.getCraterCenter(), comet.getConfig().getCrater().getRegenerationWidth(), comet.getConfig().getCrater().getRegenerationLength(), comet.getConfig().getCrater().getRegenerationHeight());
    }
    
    public final void start() {
        this.server.getPluginManager().registerEvents((Listener)this, this.plugin);
    }
    
    public final void stop() {
        HandlerList.unregisterAll((Listener)this);
    }
    
    @EventHandler(priority = EventPriority.LOW, ignoreCancelled = true)
    public final void onPlayerBucketEmpty(@NotNull final PlayerBucketEmptyEvent event) {
        Intrinsics.checkNotNullParameter((Object)event, "event");
        final Area area = this.area;
        final Location location = event.getBlockClicked().getLocation();
        Intrinsics.checkNotNullExpressionValue((Object)location, "getLocation(...)");
        if (area.contains(location)) {
            event.setCancelled(true);
            event.getPlayer().sendMessage(((Configuration)this.configurationProvider.get()).getMessages().getOnBucketBlocked().getComponent());
        }
    }
    
    @EventHandler(priority = EventPriority.LOW, ignoreCancelled = true)
    public final void onPlayerBucketFill(@NotNull final PlayerBucketFillEvent event) {
        Intrinsics.checkNotNullParameter((Object)event, "event");
        final Area area = this.area;
        final Location location = event.getBlockClicked().getLocation();
        Intrinsics.checkNotNullExpressionValue((Object)location, "getLocation(...)");
        if (area.contains(location)) {
            event.setCancelled(true);
            event.getPlayer().sendMessage(((Configuration)this.configurationProvider.get()).getMessages().getOnBucketBlocked().getComponent());
        }
    }
}
