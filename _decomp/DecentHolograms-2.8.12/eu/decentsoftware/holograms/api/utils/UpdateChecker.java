// 
// Decompiled by Procyon v0.6.0
// 

package eu.decentsoftware.holograms.api.utils;

import java.io.InputStream;
import org.bukkit.plugin.Plugin;
import java.io.IOException;
import java.util.Scanner;
import java.net.URL;
import org.bukkit.Bukkit;
import java.util.function.Consumer;
import org.apache.commons.lang.Validate;
import org.bukkit.plugin.java.JavaPlugin;

public class UpdateChecker
{
    private final JavaPlugin plugin;
    private final int resourceId;
    
    public UpdateChecker(final JavaPlugin plugin, final int resourceId) {
        Validate.notNull((Object)plugin);
        this.plugin = plugin;
        this.resourceId = resourceId;
    }
    
    public void getVersion(final Consumer<String> consumer) {
        Bukkit.getScheduler().runTaskAsynchronously((Plugin)this.plugin, () -> {
            try {
                new URL("https://api.spigotmc.org/legacy/update.php?resource=" + this.resourceId);
                final URL url;
                try (final InputStream inputStream = url.openStream();
                     final Scanner scanner = new Scanner(inputStream)) {
                    if (scanner.hasNext() && consumer != null) {
                        consumer.accept(scanner.next());
                    }
                }
            }
            catch (final IOException exception) {
                Log.info("Unable to check for updates: " + exception.getMessage());
            }
        });
    }
}
