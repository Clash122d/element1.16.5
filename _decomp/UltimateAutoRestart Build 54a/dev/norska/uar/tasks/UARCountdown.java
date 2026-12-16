// 
// Decompiled by Procyon v0.6.0
// 

package dev.norska.uar.tasks;

import java.util.concurrent.TimeUnit;
import dev.norska.uar.utils.WebhookSender;
import dev.norska.uar.api.UARRestartEvent;
import java.util.Iterator;
import java.io.IOException;
import java.io.OutputStream;
import java.io.DataOutputStream;
import java.io.ByteArrayOutputStream;
import dev.norska.uar.utils.InnerAPI;
import dev.norska.niridiumcolorapi.IridiumColorAPI;
import org.bukkit.command.CommandSender;
import dev.norska.uar.perms.UARPerm;
import org.bukkit.entity.Player;
import org.bukkit.plugin.Plugin;
import org.bukkit.event.Event;
import dev.norska.uar.api.UARAutoDelayEvent;
import org.bukkit.scheduler.BukkitRunnable;
import org.bukkit.Bukkit;
import dev.norska.uar.api.UARAPI;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import dev.norska.uar.UltimateAutoRestart;

public class UARCountdown
{
    private final UltimateAutoRestart main;
    private ScheduledExecutorService scheduler;
    
    public UARCountdown(final UltimateAutoRestart main) {
        this.scheduler = Executors.newScheduledThreadPool(1);
        this.main = main;
    }
    
    public void stopRestart() {
        this.scheduler.shutdownNow();
        this.scheduler = null;
    }
    
    public Boolean isRunning() {
        if (this.scheduler != null) {
            return true;
        }
        return false;
    }
    
