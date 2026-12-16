// 
// Decompiled by Procyon v0.6.0
// 

package net.axay.antidisconnectspam.events;

import org.bukkit.Bukkit;
import java.util.Iterator;
import net.axay.antidisconnectspam.config.MainConfig;
import org.bukkit.event.EventPriority;
import org.bukkit.event.EventHandler;
import org.bukkit.plugin.Plugin;
import net.axay.antidisconnectspam.main.Manager;
import org.bukkit.scheduler.BukkitRunnable;
import org.bukkit.event.player.PlayerKickEvent;
import java.util.Collections;
import java.util.HashMap;
import org.bukkit.event.Event;
import org.bukkit.entity.Player;
import java.util.Map;
import org.bukkit.event.Listener;

public class DisconnectSpam implements Listener
{
    private Map<Player, Event> inKickProcessPlayers;
    
    public DisconnectSpam() {
        this.inKickProcessPlayers = Collections.synchronizedMap(new HashMap<Player, Event>());
    }
    
    @EventHandler(priority = EventPriority.LOWEST)
    public void onEarlyKick(final PlayerKickEvent e) {
        if (isDisconnectSpamKick(e)) {
            this.inKickProcessPlayers.put(e.getPlayer(), (Event)e);
            new BukkitRunnable() {
                public void run() {
                    DisconnectSpam.this.inKickProcessPlayers.remove(e.getPlayer());
                }
            }.runTaskLaterAsynchronously((Plugin)Manager.getPlugin(), 200L);
        }
    }
    
    @EventHandler(priority = EventPriority.HIGHEST)
    public void onKick(final PlayerKickEvent e) {
        final Player p = e.getPlayer();
        final MainConfig mainConfig = Manager.getPlugin().getPluginConfigManager().getMainConfig();
        if (mainConfig.isDisableKick()) {
            boolean isDisconnectSpamKick = this.inKickProcessPlayers.containsKey(p);
            this.inKickProcessPlayers.remove(p);
            if (!isDisconnectSpamKick) {
                isDisconnectSpamKick = isDisconnectSpamKick(e);
            }
            if (isDisconnectSpamKick) {
                e.setCancelled(true);
                if (mainConfig.isSendWarnMessage()) {
                    if (mainConfig.getWarnMessage() != null) {
                        p.sendMessage(mainConfig.getWarnMessage().replaceAll("&", "§"));
                    }
                    else {
                        warnConfigProblem();
                        p.sendMessage("§cHey, §7stop spamming!");
                    }
                }
            }
        }
        else if (mainConfig.isChangeKickReason()) {
            boolean isDisconnectSpamKick = this.inKickProcessPlayers.containsKey(p);
            this.inKickProcessPlayers.remove(p);
            if (!isDisconnectSpamKick) {
                isDisconnectSpamKick = isDisconnectSpamKick(e);
            }
            if (isDisconnectSpamKick) {
                if (mainConfig.getChangedKickReason() != null) {
                    e.setReason(mainConfig.getChangedKickReason().replaceAll("&", "§"));
                }
                else {
                    warnConfigProblem();
                    e.setReason("§cHey, §7stop spamming!");
                }
            }
        }
    }
    
    private static boolean isDisconnectSpamKick(final PlayerKickEvent e) {
        final Player p = e.getPlayer();
        final MainConfig mainConfig = Manager.getPlugin().getPluginConfigManager().getMainConfig();
        boolean isDisconnectSpamKick = false;
        if (mainConfig.getDisabledKicks() != null) {
            for (final String disabledKick : mainConfig.getDisabledKicks()) {
                if (disabledKick.toLowerCase().contains(e.getReason().toLowerCase())) {
                    isDisconnectSpamKick = true;
                    break;
                }
            }
        }
        else {
            warnConfigProblem();
        }
        return isDisconnectSpamKick;
    }
    
    private static void warnConfigProblem() {
        Bukkit.getLogger().warning("[AntiDisconnectSpam] There is a problem in your config.json file! A needed element is missing or wrongly defined!");
    }
}
