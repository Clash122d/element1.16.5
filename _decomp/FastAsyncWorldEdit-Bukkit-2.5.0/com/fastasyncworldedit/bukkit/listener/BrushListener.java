// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.bukkit.listener;

import com.fastasyncworldedit.core.command.tool.ResettableTool;
import org.bukkit.event.block.Action;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.Location;
import com.fastasyncworldedit.core.command.tool.MovableTool;
import org.bukkit.event.player.PlayerMoveEvent;
import org.bukkit.event.EventPriority;
import org.bukkit.event.EventHandler;
import com.sk89q.worldedit.command.tool.Tool;
import com.sk89q.worldedit.LocalSession;
import com.sk89q.worldedit.bukkit.BukkitPlayer;
import com.fastasyncworldedit.core.command.tool.scroll.ScrollTool;
import com.sk89q.worldedit.entity.Player;
import com.sk89q.worldedit.bukkit.BukkitAdapter;
import org.bukkit.event.player.PlayerItemHeldEvent;
import org.bukkit.Bukkit;
import org.bukkit.plugin.Plugin;
import org.bukkit.event.Listener;

public class BrushListener implements Listener
{
    public BrushListener(final Plugin plugin) {
        Bukkit.getPluginManager().registerEvents((Listener)this, plugin);
    }
    
    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    public void onPlayerItemHoldEvent(final PlayerItemHeldEvent event) {
        final org.bukkit.entity.Player bukkitPlayer = event.getPlayer();
        if (bukkitPlayer.isSneaking()) {
            return;
        }
        final BukkitPlayer player = BukkitAdapter.adapt(bukkitPlayer);
        final LocalSession session = player.getSession();
        final Tool tool = session.getTool(player);
        if (tool instanceof final ScrollTool scrollable) {
            final int slot = event.getNewSlot();
            final int oldSlot = event.getPreviousSlot();
            int ri;
            if ((slot - oldSlot <= 4 && slot - oldSlot > 0) || slot - oldSlot < -4) {
                ri = 1;
            }
            else {
                ri = -1;
            }
            if (scrollable.increment(player, ri)) {
                bukkitPlayer.getInventory().setHeldItemSlot(oldSlot);
            }
        }
    }
    
    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    public void onPlayerMove(final PlayerMoveEvent event) {
        final Location from = event.getFrom();
        final Location to = event.getTo();
        if ((from.getYaw() != to.getYaw() && from.getPitch() != to.getPitch()) || from.getBlockX() != to.getBlockX() || from.getBlockZ() != to.getBlockZ() || from.getBlockY() != to.getBlockY()) {
            final org.bukkit.entity.Player bukkitPlayer = event.getPlayer();
            final Player player = BukkitAdapter.adapt(bukkitPlayer);
            final LocalSession session = player.getSession();
            final Tool tool = session.getTool(player);
            if (tool != null && tool instanceof MovableTool) {
                ((MovableTool)tool).move(player);
            }
        }
    }
    
    @EventHandler(priority = EventPriority.LOWEST)
    public void onPlayerInteract(final PlayerInteractEvent event) {
        final org.bukkit.entity.Player bukkitPlayer = event.getPlayer();
        if (bukkitPlayer.isSneaking()) {
            if (event.getAction() == Action.PHYSICAL) {
                return;
            }
            final Player player = BukkitAdapter.adapt(bukkitPlayer);
            final LocalSession session = player.getSession();
            final Tool tool = session.getTool(player);
            if (tool instanceof ResettableTool && ((ResettableTool)tool).reset()) {
                event.setCancelled(true);
            }
        }
    }
}
