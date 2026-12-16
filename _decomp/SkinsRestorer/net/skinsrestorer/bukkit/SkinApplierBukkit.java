// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.bukkit;

import net.skinsrestorer.shadow.javax.inject.Inject;
import net.skinsrestorer.bukkit.utils.MultiPaperUtil;
import java.util.Collection;
import org.bukkit.plugin.Plugin;
import java.util.Iterator;
import net.skinsrestorer.bukkit.paper.PaperSkinApplier;
import net.skinsrestorer.shared.utils.ReflectionUtil;
import net.skinsrestorer.api.event.SkinsRestorerEvent;
import net.skinsrestorer.shared.api.event.SkinApplyEventImpl;
import net.skinsrestorer.api.property.SkinProperty;
import net.skinsrestorer.bukkit.spigot.SpigotPassengerUtil;
import net.skinsrestorer.bukkit.refresher.SkinRefresher;
import net.skinsrestorer.shared.api.event.EventBusImpl;
import org.bukkit.Server;
import net.skinsrestorer.bukkit.utils.SkinApplyBukkitAdapter;
import org.bukkit.entity.Player;
import net.skinsrestorer.shared.api.SkinApplierAccess;

public class SkinApplierBukkit implements SkinApplierAccess<Player>
{
    private final SkinApplyBukkitAdapter applyAdapter;
    private final SRBukkitAdapter adapter;
    private final Server server;
    private final EventBusImpl eventBus;
    private final SkinRefresher refresh;
    private final SpigotPassengerUtil passengerUtil;
    
    @Override
    public void applySkin(final Player player, final SkinProperty property) {
        if (!player.isOnline()) {
            return;
        }
        this.adapter.runAsync(() -> {
            final SkinApplyEventImpl applyEvent = new SkinApplyEventImpl(player, property);
            this.eventBus.callEvent(applyEvent);
            if (!applyEvent.isCancelled()) {
                this.adapter.runSyncToPlayer(player, () -> this.applySkinSync(player, applyEvent.getProperty()));
            }
        });
    }
    
    public void applySkinSync(final Player player, final SkinProperty property) {
        if (!player.isOnline()) {
            return;
        }
        if (SpigotPassengerUtil.isAvailable()) {
            this.passengerUtil.ejectPassengers(player);
        }
        if (ReflectionUtil.classExists("com.destroystokyo.paper.profile.PlayerProfile") && PaperSkinApplier.hasProfileMethod()) {
            PaperSkinApplier.applySkin(player, property);
            return;
        }
        this.applyAdapter.applyProperty(player, property);
        for (final Player otherPlayer : this.getOnlinePlayers()) {
            if (!otherPlayer.getUniqueId().equals(player.getUniqueId())) {
                if (!otherPlayer.canSee(player)) {
                    continue;
                }
                this.hideAndShow(otherPlayer, player);
            }
        }
        this.refresh.refresh(player);
    }
    
    private void hideAndShow(final Player player, final Player other) {
        try {
            player.hidePlayer((Plugin)this.adapter.getPluginInstance(), other);
        }
        catch (final NoSuchMethodError ignored) {
            player.hidePlayer(other);
        }
        try {
            player.showPlayer((Plugin)this.adapter.getPluginInstance(), other);
        }
        catch (final NoSuchMethodError ignored) {
            player.showPlayer(other);
        }
    }
    
    private Collection<? extends Player> getOnlinePlayers() {
        try {
            return MultiPaperUtil.getOnlinePlayers();
        }
        catch (final Throwable e) {
            return this.server.getOnlinePlayers();
        }
    }
    
    @Inject
    public SkinApplierBukkit(final SkinApplyBukkitAdapter applyAdapter, final SRBukkitAdapter adapter, final Server server, final EventBusImpl eventBus, final SkinRefresher refresh, final SpigotPassengerUtil passengerUtil) {
        this.applyAdapter = applyAdapter;
        this.adapter = adapter;
        this.server = server;
        this.eventBus = eventBus;
        this.refresh = refresh;
        this.passengerUtil = passengerUtil;
    }
}
