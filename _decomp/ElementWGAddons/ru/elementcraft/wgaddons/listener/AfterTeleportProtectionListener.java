// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.wgaddons.listener;

import org.bukkit.entity.Entity;
import ru.elementcraft.commons.universal.ExtensionsKt;
import java.time.temporal.TemporalAmount;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.EntityDamageEvent;
import org.bukkit.event.EventPriority;
import org.bukkit.event.EventHandler;
import java.util.Map;
import org.bukkit.event.player.PlayerTeleportEvent;
import ru.elementcraft.commons.__libraries__.jakarta.inject.Inject;
import ru.elementcraft.commons.__libraries__.io.github.blackbaroness.fastutilextender.common.map.FastMap;
import kotlin.jvm.internal.Intrinsics;
import java.time.Instant;
import java.util.UUID;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.objects.Object2ObjectMap;
import ru.elementcraft.wgaddons.configuration.Configuration;
import ru.elementcraft.commons.universal.configuration.provider.ConfigurationProvider;
import org.bukkit.Server;
import org.jetbrains.annotations.NotNull;
import org.bukkit.plugin.Plugin;
import kotlin.Metadata;
import org.bukkit.event.Listener;

@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000L
                                                   \u0002\u0018\u0002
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
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0004
                                                   \u0002\u0010\u0002
                                                   \u0002\b\u0002
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b	\u0010
                                                   J\u0006\u0010\u0014\u001a\u00020\u0015J\u0010\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u0018H\u0007J\u0010\u0010\u0019\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u001aH\u0007R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002
                                                   \u0000R/\u0010\u000b\u001a#\u0012\f\u0012
                                                    \u000e*\u0004\u0018\u00010\r0\r\u0012\f\u0012
                                                    \u000e*\u0004\u0018\u00010\u000f0\u000f0\f¢\u0006\u0002\b\u0010X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u0014\u0010\u0011\u001a\u00020\b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u001b""" }, d2 = { "Lru/elementcraft/wgaddons/listener/AfterTeleportProtectionListener;", "Lorg/bukkit/event/Listener;", "plugin", "Lorg/bukkit/plugin/Plugin;", "server", "Lorg/bukkit/Server;", "configurationProvider", "Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;", "Lru/elementcraft/wgaddons/configuration/Configuration;", "<init>", "(Lorg/bukkit/plugin/Plugin;Lorg/bukkit/Server;Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;)V", "lastTeleports", "Lru/elementcraft/commons/__libraries__/it/unimi/dsi/fastutil/objects/Object2ObjectMap;", "Ljava/util/UUID;", "kotlin.jvm.PlatformType", "Ljava/time/Instant;", "Lorg/jetbrains/annotations/NotNull;", "config", "getConfig", "()Lru/elementcraft/wgaddons/configuration/Configuration;", "setup", "", "onPlayerTeleport", "event", "Lorg/bukkit/event/player/PlayerTeleportEvent;", "onPlayerDamage", "Lorg/bukkit/event/entity/EntityDamageEvent;", "element-wg-addons" })
public final class AfterTeleportProtectionListener implements Listener
{
    @NotNull
    private final Plugin plugin;
    @NotNull
    private final Server server;
    @NotNull
    private final ConfigurationProvider<Configuration> configurationProvider;
    @NotNull
    private final Object2ObjectMap<UUID, Instant> lastTeleports;
    
    @Inject
    public AfterTeleportProtectionListener(@NotNull final Plugin plugin, @NotNull final Server server, @NotNull final ConfigurationProvider<Configuration> configurationProvider) {
        Intrinsics.checkNotNullParameter((Object)plugin, "plugin");
        Intrinsics.checkNotNullParameter((Object)server, "server");
        Intrinsics.checkNotNullParameter((Object)configurationProvider, "configurationProvider");
        this.plugin = plugin;
        this.server = server;
        this.configurationProvider = configurationProvider;
        final Object2ObjectMap map = FastMap.newMap();
        Intrinsics.checkNotNullExpressionValue((Object)map, "newMap(...)");
        this.lastTeleports = (Object2ObjectMap<UUID, Instant>)map;
    }
    
    private final Configuration getConfig() {
        return (Configuration)this.configurationProvider.get();
    }
    
    public final void setup() {
        if (!this.getConfig().getAfterTeleportProtection().getEnabled()) {
            return;
        }
        this.server.getPluginManager().registerEvents((Listener)this, this.plugin);
    }
    
    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    public final void onPlayerTeleport(@NotNull final PlayerTeleportEvent event) {
        Intrinsics.checkNotNullParameter((Object)event, "event");
        ((Map)this.lastTeleports).put(event.getPlayer().getUniqueId(), Instant.now());
    }
    
    @EventHandler(priority = EventPriority.LOW, ignoreCancelled = true)
    public final void onPlayerDamage(@NotNull final EntityDamageEvent event) {
        Intrinsics.checkNotNullParameter((Object)event, "event");
        if (event.getCause() != EntityDamageEvent.DamageCause.FALL) {
            return;
        }
        final Entity entity = event.getEntity();
        Intrinsics.checkNotNullExpressionValue((Object)entity, "getEntity(...)");
        final Entity player = entity;
        if (!(player instanceof Player)) {
            return;
        }
        final UUID uniqueId = ((Player)player).getUniqueId();
        Intrinsics.checkNotNullExpressionValue((Object)uniqueId, "getUniqueId(...)");
        final UUID uuid = uniqueId;
        final Instant instant = (Instant)this.lastTeleports.get((Object)uuid);
        if (instant == null) {
            return;
        }
        final Instant instant2;
        final Instant lastTeleportTime = instant2 = instant;
        final Instant plus = Instant.now().plus((TemporalAmount)this.getConfig().getAfterTeleportProtection().getDuration());
        Intrinsics.checkNotNullExpressionValue((Object)plus, "plus(...)");
        if (ExtensionsKt.isPositive(ExtensionsKt.timeUntil(instant2, plus))) {
            event.setCancelled(true);
        }
        else {
            this.lastTeleports.remove((Object)uuid);
        }
    }
}
