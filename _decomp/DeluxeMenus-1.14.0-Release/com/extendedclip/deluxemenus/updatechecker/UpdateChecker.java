// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.updatechecker;

import java.util.regex.Pattern;
import java.util.logging.Level;
import com.extendedclip.deluxemenus.utils.DebugLevel;
import java.io.Reader;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.URL;
import java.net.HttpURLConnection;
import org.bukkit.event.EventPriority;
import org.bukkit.event.EventHandler;
import org.bukkit.entity.Player;
import org.bukkit.command.CommandSender;
import com.extendedclip.deluxemenus.utils.Messages;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.Bukkit;
import org.bukkit.plugin.Plugin;
import org.bukkit.scheduler.BukkitRunnable;
import org.jetbrains.annotations.NotNull;
import com.extendedclip.deluxemenus.DeluxeMenus;
import com.extendedclip.deluxemenus.libs.adventure.adventure.text.TextReplacementConfig;
import org.bukkit.event.Listener;

public class UpdateChecker implements Listener
{
    private static final TextReplacementConfig.Builder LATEST_VERSION_REPLACER_BUILDER;
    private static final TextReplacementConfig.Builder CURRENT_VERSION_REPLACER_BUILDER;
    final int resourceId = 11734;
    private final DeluxeMenus plugin;
    private String latestVersion;
    private boolean updateAvailable;
    
    public UpdateChecker(@NotNull final DeluxeMenus instance) {
        this.latestVersion = null;
        this.updateAvailable = false;
        this.plugin = instance;
        new BukkitRunnable() {
            public void run() {
                if (UpdateChecker.this.check()) {
                    new BukkitRunnable() {
                        public void run() {
                            UpdateChecker.this.register();
                        }
                    }.runTask((Plugin)UpdateChecker.this.plugin);
                }
            }
        }.runTaskAsynchronously((Plugin)this.plugin);
    }
    
    private void register() {
        Bukkit.getPluginManager().registerEvents((Listener)this, (Plugin)this.plugin);
    }
    
    @EventHandler(priority = EventPriority.MONITOR)
    public void onJoin(@NotNull final PlayerJoinEvent event) {
        final Player player = event.getPlayer();
        if (!player.isOp()) {
            return;
        }
        if (!this.updateAvailable) {
            return;
        }
        this.plugin.sms((CommandSender)player, Messages.UPDATE_AVAILABLE.message().replaceText(UpdateChecker.CURRENT_VERSION_REPLACER_BUILDER.replacement(this.plugin.getDescription().getVersion()).build()).replaceText(UpdateChecker.LATEST_VERSION_REPLACER_BUILDER.replacement(this.getLatestVersion()).build()));
    }
    
    private String getSpigotVersion() {
        try {
            final HttpURLConnection connection = (HttpURLConnection)new URL("https://api.spigotmc.org/legacy/update.php?resource=11734").openConnection();
            connection.setDoOutput(true);
            connection.setRequestMethod("GET");
            return new BufferedReader(new InputStreamReader(connection.getInputStream())).readLine();
        }
        catch (final Exception ex) {
            DeluxeMenus.debug(DebugLevel.HIGH, Level.INFO, "Failed to check for update on spigot!");
            return null;
        }
    }
    
    public boolean check() {
        final String version = this.getSpigotVersion();
        if (version == null) {
            return false;
        }
        if (this.checkHigher(this.plugin.getDescription().getVersion(), version)) {
            this.latestVersion = version;
            return this.updateAvailable = true;
        }
        this.latestVersion = this.plugin.getDescription().getVersion();
        return this.updateAvailable = false;
    }
    
    public boolean updateAvailable() {
        return this.updateAvailable;
    }
    
    public String getLatestVersion() {
        return this.latestVersion;
    }
    
    private boolean checkHigher(@NotNull final String currentVersion, @NotNull final String newVersion) {
        return this.toReadable(currentVersion).compareTo(this.toReadable(newVersion)) < 0;
    }
    
    private String toReadable(@NotNull final String version) {
        final String[] split = Pattern.compile(".", 16).split(version.replace("v", ""));
        final StringBuilder versionBuilder = new StringBuilder();
        for (final String s : split) {
            versionBuilder.append(String.format("%4s", s));
        }
        return versionBuilder.toString();
    }
    
    static {
        LATEST_VERSION_REPLACER_BUILDER = TextReplacementConfig.builder().matchLiteral("<latest-version>");
        CURRENT_VERSION_REPLACER_BUILDER = TextReplacementConfig.builder().matchLiteral("<current-version>");
    }
}
