// 
// Decompiled by Procyon v0.6.0
// 

package org.black_ixx.playerpoints.libs.rosegarden.manager;

import org.bukkit.event.EventHandler;
import org.bukkit.entity.Player;
import org.bukkit.command.CommandSender;
import org.black_ixx.playerpoints.libs.rosegarden.utils.StringPlaceholders;
import org.bukkit.event.player.PlayerJoinEvent;
import java.io.IOException;
import java.io.Reader;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.URL;
import org.black_ixx.playerpoints.libs.rosegarden.utils.RoseGardenUtils;
import org.black_ixx.playerpoints.libs.rosegarden.config.CommentedFileConfiguration;
import java.io.File;
import org.bukkit.plugin.Plugin;
import org.bukkit.Bukkit;
import org.black_ixx.playerpoints.libs.rosegarden.RosePlugin;
import org.bukkit.event.Listener;

public class PluginUpdateManager extends Manager implements Listener
{
    private static final String[] SNAPSHOT_HEADER;
    private boolean displayedSnapshotHeader;
    private String updateVersion;
    
    public PluginUpdateManager(final RosePlugin rosePlugin) {
        super(rosePlugin);
        Bukkit.getPluginManager().registerEvents((Listener)this, (Plugin)this.rosePlugin);
    }
    
    @Override
    public void reload() {
        if (this.rosePlugin.getSpigotId() == -1) {
            return;
        }
        final File configFile = new File(this.rosePlugin.getRoseGardenDataFolder(), "config.yml");
        final String currentVersion = this.rosePlugin.getDescription().getVersion();
        if (currentVersion.contains("-SNAPSHOT") && !this.displayedSnapshotHeader) {
            for (final String line : PluginUpdateManager.SNAPSHOT_HEADER) {
                this.rosePlugin.getLogger().warning(line);
            }
            this.displayedSnapshotHeader = true;
            return;
        }
        boolean firstLoad = false;
        final CommentedFileConfiguration configuration = CommentedFileConfiguration.loadConfiguration(configFile);
        if (!configuration.contains("check-updates")) {
            configuration.set("check-updates", true, "Should all plugins running RoseGarden check for updates?", "RoseGarden is a core library created by Rosewood Development");
            configuration.save(configFile);
            firstLoad = true;
        }
        if (firstLoad || !configuration.getBoolean("check-updates")) {
            return;
        }
        this.rosePlugin.getScheduler().runTaskAsync(() -> this.checkForUpdate(currentVersion));
    }
    
    private void checkForUpdate(final String currentVersion) {
        try {
            final String latestVersion = this.getLatestVersion();
            if (RoseGardenUtils.isUpdateAvailable(latestVersion, currentVersion)) {
                this.updateVersion = latestVersion;
                RoseGardenUtils.getLogger().info("An update for " + this.rosePlugin.getName() + " (v" + this.updateVersion + ") is available! You are running v" + currentVersion + ".");
            }
        }
        catch (final Exception e) {
            RoseGardenUtils.getLogger().warning("An error occurred checking for an update. There is either no established internet connection or the Spigot API is down.");
        }
    }
    
    @Override
    public void disable() {
    }
    
    private String getLatestVersion() throws IOException {
        final URL spigot = new URL("https://api.spigotmc.org/legacy/update.php?resource=" + this.rosePlugin.getSpigotId());
        try (final BufferedReader reader = new BufferedReader(new InputStreamReader(spigot.openStream()))) {
            return reader.readLine();
        }
    }
    
    public String getUpdateVersion() {
        return this.updateVersion;
    }
    
    @EventHandler
    public void onPlayerJoin(final PlayerJoinEvent event) {
        final Player player = event.getPlayer();
        if (this.updateVersion == null || !player.isOp()) {
            return;
        }
        final String website = this.rosePlugin.getDescription().getWebsite();
        final String updateMessage = "&eAn update for <g:#8A2387:#E94057:#F27121>" + this.rosePlugin.getName() + " &e(&b%new%&e) is available! You are running &b%current%&e." + ((website != null) ? (" " + website) : "");
        final StringPlaceholders placeholders = StringPlaceholders.of("new", this.updateVersion, "current", this.rosePlugin.getDescription().getVersion());
        RoseGardenUtils.sendMessage((CommandSender)player, updateMessage, placeholders);
    }
    
    static {
        SNAPSHOT_HEADER = new String[] { "================================================", " You are currently running a DEVELOPMENT BUILD!", " These types of builds are not meant to be run", " on a production server, and are not supported.", "================================================" };
    }
}
