// 
// Decompiled by Procyon v0.6.0
// 

package dev.lone.itemsadder;

import java.io.InputStream;
import org.bukkit.plugin.Plugin;
import java.io.IOException;
import java.util.Scanner;
import java.net.URL;
import org.bukkit.Bukkit;
import org.bukkit.util.Consumer;
import org.bukkit.plugin.java.JavaPlugin;

public class d
{
    private JavaPlugin BL;
    private int BM;
    
    public d(final JavaPlugin bl, final int bm) {
        this.BL = bl;
        this.BM = bm;
    }
    
    public void a(final Consumer<String> consumer) {
        Bukkit.getScheduler().runTaskAsynchronously((Plugin)this.BL, () -> {
            try {
                new URL("https://api.spigotmc.org/legacy/update.php?resource=" + this.BM).openStream();
                try {
                    final InputStream source;
                    try (final Scanner scanner = new Scanner(source)) {
                        if (scanner.hasNext()) {
                            consumer2.accept((Object)scanner.next());
                        }
                    }
                    if (source != null) {
                        source.close();
                    }
                }
                catch (final Throwable t2) {
                    final InputStream source;
                    if (source != null) {
                        try {
                            source.close();
                        }
                        catch (final Throwable exception2) {
                            t2.addSuppressed(exception2);
                        }
                    }
                    throw t2;
                }
            }
            catch (final IOException ex) {
                this.BL.getLogger().info("Cannot look for updates: " + ex.getMessage());
            }
        });
    }
}
