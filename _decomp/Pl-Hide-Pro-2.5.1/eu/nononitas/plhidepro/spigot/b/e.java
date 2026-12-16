// 
// Decompiled by Procyon v0.6.0
// 

package eu.nononitas.plhidepro.spigot.b;

import java.util.Iterator;
import org.bukkit.event.player.PlayerCommandPreprocessEvent;
import org.bukkit.event.server.ServerCommandEvent;
import org.bukkit.event.EventHandler;
import org.bukkit.entity.Player;
import org.bukkit.event.player.PlayerLoginEvent;
import org.bukkit.OfflinePlayer;
import org.bukkit.plugin.Plugin;
import org.bukkit.Bukkit;
import eu.nononitas.plhidepro.spigot.PlHideProSpigot;
import org.bukkit.scheduler.BukkitRunnable;
import org.bukkit.scheduler.BukkitTask;
import java.util.List;
import org.bukkit.event.Listener;

public class e implements Listener
{
    public static List<String> a;
    private static BukkitTask b;
    
    public static void a() {
        if (e.b != null) {
            return;
        }
        e.b = new BukkitRunnable() {
            public void run() {
                if (PlHideProSpigot.e().getConfig().getBoolean("op-protection")) {
                    Bukkit.getOperators().forEach(offlinePlayer -> {
                        if (!e.a.contains(offlinePlayer.getName())) {
                            offlinePlayer.setOp(false);
                            if (offlinePlayer.isOnline() && offlinePlayer.getPlayer() != null) {
                                Bukkit.getScheduler().runTask((Plugin)PlHideProSpigot.e(), () -> offlinePlayer2.getPlayer().kickPlayer(PlHideProSpigot.a("unauthorized-operator-kick-message")));
                            }
                        }
                    });
                }
            }
        }.runTaskTimerAsynchronously((Plugin)PlHideProSpigot.e(), 0L, 20L);
    }
    
    @EventHandler
    public void a(final PlayerLoginEvent playerLoginEvent) {
        final Player player = playerLoginEvent.getPlayer();
        if (player.isOp() && PlHideProSpigot.e().getConfig().getBoolean("op-protection") && !PlHideProSpigot.e().getConfig().getStringList("allowed-operators").contains(player.getName())) {
            final String a = PlHideProSpigot.a("unauthorized-operator-kick-message");
            playerLoginEvent.setResult(PlayerLoginEvent.Result.KICK_OTHER);
            playerLoginEvent.setKickMessage(a);
            PlHideProSpigot.e().getServer().getConsoleSender().sendMessage(a);
            player.setOp(false);
        }
    }
    
    @EventHandler
    public void a(final ServerCommandEvent serverCommandEvent) {
        if ((serverCommandEvent.getCommand().toLowerCase().startsWith("op ") || serverCommandEvent.getCommand().toLowerCase().startsWith("minecraft:op ")) && PlHideProSpigot.e().getConfig().getBoolean("op-protection") && this.a(serverCommandEvent.getCommand())) {
            serverCommandEvent.getSender().sendMessage(PlHideProSpigot.a("op-message"));
            serverCommandEvent.setCancelled(true);
        }
    }
    
    @EventHandler
    public void a(final PlayerCommandPreprocessEvent playerCommandPreprocessEvent) {
        if ((playerCommandPreprocessEvent.getPlayer().isOp() || playerCommandPreprocessEvent.getPlayer().hasPermission("*")) && (playerCommandPreprocessEvent.getMessage().toLowerCase().startsWith("/op ") || playerCommandPreprocessEvent.getMessage().toLowerCase().startsWith("/minecraft:op ")) && PlHideProSpigot.e().getConfig().getBoolean("op-protection") && this.a(playerCommandPreprocessEvent.getMessage())) {
            playerCommandPreprocessEvent.getPlayer().sendMessage(PlHideProSpigot.a("op-message"));
            playerCommandPreprocessEvent.setCancelled(true);
        }
    }
    
    private boolean a(String replaceFirst) {
        if (replaceFirst.charAt(0) == '/') {
            replaceFirst = replaceFirst.replaceFirst("/", "");
        }
        for (final String s : e.a) {
            if (replaceFirst.equalsIgnoreCase("op " + s) || replaceFirst.equalsIgnoreCase("minecraft:op " + s)) {
                return false;
            }
        }
        return true;
    }
    
    static {
        e.a = PlHideProSpigot.e().getConfig().getStringList("allowed-operators");
    }
}
