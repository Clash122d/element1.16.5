// 
// Decompiled by Procyon v0.6.0
// 

package me.clip.placeholderapi.updatechecker;

import org.bukkit.event.EventPriority;
import org.bukkit.event.EventHandler;
import org.bukkit.command.CommandSender;
import me.clip.placeholderapi.util.Msg;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.plugin.Plugin;
import java.io.Reader;
import java.io.InputStreamReader;
import java.io.BufferedReader;
import java.net.URL;
import javax.net.ssl.HttpsURLConnection;
import org.bukkit.Bukkit;
import me.clip.placeholderapi.PlaceholderAPIPlugin;
import org.bukkit.event.Listener;

public class UpdateChecker implements Listener
{
    private final int RESOURCE_ID = 6245;
    private final PlaceholderAPIPlugin plugin;
    private final String pluginVersion;
    private String spigotVersion;
    private boolean updateAvailable;
    
    public UpdateChecker(final PlaceholderAPIPlugin i) {
        this.plugin = i;
        this.pluginVersion = i.getDescription().getVersion();
    }
    
    public boolean hasUpdateAvailable() {
        return this.updateAvailable;
    }
    
    public String getSpigotVersion() {
        return this.spigotVersion;
    }
    
    public void fetch() {
        Bukkit.getScheduler().runTaskAsynchronously((Plugin)this.plugin, () -> {
            try {
                final HttpsURLConnection con = (HttpsURLConnection)new URL("https://api.spigotmc.org/legacy/update.php?resource=6245").openConnection();
                con.setRequestMethod("GET");
                new BufferedReader(new InputStreamReader(con.getInputStream()));
                final BufferedReader bufferedReader;
                this.spigotVersion = bufferedReader.readLine();
            }
            catch (final Exception ex) {
                this.plugin.getLogger().info("Failed to check for updates on spigot.");
                return;
            }
            if (this.spigotVersion != null && !this.spigotVersion.isEmpty()) {
                if (!(!(this.updateAvailable = this.spigotIsNewer()))) {
                    Bukkit.getScheduler().runTask((Plugin)this.plugin, () -> {
                        this.plugin.getLogger().info("An update for PlaceholderAPI (v" + this.getSpigotVersion() + ") is available at:");
                        this.plugin.getLogger().info("https://www.spigotmc.org/resources/placeholderapi.6245/");
                        Bukkit.getPluginManager().registerEvents((Listener)this, (Plugin)this.plugin);
                    });
                }
            }
        });
    }
    
    private boolean spigotIsNewer() {
        if (this.spigotVersion == null || this.spigotVersion.isEmpty()) {
            return false;
        }
        final String plV = this.toReadable(this.pluginVersion);
        final String spV = this.toReadable(this.spigotVersion);
        return plV.compareTo(spV) < 0;
    }
    
    private String toReadable(String version) {
        if (version.contains("-DEV-")) {
            version = version.split("-DEV-")[0];
        }
        return version.replaceAll("\\.", "");
    }
    
    @EventHandler(priority = EventPriority.MONITOR)
    public void onJoin(final PlayerJoinEvent e) {
        if (e.getPlayer().hasPermission("placeholderapi.updatenotify")) {
            Msg.msg((CommandSender)e.getPlayer(), "&bAn update for &fPlaceholder&7API &e(&fPlaceholder&7API &fv" + this.getSpigotVersion() + "&e)", "&bis available at &ehttps://www.spigotmc.org/resources/placeholderapi.6245/");
        }
    }
}