    public void scheduleRestart() {
        if (!this.isRunning()) {
            this.scheduler = Executors.newScheduledThreadPool(1);
        }
        final Runnable restartRunnable = () -> {
            UARAPI.setInterval(this.main, UARAPI.getInterval(this.main) - 1);
            final int interval = UARAPI.getInterval(this.main);
            if (this.main.getNHandler().getCacheHandler().getDelayRestart() && interval == this.main.getNHandler().getCacheHandler().getDelayRestartCheckAtSeconds() && Bukkit.getOnlinePlayers().size() >= this.main.getNHandler().getCacheHandler().getDelayRestartMinimumPlayers()) {
                new BukkitRunnable() {
                    private final /* synthetic */ int val$interval;
                    
                    public void run() {
                        try {
                            final UARAutoDelayEvent event1 = new UARAutoDelayEvent(this.val$interval + UARCountdown.this.main.getNHandler().getCacheHandler().getDelayRestartBySeconds());
                            Bukkit.getPluginManager().callEvent((Event)event1);
                        }
                        catch (final Exception ex) {
                            ex.printStackTrace();
                        }
                    }
                }.runTaskLater((Plugin)this.main, 1L);
                UARAPI.setInterval(this.main, interval + this.main.getNHandler().getCacheHandler().getDelayRestartBySeconds());
                Bukkit.getOnlinePlayers().iterator();
                final Iterator iterator;
                while (iterator.hasNext()) {
                    final Player p = iterator.next();
                    if (p.hasPermission((String)this.main.getPermHandler().getPermMap().get(UARPerm.STAFF_NOTIFY_DELAY))) {
                        this.main.getNHandler().getMessageFeedbackHandler().sendMessage(this.main, (CommandSender)p, "EVENT_RESTART_DELAY_STAFF", this.main.getNUtils().convertSecondsToFormattedString(this.main, this.main.getNHandler().getCacheHandler().getDelayRestartBySeconds()));
                        this.main.getNHandler().getSoundFeedbackHandler().playSound(this.main, (CommandSender)p, "EVENT_RESTART_DELAY_STAFF");
                    }
                    else {
                        this.main.getNHandler().getMessageFeedbackHandler().sendMessage(this.main, (CommandSender)p, "EVENT_RESTART_DELAY_GLOBAL", this.main.getNUtils().convertSecondsToFormattedString(this.main, this.main.getNHandler().getCacheHandler().getDelayRestartBySeconds()));
                        this.main.getNHandler().getSoundFeedbackHandler().playSound(this.main, (CommandSender)p, "EVENT_RESTART_DELAY_GLOBAL");
                    }
                }
            }
            if (this.main.getNHandler().getCacheHandler().getIntervalMessages().contains(Integer.toString(interval))) {
                if (this.main.getNHandler().getConfigurationHandler().getMsgFile().getBoolean("messages.EVENT_INTERVAL_CONSOLE.chatMessage.enabled")) {
                    this.main.getNHandler().getConfigurationHandler().getMsgFile().getStringList("messages.EVENT_INTERVAL_CONSOLE.chatMessage.content").iterator();
                    final Iterator iterator2;
                    while (iterator2.hasNext()) {
                        final String line = iterator2.next();
                        Bukkit.getConsoleSender().sendMessage(IridiumColorAPI.process(line).replace("{PREFIX}", this.main.prefix).replace("{0}", this.main.getNUtils().convertSecondsToFormattedString(this.main, interval)));
                    }
                }
                Bukkit.getOnlinePlayers().iterator();
                final Iterator iterator3;
                while (iterator3.hasNext()) {
                    final Player p2 = iterator3.next();
                    this.main.getNHandler().getMessageFeedbackHandler().sendMessage(this.main, (CommandSender)p2, "EVENT_INTERVAL_GLOBAL", this.main.getNUtils().convertSecondsToFormattedString(this.main, interval));
                }
            }
            if (this.main.getNHandler().getCacheHandler().getIntervalSounds().contains(Integer.toString(interval))) {
                Bukkit.getOnlinePlayers().iterator();
                final Iterator iterator4;
                while (iterator4.hasNext()) {
                    final Player p3 = iterator4.next();
                    this.main.getNHandler().getSoundFeedbackHandler().playSound(this.main, (CommandSender)p3, "EVENT_INTERVAL_GLOBAL");
                }
            }
            if (this.main.getNHandler().getCacheHandler().getTimedCommands().containsKey(interval)) {
                final String commandToExecute = this.main.getNHandler().getCacheHandler().getTimedCommands().get(interval);
                if (InnerAPI.isDaySpecific(commandToExecute)) {
                    final String specificDay = InnerAPI.getDaySpecificDay(commandToExecute);
                    if (specificDay.equalsIgnoreCase(this.main.getNHandler().getCacheHandler().getToday())) {
                        final String commandWithoutDay = InnerAPI.stripDay(commandToExecute, specificDay);
                        new BukkitRunnable() {
                            private final /* synthetic */ String val$commandWithoutDay;
                            
                            public void run() {
                                Bukkit.getServer().dispatchCommand((CommandSender)Bukkit.getConsoleSender(), this.val$commandWithoutDay);
                            }
                        }.runTaskLater((Plugin)this.main, 1L);
                    }
                }
                else {
                    new BukkitRunnable() {
                        private final /* synthetic */ String val$commandToExecute;
                        
                        public void run() {
                            Bukkit.getServer().dispatchCommand((CommandSender)Bukkit.getConsoleSender(), this.val$commandToExecute);
                        }
                    }.runTaskLater((Plugin)this.main, 1L);
                }
            }
            if (this.main.getNHandler().getCacheHandler().getTimedBungeeCommands().containsKey(interval)) {
                final String commandToExecute2 = this.main.getNHandler().getCacheHandler().getTimedBungeeCommands().get(interval);
                if (InnerAPI.isDaySpecific(commandToExecute2)) {
                    final String specificDay2 = InnerAPI.getDaySpecificDay(commandToExecute2);
                    if (specificDay2.equalsIgnoreCase(this.main.getNHandler().getCacheHandler().getToday())) {
                        final String commandWithoutDay2 = InnerAPI.stripDay(commandToExecute2, specificDay2);
                        new BukkitRunnable() {
                            private final /* synthetic */ String val$commandWithoutDay;
                            
                            public void run() {
                                boolean executed = false;
                                final ByteArrayOutputStream b = new ByteArrayOutputStream();
                                final DataOutputStream out = new DataOutputStream(b);
                                try {
                                    out.writeUTF(this.val$commandWithoutDay);
                                    for (final Player player : UARCountdown.this.main.getServer().getOnlinePlayers()) {
                                        if (!executed) {
                                            player.sendPluginMessage((Plugin)UARCountdown.this.main, UARCountdown.this.main.getProxyMessageChannel(), b.toByteArray());
                                            executed = true;
                                        }
                                    }
                                }
                                catch (final IOException e) {
                                    e.printStackTrace();
                                }
                            }
                        }.runTaskLater((Plugin)this.main, 1L);
                    }
                }
                else {
                    new BukkitRunnable() {
                        private final /* synthetic */ String val$commandToExecute;
                        
                        public void run() {
                            boolean executed = false;
                            final ByteArrayOutputStream b = new ByteArrayOutputStream();
                            final DataOutputStream out = new DataOutputStream(b);
                            try {
                                out.writeUTF(this.val$commandToExecute);
                                for (final Player player : UARCountdown.this.main.getServer().getOnlinePlayers()) {
                                    if (!executed) {
                                        player.sendPluginMessage((Plugin)UARCountdown.this.main, UARCountdown.this.main.getProxyMessageChannel(), b.toByteArray());
                                        executed = true;
                                    }
                                }
                            }
                            catch (final IOException e) {
                                e.printStackTrace();
                            }
                        }
                    }.runTaskLater((Plugin)this.main, 1L);
                }
            }
            if (interval == 1) {
                new BukkitRunnable() {
                    public void run() {
                        try {
                            final UARRestartEvent event1 = new UARRestartEvent();
                            Bukkit.getPluginManager().callEvent((Event)event1);
                        }
                        catch (final Exception ex) {
                            ex.printStackTrace();
                        }
                    }
                }.runTaskLater((Plugin)this.main, 1L);
            }
            if (interval == 0) {
                if (this.main.getNHandler().getCacheHandler().getWebhookEnabled() && this.main.getNHandler().getCacheHandler().getWebhook_SERVER_RESTART_enabled()) {
                    WebhookSender.sendWebhook(this.main, "SERVER_RESTARTING");
                }
                Bukkit.getOnlinePlayers().iterator();
                final Iterator iterator5;
                while (iterator5.hasNext()) {
                    final Player p4 = iterator5.next();
                    this.main.getNHandler().getMessageFeedbackHandler().sendMessage(this.main, (CommandSender)p4, "EVENT_RESTART_GLOBAL", "");
                    this.main.getNHandler().getSoundFeedbackHandler().playSound(this.main, (CommandSender)p4, "EVENT_RESTART_GLOBAL");
                }
                this.main.getRestartUtils().runRestartCommands();
                this.scheduler.shutdownNow();
            }
            return;
        };
        this.scheduler.scheduleAtFixedRate(restartRunnable, 1L, 1L, TimeUnit.SECONDS);
    }
}
