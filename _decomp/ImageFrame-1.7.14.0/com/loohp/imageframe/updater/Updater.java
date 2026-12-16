// 
// Decompiled by Procyon v0.6.0
// 

package com.loohp.imageframe.updater;

import org.bukkit.event.EventHandler;
import org.bukkit.plugin.Plugin;
import com.loohp.imageframe.objectholders.Scheduler;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.Bukkit;
import com.loohp.imageframe.utils.HTTPRequestUtils;
import org.json.simple.JSONObject;
import com.loohp.imageframe.ImageFrame;
import net.md_5.bungee.api.chat.BaseComponent;
import net.md_5.bungee.api.chat.ClickEvent;
import net.md_5.bungee.api.chat.ComponentBuilder;
import net.md_5.bungee.api.chat.HoverEvent;
import net.md_5.bungee.api.chat.TextComponent;
import net.md_5.bungee.api.ChatColor;
import org.bukkit.entity.Player;
import org.bukkit.command.CommandSender;
import org.bukkit.event.Listener;

public class Updater implements Listener
{
    public static final String PLUGIN_NAME = "ImageFrame";
    
    public static void sendUpdateMessage(final CommandSender sender, final String version, final int spigotPluginId) {
        sendUpdateMessage(sender, version, spigotPluginId, false);
    }
    
    public static void sendUpdateMessage(final CommandSender sender, final String version, final int spigotPluginId, final boolean devbuild) {
        if (!version.equals("error")) {
            if (sender instanceof Player) {
                final Player player = (Player)sender;
                if (!devbuild) {
                    player.sendMessage(ChatColor.YELLOW + "[ImageFrame] A new version is available on SpigotMC: " + version);
                    final TextComponent url = new TextComponent(ChatColor.GOLD + "https://www.spigotmc.org/resources/" + spigotPluginId);
                    url.setHoverEvent(new HoverEvent(HoverEvent.Action.SHOW_TEXT, new ComponentBuilder(ChatColor.AQUA + "Click me!").create()));
                    url.setClickEvent(new ClickEvent(ClickEvent.Action.OPEN_URL, "https://www.spigotmc.org/resources/" + spigotPluginId));
                    player.spigot().sendMessage((BaseComponent)url);
                }
                else {
                    sender.sendMessage(ChatColor.GREEN + "[ImageFrame] You are running the latest release!");
                    final TextComponent url = new TextComponent(ChatColor.YELLOW + "[ImageFrame] However, a new Development Build is available if you want to try that!");
                    url.setHoverEvent(new HoverEvent(HoverEvent.Action.SHOW_TEXT, new ComponentBuilder(ChatColor.AQUA + "Click me!").create()));
                    url.setClickEvent(new ClickEvent(ClickEvent.Action.OPEN_URL, "https://ci.loohpjames.com/job/ImageFrame"));
                    player.spigot().sendMessage((BaseComponent)url);
                }
            }
            else if (!devbuild) {
                sender.sendMessage(ChatColor.YELLOW + "[ImageFrame] A new version is available on SpigotMC: " + version);
                sender.sendMessage(ChatColor.GOLD + "Download: https://www.spigotmc.org/resources/" + spigotPluginId);
            }
            else {
                sender.sendMessage(ChatColor.GREEN + "[ImageFrame] You are running the latest release!");
                sender.sendMessage(ChatColor.YELLOW + "[ImageFrame] However, a new Development Build is available if you want to try that!");
            }
        }
    }
    
    public static UpdaterResponse checkUpdate() {
        try {
            final String localPluginVersion = ImageFrame.plugin.getDescription().getVersion();
            final JSONObject response = (JSONObject)HTTPRequestUtils.getJSONResponse("https://api.loohpjames.com/spigot/data").get((Object)"ImageFrame");
            final String spigotPluginVersion = (String)((JSONObject)response.get((Object)"latestversion")).get((Object)"release");
            final String devBuildVersion = (String)((JSONObject)response.get((Object)"latestversion")).get((Object)"devbuild");
            final int spigotPluginId = (int)(long)((JSONObject)response.get((Object)"spigotmc")).get((Object)"pluginid");
            final int posOfThirdDot = localPluginVersion.indexOf(".", localPluginVersion.indexOf(".", localPluginVersion.indexOf(".") + 1) + 1);
            final Version currentDevBuild = new Version(localPluginVersion);
            final Version currentRelease = new Version(localPluginVersion.substring(0, (posOfThirdDot >= 0) ? posOfThirdDot : localPluginVersion.length()));
            final Version spigotmc = new Version(spigotPluginVersion);
            final Version devBuild = new Version(devBuildVersion);
            if (currentRelease.compareTo(spigotmc) < 0) {
                return new UpdaterResponse(spigotPluginVersion, spigotPluginId, currentDevBuild.compareTo(devBuild) >= 0);
            }
            return new UpdaterResponse("latest", spigotPluginId, currentDevBuild.compareTo(devBuild) >= 0);
        }
        catch (final Exception e) {
            Bukkit.getConsoleSender().sendMessage(ChatColor.RED + "[ImageFrame] Failed to check against \"api.loohpjames.com\" for the latest version.. It could be an internet issue or \"api.loohpjames.com\" is down. If you want disable the update checker, you can disable in config.yml, but we still highly-recommend you to keep your plugin up to date!");
            return new UpdaterResponse("error", -1, false);
        }
    }
    
    @EventHandler
    public void onJoin(final PlayerJoinEvent event) {
        Scheduler.runTaskLaterAsynchronously((Plugin)ImageFrame.plugin, () -> {
            if (ImageFrame.updaterEnabled) {
                final Player player = event.getPlayer();
                if (player.hasPermission("imageframe.update")) {
                    final UpdaterResponse version = checkUpdate();
                    if (!version.getResult().equals("latest")) {
                        sendUpdateMessage((CommandSender)player, version.getResult(), version.getSpigotPluginId());
                    }
                }
            }
        }, 100L);
    }
    
    public static class UpdaterResponse
    {
        private final String result;
        private final int spigotPluginId;
        private final boolean devBuildIsLatest;
        
        public UpdaterResponse(final String result, final int spigotPluginId, final boolean devBuildIsLatest) {
            this.result = result;
            this.spigotPluginId = spigotPluginId;
            this.devBuildIsLatest = devBuildIsLatest;
        }
        
        public String getResult() {
            return this.result;
        }
        
        public int getSpigotPluginId() {
            return this.spigotPluginId;
        }
        
        public boolean isDevBuildLatest() {
            return this.devBuildIsLatest;
        }
    }
}
