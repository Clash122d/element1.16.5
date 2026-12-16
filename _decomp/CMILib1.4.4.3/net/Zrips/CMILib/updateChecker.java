// 
// Decompiled by Procyon v0.6.0
// 

package net.Zrips.CMILib;

import java.io.InputStream;
import java.io.IOException;
import java.util.Scanner;
import java.net.URL;
import net.Zrips.CMILib.Version.Schedulers.CMIScheduler;
import java.util.function.Consumer;
import org.bukkit.plugin.java.JavaPlugin;

public class updateChecker
{
    private JavaPlugin plugin;
    private int resourceId;
    
    public updateChecker(final JavaPlugin plugin, final int resourceId) {
        this.plugin = plugin;
        this.resourceId = resourceId;
    }
    
    public void getVersion(final Consumer<String> consumer) {
        CMIScheduler.get().runTaskAsynchronously(() -> {
            try {
                new URL("https://api.spigotmc.org/legacy/update.php?resource=" + this.resourceId);
                final URL url;
                try (final InputStream inputStream = url.openStream();
                     final Scanner scanner = new Scanner(inputStream)) {
                    if (scanner.hasNext()) {
                        consumer.accept(scanner.next());
                    }
                }
            }
            catch (final IOException exception) {
                this.plugin.getLogger().info("Cannot look for updates: " + exception.getMessage());
            }
        });
    }
}
