// 
// Decompiled by Procyon v0.6.0
// 

package net.diecode.killermoney.functions;

import net.diecode.killermoney.compatibility.actionbar.ActionBar_v1_16_R3;
import org.bukkit.plugin.PluginManager;
import net.diecode.killermoney.objects.KMPlayer;
import org.bukkit.event.Event;
import net.diecode.killermoney.configs.DefaultConfig;
import net.diecode.killermoney.managers.KMPlayerManager;
import org.bukkit.entity.Player;
import org.bukkit.plugin.Plugin;
import net.diecode.killermoney.BukkitMain;
import org.bukkit.Bukkit;
import net.diecode.killermoney.events.KMSendActionBarMessageEvent;
import org.bukkit.event.EventHandler;
import net.diecode.killermoney.managers.LanguageManager;
import net.diecode.killermoney.enums.LanguageString;
import net.diecode.killermoney.events.KMSendMessageEvent;
import org.bukkit.scheduler.BukkitTask;
import java.util.UUID;
import java.util.HashMap;
import net.diecode.killermoney.interfaces.IActionBar;
import org.bukkit.event.Listener;

public class MessageHandler implements Listener
{
    private static IActionBar actionBar;
    private static final HashMap<UUID, BukkitTask> timers;
    
    @EventHandler
    public void onSendMessage(final KMSendMessageEvent e) {
        e.getPlayer().sendMessage(LanguageManager.cGet(LanguageString.GENERAL_PREFIX, new Object[0]) + e.getMessage());
    }
    
    @EventHandler
    public void onActionBarMessage(final KMSendActionBarMessageEvent e) {
        final UUID puuid = e.getPlayer().getUniqueId();
        if (MessageHandler.timers.containsKey(puuid)) {
            final BukkitTask task = MessageHandler.timers.get(puuid);
            task.cancel();
        }
        final BukkitTask task = Bukkit.getScheduler().runTaskTimer((Plugin)BukkitMain.getInstance(), (Runnable)new Runnable() {
            @Override
            public void run() {
                MessageHandler.actionBar.sendActionBarMessage(e.getPlayer(), e.getMessage());
            }
        }, 0L, 20L);
        MessageHandler.timers.put(puuid, task);
        Bukkit.getScheduler().runTaskLater((Plugin)BukkitMain.getInstance(), () -> {
            if (MessageHandler.timers.containsKey(puuid)) {
                MessageHandler.timers.get(puuid).cancel();
            }
        }, e.getDuration() * 20L);
    }
    
    public static void process(final Player player, final String message) {
        final KMPlayer kmp = KMPlayerManager.getKMPlayer(player);
        final PluginManager pm = Bukkit.getPluginManager();
        if (kmp == null) {
            return;
        }
        switch (DefaultConfig.getMessageMethod()) {
            case ACTION_BAR: {
                pm.callEvent((Event)new KMSendActionBarMessageEvent(player, message, 3));
                break;
            }
            case CHAT: {
                pm.callEvent((Event)new KMSendMessageEvent(player, message));
                break;
            }
        }
    }
    
    public static void initActionBar() {
        MessageHandler.actionBar = new ActionBar_v1_16_R3();
    }
    
    static {
        timers = new HashMap<UUID, BukkitTask>();
    }
}
