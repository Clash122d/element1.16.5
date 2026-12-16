// 
// Decompiled by Procyon v0.6.0
// 

package com.dbsoftwares.djp.spigot.listeners;

import org.bukkit.event.player.PlayerKickEvent;
import org.bukkit.event.player.PlayerEvent;
import org.bukkit.event.player.PlayerQuitEvent;
import org.bukkit.event.EventHandler;
import java.util.Optional;
import org.bukkit.entity.Player;
import com.dbsoftwares.djp.spigot.slots.SlotResizer;
import be.dieterblancke.configuration.api.IConfiguration;
import java.util.Comparator;
import java.util.concurrent.ExecutionException;
import com.dbsoftwares.djp.spigot.slots.SlotLimit;
import java.util.concurrent.CompletableFuture;
import com.dbsoftwares.djp.spigot.DonatorJoinPlus;
import org.bukkit.event.player.PlayerLoginEvent;
import org.bukkit.event.Listener;

public class SlotListener implements Listener
{
    @EventHandler
    public void onPlayerLogin(final PlayerLoginEvent event) {
        final IConfiguration config = DonatorJoinPlus.i().getConfiguration();
        final SlotResizer slotResizer = DonatorJoinPlus.i().getSlotResizer();
        if (!config.getBoolean("slotforcer.enabled") || !event.getResult().equals((Object)PlayerLoginEvent.Result.KICK_FULL)) {
            return;
        }
        final Player player = event.getPlayer();
        final CompletableFuture<String> future = CompletableFuture.supplyAsync(() -> DonatorJoinPlus.i().getStorage().getSlotGroup(player.getUniqueId()));
        try {
            final String slotGroup = future.get();
            if (!slotGroup.equals("none")) {
                final SlotLimit limit = DonatorJoinPlus.i().getSlotLimits().stream().filter(l -> l.getName().equalsIgnoreCase(slotGroup)).findFirst().orElse(null);
                if (limit != null) {
                    if (slotResizer.grantSlot(player.getUniqueId(), limit)) {
                        event.allow();
                    }
                    return;
                }
            }
        }
        catch (final InterruptedException | ExecutionException e) {
            throw new RuntimeException("Could not execute async group request ...", e);
        }
        final Optional<SlotLimit> optionalLimit = DonatorJoinPlus.i().getSlotLimits().stream().filter(l -> player.hasPermission(l.getPermission())).max(Comparator.comparingInt(SlotLimit::getLimit));
        if (optionalLimit.isPresent()) {
            final SlotLimit limit = optionalLimit.get();
            if (slotResizer.grantSlot(player.getUniqueId(), limit)) {
                event.allow();
            }
        }
    }
    
    @EventHandler
    public void onPlayerQuit(final PlayerQuitEvent event) {
        this.handlePlayerLeave((PlayerEvent)event);
    }
    
    @EventHandler
    public void onPlayerKick(final PlayerKickEvent event) {
        this.handlePlayerLeave((PlayerEvent)event);
    }
    
    private void handlePlayerLeave(final PlayerEvent event) {
        final Player player = event.getPlayer();
        DonatorJoinPlus.i().getSlotResizer().removePlayer(player.getUniqueId());
    }
}
