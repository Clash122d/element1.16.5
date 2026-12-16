// 
// Decompiled by Procyon v0.6.0
// 

package me.onlyfire.firefreeze.utils;

import java.net.HttpURLConnection;
import java.io.IOException;
import java.io.Reader;
import java.io.InputStreamReader;
import java.io.BufferedReader;
import java.net.URL;
import javax.net.ssl.HttpsURLConnection;
import me.onlyfire.firefreeze.Firefreeze;

public class FireFreezeUpdater
{
    private Firefreeze plugin;
    private int rId;
    private String pluginVersion;
    private boolean updateFound;
    
    public FireFreezeUpdater(final Firefreeze plugin, final int resourceId) {
        this.plugin = plugin;
        this.rId = resourceId;
        this.pluginVersion = plugin.getDescription().getVersion();
    }
    
    public void update() {
        this.plugin.getLogger().info("Checking for updates...");
        Tasks.runAsync(() -> {
            try {
                final HttpURLConnection connection = (HttpsURLConnection)new URL("https://api.spigotmc.org/legacy/update.php?resource=" + this.rId).openConnection();
                connection.setRequestProperty("User-Agent", "FireFreezeUpdater");
                new BufferedReader(new InputStreamReader(connection.getInputStream()));
                final BufferedReader bufferedReader;
                final String newVer = bufferedReader.readLine();
                this.updateFound = !newVer.equalsIgnoreCase(this.pluginVersion);
            }
            catch (final IOException exception) {
                exception.printStackTrace();
            }
            return;
        });
        if (this.updateFound) {
            this.plugin.getLogger().info("Found a new Update! Please download it at https://www.spigotmc.org/resources/77105/");
        }
        else {
            this.plugin.getLogger().info("No updates found.");
        }
    }
    
    public boolean updateAvailable() {
        return this.updateFound;
    }
}
