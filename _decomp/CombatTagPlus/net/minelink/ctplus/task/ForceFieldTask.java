// 
// Decompiled by Procyon v0.6.0
// 

package net.minelink.ctplus.task;

import java.time.Duration;
import java.util.Iterator;
import org.bukkit.entity.Player;
import org.bukkit.plugin.Plugin;
import java.util.HashMap;
import org.bukkit.Location;
import java.util.UUID;
import java.util.Map;
import net.minelink.ctplus.CombatTagPlus;
import org.bukkit.scheduler.BukkitRunnable;

public class ForceFieldTask extends BukkitRunnable
{
    private static final long MAX_MESSAGE_TIME;
    private final CombatTagPlus plugin;
    private final Map<UUID, Location> validLocations;
    private final Map<UUID, Long> messageCooldown;
    
    private ForceFieldTask(final CombatTagPlus plugin) {
        this.validLocations = new HashMap<UUID, Location>();
        this.messageCooldown = new HashMap<UUID, Long>();
        this.plugin = plugin;
    }
    
    public static void run(final CombatTagPlus plugin) {
        new ForceFieldTask(plugin).runTaskTimer((Plugin)plugin, 1L, 1L);
    }
    
    public void run() {
        if (!this.plugin.getSettings().denySafezone()) {
            return;
        }
        for (final Player player : this.plugin.getPlayerCache().getPlayers()) {
            final UUID playerId = player.getUniqueId();
            if (!this.plugin.getTagManager().isTagged(playerId)) {
                continue;
            }
            Location loc = player.getLocation();
            if (this.plugin.getHookManager().isPvpEnabledAt(loc)) {
                final Location safeLoc = this.findSafeLocation(loc);
                if (this.plugin.getHookManager().isPvpEnabledAt(safeLoc)) {
                    loc = safeLoc;
                }
                this.validLocations.put(playerId, loc);
            }
            else {
                if (!this.validLocations.containsKey(playerId)) {
                    continue;
                }
                player.teleport((Location)this.validLocations.get(playerId));
                final Long currentCooldown = this.messageCooldown.computeIfAbsent(player.getUniqueId(), uuid1 -> 0L);
                if (System.currentTimeMillis() - currentCooldown <= ForceFieldTask.MAX_MESSAGE_TIME) {
                    continue;
                }
                this.messageCooldown.put(player.getUniqueId(), System.currentTimeMillis());
                player.sendMessage(this.plugin.getSettings().getNearNonPvpMessage());
            }
        }
    }
    
    private Location findSafeLocation(final Location origin) {
        final Location tmp = origin.clone();
        for (int i = 0; i < 256; ++i) {
            tmp.subtract(0.0, 1.0, 0.0);
            if (tmp.getBlock().getType().isSolid()) {
                return tmp.clone().add(0.0, 1.0, 0.0);
            }
        }
        return origin;
    }
    
    static {
        MAX_MESSAGE_TIME = Duration.ofSeconds(3L).toMillis();
    }
}
