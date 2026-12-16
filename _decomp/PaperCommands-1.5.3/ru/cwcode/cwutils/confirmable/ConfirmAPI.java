// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.cwutils.confirmable;

import org.bukkit.plugin.Plugin;
import org.bukkit.event.Listener;
import org.bukkit.plugin.java.JavaPlugin;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.command.CommandSender;
import java.util.concurrent.ConcurrentHashMap;

public class ConfirmAPI
{
    static ConcurrentHashMap<CommandSender, ConfirmRequest> requests;
    
    public static ConfirmableBuilder requestBuilder(final CommandSender sender, final String confirmableString, final long timeToConfirm) {
        return new ConfirmableBuilder(sender, confirmableString, timeToConfirm);
    }
    
    public static String getString(final Player player) {
        return ConfirmAPI.requests.get(player).required;
    }
    
    public static boolean senderAffected(final Player player) {
        return ConfirmAPI.requests.containsKey(player);
    }
    
    public static void onSuccess(final Player player) {
        final ConfirmRequest confirmRequest = ConfirmAPI.requests.get(player);
        confirmRequest.stopTimer();
        Bukkit.getScheduler().runTask(confirmRequest.plugin, confirmRequest.onSuccess);
        ConfirmAPI.requests.remove(player);
    }
    
    static {
        ConfirmAPI.requests = new ConcurrentHashMap<CommandSender, ConfirmRequest>();
    }
    
    public static class ConfirmableBuilder
    {
        ConfirmRequest request;
        
        public ConfirmableBuilder(final CommandSender sender, final String confirmableString, final long ticksToRequest) {
            this.request = new ConfirmRequest(sender, confirmableString, ticksToRequest);
        }
        
        public ConfirmableBuilder success(final Runnable success) {
            this.request.onSuccess = success;
            return this;
        }
        
        public ConfirmableBuilder expired(final Runnable expired) {
            this.request.onExpired = expired;
            return this;
        }
        
        public void register(final JavaPlugin plugin) {
            ConfirmAPI.requests.put(this.request.sender, this.request);
            this.request.startTimer(plugin);
            if (!ChatOutListener.IS_REGISTERED) {
                Bukkit.getPluginManager().registerEvents((Listener)new ChatOutListener(), (Plugin)plugin);
                ChatOutListener.IS_REGISTERED = true;
            }
        }
    }
}
