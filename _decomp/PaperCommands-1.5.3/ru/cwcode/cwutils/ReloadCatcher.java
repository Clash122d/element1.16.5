// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.cwutils;

import org.bukkit.event.server.ServerLoadEvent;
import org.bukkit.event.EventHandler;
import org.bukkit.event.player.PlayerCommandPreprocessEvent;
import org.jetbrains.annotations.NotNull;
import org.bukkit.command.CommandSender;
import org.bukkit.Bukkit;
import org.bukkit.event.Listener;

public class ReloadCatcher implements Listener
{
    private static void sendWarning() {
        Bukkit.getLogger().severe(warningMessage());
    }
    
    private static void sendWarning(final CommandSender sender) {
        sender.sendMessage(warningMessage());
    }
    
    @NotNull
    private static String warningMessage() {
        return "Restarting a Minecraft server with the /reload confirm command can be dangerous, as it reloads all plugins and configuration files without completely rebooting the server. This can lead to: Loss of data or progress; Plugins not working correctly; Possible crashes and errors.";
    }
    
    @EventHandler
    void onCommandPreprocess(final PlayerCommandPreprocessEvent event) {
        if (event.getMessage().equals("/reload confirm")) {
            event.setCancelled(true);
            sendWarning((CommandSender)event.getPlayer());
        }
    }
    
    @EventHandler
    void onServerReload(final ServerLoadEvent event) {
        if (event.getType() == ServerLoadEvent.LoadType.RELOAD) {
            sendWarning();
            Bukkit.getServer().shutdown();
        }
    }
}
