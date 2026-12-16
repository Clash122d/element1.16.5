// 
// Decompiled by Procyon v0.6.0
// 

package dev.norska.uar.tasks;

import java.util.Iterator;
import java.io.IOException;
import org.bukkit.entity.Player;
import java.io.OutputStream;
import java.io.DataOutputStream;
import java.io.ByteArrayOutputStream;
import org.bukkit.plugin.Plugin;
import org.bukkit.command.CommandSender;
import org.bukkit.Bukkit;
import org.bukkit.scheduler.BukkitRunnable;
import dev.norska.uar.utils.InnerAPI;
import dev.norska.uar.UltimateAutoRestart;

public class UARAfterRestart
{
    private final UltimateAutoRestart main;
    private int afterRebootCounter;
    
    public UARAfterRestart(final UltimateAutoRestart main) {
        this.afterRebootCounter = 0;
        this.main = main;
    }
    
    public void startCounter() {
        this.main.getServer().getScheduler().runTaskTimerAsynchronously((Plugin)this.main, () -> {
            ++this.afterRebootCounter;
            if (this.main.getNHandler().getCacheHandler().getAfterRebootTimedCommands().containsKey(this.afterRebootCounter)) {
                final String commandToExecute = this.main.getNHandler().getCacheHandler().getAfterRebootTimedCommands().get(this.afterRebootCounter);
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
            if (this.main.getNHandler().getCacheHandler().getAfterRebootTimedBungeeCommands().containsKey(this.afterRebootCounter)) {
                final String commandToExecute2 = this.main.getNHandler().getCacheHandler().getAfterRebootTimedBungeeCommands().get(this.afterRebootCounter);
                if (InnerAPI.isDaySpecific(commandToExecute2)) {
                    final String specificDay2 = InnerAPI.getDaySpecificDay(commandToExecute2);
                    if (specificDay2.equalsIgnoreCase(this.main.getNHandler().getCacheHandler().getToday())) {
                        final String commandWithoutDay2 = InnerAPI.stripDay(commandToExecute2, specificDay2);
                        boolean executed = false;
                        final ByteArrayOutputStream b = new ByteArrayOutputStream();
                        final DataOutputStream out = new DataOutputStream(b);
                        try {
                            out.writeUTF(commandWithoutDay2);
                            this.main.getServer().getOnlinePlayers().iterator();
                            final Iterator iterator;
                            while (iterator.hasNext()) {
                                final Player player = iterator.next();
                                if (!executed) {
                                    player.sendPluginMessage((Plugin)this.main, this.main.getProxyMessageChannel(), b.toByteArray());
                                    executed = true;
                                }
                            }
                        }
                        catch (final IOException e) {
                            e.printStackTrace();
                        }
                    }
                }
                else {
                    boolean executed2 = false;
                    final ByteArrayOutputStream b2 = new ByteArrayOutputStream();
                    final DataOutputStream out2 = new DataOutputStream(b2);
                    try {
                        out2.writeUTF(commandToExecute2);
                        this.main.getServer().getOnlinePlayers().iterator();
                        final Iterator iterator2;
                        while (iterator2.hasNext()) {
                            final Player player2 = iterator2.next();
                            if (!executed2) {
                                player2.sendPluginMessage((Plugin)this.main, this.main.getProxyMessageChannel(), b2.toByteArray());
                                executed2 = true;
                            }
                        }
                    }
                    catch (final IOException e2) {
                        e2.printStackTrace();
                    }
                }
            }
        }, 20L, 20L);
    }
    
    public int getAfterRebootCounter() {
        return this.afterRebootCounter;
    }
}
