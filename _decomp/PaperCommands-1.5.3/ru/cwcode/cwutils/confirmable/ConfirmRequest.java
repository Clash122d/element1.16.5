// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.cwutils.confirmable;

import org.bukkit.Bukkit;
import org.bukkit.plugin.java.JavaPlugin;
import org.bukkit.scheduler.BukkitTask;
import org.bukkit.command.CommandSender;
import org.bukkit.plugin.Plugin;

public class ConfirmRequest
{
    public Plugin plugin;
    CommandSender sender;
    String required;
    long ticksToExpire;
    BukkitTask expiredTask;
    Runnable onSuccess;
    Runnable onExpired;
    
    public ConfirmRequest(final CommandSender sender, final String required, final long millisToExpire) {
        this.expiredTask = null;
        this.onSuccess = null;
        this.onExpired = null;
        this.sender = sender;
        this.required = required;
        this.ticksToExpire = millisToExpire / 50L;
    }
    
    public void startTimer(final JavaPlugin plugin) {
        this.expiredTask = Bukkit.getScheduler().runTaskLater((Plugin)plugin, () -> {
            if (this.onExpired != null) {
                this.onExpired.run();
            }
            ConfirmAPI.requests.remove(this.sender, this);
            return;
        }, this.ticksToExpire);
        this.plugin = (Plugin)plugin;
    }
    
    public void stopTimer() {
        this.expiredTask.cancel();
    }
}
