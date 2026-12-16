// 
// Decompiled by Procyon v0.6.0
// 

package fr.k0bus.creativemanager_libs.k0buscore.updater;

import java.net.URLConnection;
import java.util.Scanner;
import java.net.URL;
import org.bukkit.plugin.java.JavaPlugin;

public class UpdateChecker
{
    private final JavaPlugin plugin;
    private final Version version;
    private final Version spigotVersion;
    private final int resourceId;
    
    public UpdateChecker(final JavaPlugin plugin, final int resourceId) {
        this.plugin = plugin;
        this.version = new Version(this.plugin.getDescription().getVersion());
        this.resourceId = resourceId;
        this.spigotVersion = this.getVersion();
    }
    
    public Version getVersion() {
        try {
            final URL url = new URL("https://api.spigotmc.org/legacy/update.php?resource=" + this.resourceId);
            final URLConnection connection = url.openConnection();
            connection.setConnectTimeout(5000);
            final Scanner scanner = new Scanner(connection.getInputStream());
            if (scanner.hasNext()) {
                return new Version(scanner.next());
            }
        }
        catch (final Exception exception) {
            this.plugin.getLogger().info("Cannot look for updates: " + exception.getMessage());
        }
        return new Version("X");
    }
    
    public boolean isUpToDate() {
        return this.spigotVersion != null && this.spigotVersion.compareTo(this.version) < 0;
    }
    
    public boolean isStable() {
        return this.version.type.isStable();
    }
}
