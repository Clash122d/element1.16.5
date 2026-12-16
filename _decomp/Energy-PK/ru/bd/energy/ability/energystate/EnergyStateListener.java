// 
// Decompiled by Procyon v0.6.0
// 

package ru.bd.energy.ability.energystate;

import java.util.HashMap;
import java.util.Iterator;
import org.bukkit.Bukkit;
import org.bukkit.event.EventHandler;
import org.bukkit.entity.Entity;
import com.projectkorra.projectkorra.BendingPlayer;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.plugin.Plugin;
import java.util.UUID;
import org.bukkit.entity.Player;
import java.util.Map;
import org.bukkit.event.Listener;

public class EnergyStateListener implements Listener
{
    private static final Map<Player, Long> ACTIVE_PLAYERS;
    private static final Map<UUID, Long> NO_MAGIC_PLAYERS;
    
    public EnergyStateListener(final Plugin plugin) {
        this.startUpdater(plugin);
    }
    
    public static void addPlayer(final Player player, final long time) {
        EnergyStateListener.ACTIVE_PLAYERS.put(player, time);
    }
    
    public static void removePlayer(final Player player) {
        EnergyStateListener.ACTIVE_PLAYERS.remove(player);
    }
    
    @EventHandler(ignoreCancelled = true)
    public void onPlayerDamagePlayer(final EntityDamageByEntityEvent event) {
        final Entity damager2 = event.getDamager();
        if (damager2 instanceof final Player damager) {
            final Entity entity = event.getEntity();
            if (entity instanceof final Player target) {
                if (!EnergyStateListener.ACTIVE_PLAYERS.containsKey(damager)) {
                    return;
                }
                final BendingPlayer bendingPlayer = BendingPlayer.getBendingPlayer(target.getUniqueId());
                if (bendingPlayer == null) {
                    return;
                }
                if (bendingPlayer.isUnderControlImmunity()) {
                    return;
                }
                EnergyStateListener.NO_MAGIC_PLAYERS.put(target.getUniqueId(), System.currentTimeMillis() + EnergyStateListener.ACTIVE_PLAYERS.get(damager));
                target.sendMessage("§5\u0423 \u0432\u0430\u0441 \u0437\u0430\u0431\u0440\u0430\u043b\u0438 \u0432\u0430\u0448\u0443 \u044d\u043d\u0435\u0440\u0433\u0435\u0442\u0438\u0447\u0435\u0441\u043a\u0443\u044e \u0441\u0438\u043b\u0443!");
                bendingPlayer.blockChi();
            }
        }
    }
    
    private void startUpdater(final Plugin plugin) {
        Bukkit.getScheduler().runTaskTimer(plugin, () -> {
            final Iterator<Map.Entry<UUID, Long>> iterator = EnergyStateListener.NO_MAGIC_PLAYERS.entrySet().iterator();
            while (iterator.hasNext()) {
                final Map.Entry<UUID, Long> entry = iterator.next();
                final BendingPlayer bendingPlayer = BendingPlayer.getBendingPlayer((UUID)entry.getKey());
                if (entry.getValue() < System.currentTimeMillis()) {
                    iterator.remove();
                    if (bendingPlayer == null) {
                        continue;
                    }
                    else {
                        bendingPlayer.unblockChi();
                    }
                }
                else if (bendingPlayer == null) {
                    continue;
                }
                else {
                    final Player player = bendingPlayer.getPlayer();
                    if (player == null) {
                        continue;
                    }
                    else if (!bendingPlayer.isChiBlocked()) {
                        bendingPlayer.blockChi();
                    }
                    else {
                        continue;
                    }
                }
            }
        }, 0L, 5L);
    }
    
    static {
        ACTIVE_PLAYERS = new HashMap<Player, Long>();
        NO_MAGIC_PLAYERS = new HashMap<UUID, Long>();
    }
}
