// 
// Decompiled by Procyon v0.6.0
// 

package net.minelink.ctplus.listener;

import ru.elementcraft.commons.__libraries__.com.google.common.collect.ImmutableList;
import org.bukkit.event.EventPriority;
import java.util.HashSet;
import org.bukkit.Material;
import org.bukkit.event.player.PlayerMoveEvent;
import org.bukkit.event.EventHandler;
import org.bukkit.block.Block;
import org.bukkit.entity.Player;
import java.util.Iterator;
import java.util.concurrent.TimeUnit;
import org.bukkit.event.server.PluginDisableEvent;
import java.util.concurrent.Executors;
import ru.elementcraft.commons.__libraries__.com.google.common.util.concurrent.ThreadFactoryBuilder;
import java.util.HashMap;
import java.util.concurrent.ExecutorService;
import org.bukkit.Location;
import java.util.Set;
import java.util.UUID;
import java.util.Map;
import net.minelink.ctplus.CombatTagPlus;
import org.bukkit.block.BlockFace;
import java.util.List;
import org.bukkit.event.Listener;

public final class ForceFieldListener implements Listener
{
    private static final List<BlockFace> ALL_DIRECTIONS;
    private final CombatTagPlus plugin;
    private final Map<UUID, Set<Location>> previousUpdates;
    private final ExecutorService executorService;
    
    public ForceFieldListener(final CombatTagPlus plugin) {
        this.previousUpdates = new HashMap<UUID, Set<Location>>();
        this.executorService = Executors.newSingleThreadExecutor(new ThreadFactoryBuilder().setNameFormat("CombatTagPlus ForceField Thread").build());
        this.plugin = plugin;
    }
    
    @EventHandler
    public void shutdown(final PluginDisableEvent event) {
        if (event.getPlugin() != this.plugin) {
            return;
        }
        this.executorService.shutdown();
        try {
            this.executorService.awaitTermination(Long.MAX_VALUE, TimeUnit.NANOSECONDS);
        }
        catch (final InterruptedException ex) {}
        for (final UUID uuid : this.previousUpdates.keySet()) {
            final Player player = this.plugin.getPlayerCache().getPlayer(uuid);
            if (player == null) {
                continue;
            }
            for (final Location location : this.previousUpdates.get(uuid)) {
                final Block block = location.getBlock();
                player.sendBlockChange(location, block.getType(), block.getData());
            }
        }
    }
    
    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    public void updateViewedBlocks(final PlayerMoveEvent event) {
        if (!this.plugin.getSettings().useForceFields()) {
            return;
        }
        final Location t = event.getTo();
        final Location f = event.getFrom();
        if (t.getBlockX() == f.getBlockX() && t.getBlockY() == f.getBlockY() && t.getBlockZ() == f.getBlockZ()) {
            return;
        }
        final Player player = event.getPlayer();
        this.executorService.submit(() -> {
            final UUID uuid = player.getUniqueId();
            if (!this.plugin.getPlayerCache().isOnline(uuid)) {
                this.previousUpdates.remove(uuid);
            }
            else {
                final Set<Location> changedBlocks = this.getChangedBlocks(player);
                final Material forceFieldMaterial = Material.getMaterial(this.plugin.getSettings().getForceFieldMaterial());
                final byte forceFieldMaterialDamage = this.plugin.getSettings().getForceFieldMaterialDamage();
                Set<Location> removeBlocks;
                if (this.previousUpdates.containsKey(uuid)) {
                    removeBlocks = this.previousUpdates.get(uuid);
                }
                else {
                    removeBlocks = new HashSet<Location>();
                }
                changedBlocks.iterator();
                final Iterator iterator;
                while (iterator.hasNext()) {
                    final Location location = iterator.next();
                    player.sendBlockChange(location, forceFieldMaterial, forceFieldMaterialDamage);
                    removeBlocks.remove(location);
                }
                removeBlocks.iterator();
                final Iterator iterator2;
                while (iterator2.hasNext()) {
                    final Location location2 = iterator2.next();
                    final Block block = location2.getBlock();
                    player.sendBlockChange(location2, block.getType(), block.getData());
                }
                this.previousUpdates.put(uuid, changedBlocks);
            }
        });
    }
    
    private Set<Location> getChangedBlocks(final Player player) {
        final Set<Location> locations = new HashSet<Location>();
        if (!this.plugin.getTagManager().isTagged(player.getUniqueId())) {
            return locations;
        }
        final int r = this.plugin.getSettings().getForceFieldRadius();
        final Location l = player.getLocation();
        final Location loc1 = l.clone().add((double)r, 0.0, (double)r);
        final Location loc2 = l.clone().subtract((double)r, 0.0, (double)r);
        final int topBlockX = Math.max(loc1.getBlockX(), loc2.getBlockX());
        final int bottomBlockX = Math.min(loc1.getBlockX(), loc2.getBlockX());
        final int topBlockZ = Math.max(loc1.getBlockZ(), loc2.getBlockZ());
        final int bottomBlockZ = Math.min(loc1.getBlockZ(), loc2.getBlockZ());
        for (int x = bottomBlockX; x <= topBlockX; ++x) {
            for (int z = bottomBlockZ; z <= topBlockZ; ++z) {
                final Location location = new Location(l.getWorld(), (double)x, l.getY(), (double)z);
                if (!this.plugin.getHookManager().isPvpEnabledAt(location)) {
                    if (this.isPvpSurrounding(location)) {
                        for (int i = -r; i < r; ++i) {
                            final Location loc3 = new Location(location.getWorld(), location.getX(), location.getY(), location.getZ());
                            loc3.setY(loc3.getY() + i);
                            if (loc3.getBlock().getType().equals((Object)Material.AIR)) {
                                locations.add(new Location(loc3.getWorld(), (double)loc3.getBlockX(), (double)loc3.getBlockY(), (double)loc3.getBlockZ()));
                            }
                        }
                    }
                }
            }
        }
        return locations;
    }
    
    private boolean isPvpSurrounding(final Location loc) {
        for (final BlockFace direction : ForceFieldListener.ALL_DIRECTIONS) {
            if (this.plugin.getHookManager().isPvpEnabledAt(loc.getBlock().getRelative(direction).getLocation())) {
                return true;
            }
        }
        return false;
    }
    
    static {
        ALL_DIRECTIONS = (List)ImmutableList.of((Object)BlockFace.NORTH, (Object)BlockFace.EAST, (Object)BlockFace.SOUTH, (Object)BlockFace.WEST);
    }
}
