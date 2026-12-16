// 
// Decompiled by Procyon v0.6.0
// 

package dev.norska.uar.tasks;

import org.bukkit.command.CommandSender;
import org.bukkit.Bukkit;
import java.util.Iterator;
import java.io.IOException;
import org.bukkit.plugin.Plugin;
import org.bukkit.entity.Player;
import java.io.OutputStream;
import java.io.DataOutputStream;
import java.io.ByteArrayOutputStream;
import dev.norska.uar.utils.InnerAPI;
import java.util.Map;
import org.bukkit.scheduler.BukkitRunnable;
import dev.norska.uar.UltimateAutoRestart;

public class UARRestartCommands
{
    private final UltimateAutoRestart main;
    
    public UARRestartCommands(final UltimateAutoRestart main) {
        this.main = main;
    }
    
    public void runRestartCommands() {
        new BukkitRunnable() {
            public void run() {
                for (final Map.Entry<Integer, String> entry : UARRestartCommands.this.main.getNHandler().getCacheHandler().getDelayedBungeeCommands().entrySet()) {
                    final String commandToExecute = entry.getValue();
                    if (InnerAPI.isDaySpecific(commandToExecute)) {
                        final String specificDay = InnerAPI.getDaySpecificDay(commandToExecute);
                        if (!specificDay.equalsIgnoreCase(UARRestartCommands.this.main.getNHandler().getCacheHandler().getToday())) {
                            continue;
                        }
                        final String commandWithoutDay = InnerAPI.stripDay(commandToExecute, specificDay);
                        new BukkitRunnable() {
                            public void run() {
                                final ByteArrayOutputStream b = new ByteArrayOutputStream();
                                final DataOutputStream out = new DataOutputStream(b);
                                try {
                                    out.writeUTF("TIME:" + entry.getKey() + ":" + commandWithoutDay);
                                    final Iterator iterator = UARRestartCommands.this.main.getServer().getOnlinePlayers().iterator();
                                    if (iterator.hasNext()) {
                                        final Player player = (Player)iterator.next();
                                        player.sendPluginMessage((Plugin)UARRestartCommands.this.main, UARRestartCommands.this.main.getProxyMessageChannel(), b.toByteArray());
                                    }
                                }
                                catch (final IOException e) {
                                    e.printStackTrace();
                                }
                            }
                        }.runTaskLater((Plugin)UARRestartCommands.this.main, 1L);
                    }
                    else {
                        new BukkitRunnable() {
                            public void run() {
                                final ByteArrayOutputStream b = new ByteArrayOutputStream();
                                final DataOutputStream out = new DataOutputStream(b);
                                try {
                                    out.writeUTF("TIME:" + entry.getKey() + ":" + commandToExecute);
                                    final Iterator iterator = UARRestartCommands.this.main.getServer().getOnlinePlayers().iterator();
                                    if (iterator.hasNext()) {
                                        final Player player = (Player)iterator.next();
                                        player.sendPluginMessage((Plugin)UARRestartCommands.this.main, UARRestartCommands.this.main.getProxyMessageChannel(), b.toByteArray());
                                    }
                                }
                                catch (final IOException e) {
                                    e.printStackTrace();
                                }
                            }
                        }.runTaskLater((Plugin)UARRestartCommands.this.main, 1L);
                    }
                }
                for (final String command : UARRestartCommands.this.main.getNHandler().getCacheHandler().getNormalProxyCommands()) {
                    if (InnerAPI.isDaySpecific(command)) {
                        final String specificDay2 = InnerAPI.getDaySpecificDay(command);
                        if (!specificDay2.equalsIgnoreCase(UARRestartCommands.this.main.getNHandler().getCacheHandler().getToday())) {
                            continue;
                        }
                        final String commandWithoutDay2 = InnerAPI.stripDay(command, specificDay2);
                        new BukkitRunnable() {
                            public void run() {
                                final ByteArrayOutputStream b = new ByteArrayOutputStream();
                                final DataOutputStream out = new DataOutputStream(b);
                                try {
                                    out.writeUTF(commandWithoutDay2);
                                    final Iterator iterator = UARRestartCommands.this.main.getServer().getOnlinePlayers().iterator();
                                    if (iterator.hasNext()) {
                                        final Player player = (Player)iterator.next();
                                        player.sendPluginMessage((Plugin)UARRestartCommands.this.main, UARRestartCommands.this.main.getProxyMessageChannel(), b.toByteArray());
                                    }
                                }
                                catch (final IOException e) {
                                    e.printStackTrace();
                                }
                            }
                        }.runTaskLater((Plugin)UARRestartCommands.this.main, 1L);
                    }
                    else {
                        new BukkitRunnable() {
                            public void run() {
                                final ByteArrayOutputStream b = new ByteArrayOutputStream();
                                final DataOutputStream out = new DataOutputStream(b);
                                try {
                                    out.writeUTF(command);
                                    final Iterator iterator = UARRestartCommands.this.main.getServer().getOnlinePlayers().iterator();
                                    if (iterator.hasNext()) {
                                        final Player player = (Player)iterator.next();
                                        player.sendPluginMessage((Plugin)UARRestartCommands.this.main, UARRestartCommands.this.main.getProxyMessageChannel(), b.toByteArray());
                                    }
                                }
                                catch (final IOException e) {
                                    e.printStackTrace();
                                }
                            }
                        }.runTaskLater((Plugin)UARRestartCommands.this.main, 1L);
                    }
                }
                for (final String command : UARRestartCommands.this.main.getNHandler().getCacheHandler().getNormalBukkitCommands()) {
                    if (InnerAPI.isDaySpecific(command)) {
                        final String specificDay2 = InnerAPI.getDaySpecificDay(command);
                        if (!specificDay2.equalsIgnoreCase(UARRestartCommands.this.main.getNHandler().getCacheHandler().getToday())) {
                            continue;
                        }
                        final String commandWithoutDay2 = InnerAPI.stripDay(command, specificDay2);
                        new BukkitRunnable() {
                            public void run() {
                                Bukkit.getServer().dispatchCommand((CommandSender)Bukkit.getConsoleSender(), commandWithoutDay2);
                            }
                        }.runTaskLater((Plugin)UARRestartCommands.this.main, 30L);
                    }
                    else {
                        new BukkitRunnable() {
                            public void run() {
                                Bukkit.getServer().dispatchCommand((CommandSender)Bukkit.getConsoleSender(), command);
                            }
                        }.runTaskLater((Plugin)UARRestartCommands.this.main, 30L);
                    }
                }
            }
        }.runTaskLater((Plugin)this.main, 5L);
    }
}
