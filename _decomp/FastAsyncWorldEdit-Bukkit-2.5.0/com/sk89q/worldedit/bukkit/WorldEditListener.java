// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.bukkit;

import org.enginehub.piston.Command;
import com.sk89q.worldedit.session.SessionKey;
import com.sk89q.worldedit.event.platform.SessionIdleEvent;
import org.bukkit.event.player.PlayerQuitEvent;
import org.bukkit.block.Block;
import com.sk89q.worldedit.util.Direction;
import com.sk89q.worldedit.world.World;
import com.sk89q.worldedit.extent.Extent;
import com.sk89q.worldedit.util.Location;
import org.bukkit.event.block.Action;
import org.bukkit.inventory.EquipmentSlot;
import org.bukkit.event.Event;
import org.bukkit.event.player.PlayerInteractEvent;
import org.enginehub.piston.CommandManager;
import org.enginehub.piston.inject.InjectedValueStore;
import org.enginehub.piston.inject.InjectedValueAccess;
import java.util.Optional;
import org.bukkit.command.CommandSender;
import org.enginehub.piston.inject.Key;
import org.enginehub.piston.inject.MapBackedValueStore;
import org.bukkit.event.player.PlayerCommandSendEvent;
import com.fastasyncworldedit.core.util.UpdateNotification;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.event.EventPriority;
import org.bukkit.event.EventHandler;
import com.sk89q.worldedit.LocalSession;
import com.sk89q.worldedit.entity.Player;
import com.sk89q.worldedit.extension.platform.Actor;
import com.sk89q.worldedit.session.SessionOwner;
import com.sk89q.worldedit.WorldEdit;
import org.bukkit.event.player.PlayerGameModeChangeEvent;
import org.bukkit.event.Listener;

public class WorldEditListener implements Listener
{
    private final WorldEditPlugin plugin;
    
    public WorldEditListener(final WorldEditPlugin plugin) {
        this.plugin = plugin;
    }
    
    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    public void onGamemode(final PlayerGameModeChangeEvent event) {
        if (!this.plugin.getInternalPlatform().isHookingEvents()) {
            return;
        }
        final Player player = this.plugin.wrapPlayer(event.getPlayer());
        LocalSession session;
        if ((session = WorldEdit.getInstance().getSessionManager().getIfPresent(player)) == null) {
            session = WorldEdit.getInstance().getSessionManager().get(player);
        }
        session.loadDefaults(player, true);
    }
    
    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    public void onJoin(final PlayerJoinEvent event) {
        if (!this.plugin.getInternalPlatform().isHookingEvents()) {
            return;
        }
        BukkitPlayer player = this.plugin.wrapPlayer(event.getPlayer());
        if (player.getPlayer() != event.getPlayer()) {
            player = this.plugin.reCachePlayer(event.getPlayer());
        }
        final LocalSession session;
        if ((session = WorldEdit.getInstance().getSessionManager().getIfPresent(player)) != null) {
            session.loadDefaults(player, true);
        }
        UpdateNotification.doUpdateNotification(player);
    }
    
    @EventHandler(priority = EventPriority.LOW, ignoreCancelled = true)
    public void onPlayerCommandSend(final PlayerCommandSendEvent event) {
        final InjectedValueStore store = MapBackedValueStore.create();
        store.injectValue((Key<Object>)Key.of((Class<T>)Actor.class), context -> Optional.of(this.plugin.wrapCommandSender((CommandSender)event.getPlayer())));
        final CommandManager commandManager = this.plugin.getWorldEdit().getPlatformManager().getPlatformCommandManager().getCommandManager();
        event.getCommands().removeIf(name -> commandManager.getCommand(name).filter(command -> !command.getCondition().satisfied(store)).isPresent());
    }
    
    @EventHandler
    public void onPlayerInteract(final PlayerInteractEvent event) {
        if (!this.plugin.getInternalPlatform().isHookingEvents()) {
            return;
        }
        if (event.useItemInHand() == Event.Result.DENY) {
            return;
        }
        if (event.getHand() == EquipmentSlot.OFF_HAND) {
            return;
        }
        final Player player = this.plugin.wrapPlayer(event.getPlayer());
        final World world = player.getWorld();
        final WorldEdit we = this.plugin.getWorldEdit();
        final Direction direction = BukkitAdapter.adapt(event.getBlockFace());
        final Action action = event.getAction();
        if (action == Action.LEFT_CLICK_BLOCK) {
            final Block clickedBlock = event.getClickedBlock();
            final Location pos = new Location(world, clickedBlock.getX(), clickedBlock.getY(), clickedBlock.getZ());
            if (we.handleBlockLeftClick(player, pos, direction)) {
                event.setCancelled(true);
            }
            if (we.handleArmSwing(player)) {
                event.setCancelled(true);
            }
        }
        else if (action == Action.LEFT_CLICK_AIR) {
            if (we.handleArmSwing(player)) {
                event.setCancelled(true);
            }
        }
        else if (action == Action.RIGHT_CLICK_BLOCK) {
            final Block clickedBlock = event.getClickedBlock();
            final Location pos = new Location(world, clickedBlock.getX(), clickedBlock.getY(), clickedBlock.getZ());
            if (we.handleBlockRightClick(player, pos, direction)) {
                event.setCancelled(true);
            }
            if (we.handleRightClick(player)) {
                event.setCancelled(true);
            }
        }
        else if (action == Action.RIGHT_CLICK_AIR && we.handleRightClick(player)) {
            event.setCancelled(true);
        }
    }
    
    @EventHandler
    public void onPlayerQuit(final PlayerQuitEvent event) {
        this.plugin.getWorldEdit().getEventBus().post(new SessionIdleEvent(new BukkitPlayer.SessionKeyImpl(event.getPlayer())));
    }
}
