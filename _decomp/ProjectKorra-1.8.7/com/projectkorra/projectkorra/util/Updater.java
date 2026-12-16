// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.util;

import java.io.IOException;
import java.io.Reader;
import java.io.InputStreamReader;
import java.io.BufferedReader;
import java.net.URLConnection;
import java.net.URL;
import org.bukkit.plugin.Plugin;

public class Updater
{
    private final String currentVersion;
    private final Plugin plugin;
    private final boolean checkUpdate;
    private final String pluginName;
    private URL url;
    private URLConnection urlc;
    private String updateVersion;
    
    public Updater(final Plugin plugin, final String URL, final boolean checkForUpdate) {
        this.plugin = plugin;
        this.checkUpdate = checkForUpdate;
        if (this.checkUpdate) {
            this.runAsync(plugin, () -> {
                try {
                    plugin.getLogger().info("Checking for updates...!");
                    this.url = new URL(URL);
                    (this.urlc = this.url.openConnection()).setRequestProperty("User-Agent", "Mozilla/5.0");
                    this.urlc.setConnectTimeout(30000);
                    try {
                        new BufferedReader(new InputStreamReader(this.urlc.getInputStream()));
                        final BufferedReader bufferedReader;
                        final BufferedReader reader = bufferedReader;
                        Label_0158_1: {
                            try {
                                while (true) {
                                    String line;
                                    do {
                                        reader.readLine();
                                        final String s;
                                        if ((line = s) != null) {
                                            continue;
                                        }
                                        else {
                                            reader.close();
                                            break Label_0158_1;
                                        }
                                    } while (!line.toLowerCase().matches(".*<span class=\"u-muted\">[0-9\\. formcr+]{1,23}<\\/span>.*"));
                                    final String line2 = line.trim();
                                    this.updateVersion = line2.split("<span class=\"u-muted\">")[1].split("<\\/span>")[0];
                                    continue;
                                }
                            }
                            catch (final Throwable t) {
                                try {
                                    reader.close();
                                }
                                catch (final Throwable exception) {
                                    t.addSuppressed(exception);
                                }
                                throw t;
                            }
                        }
                    }
                    catch (final IOException e) {
                        e.printStackTrace();
                    }
                }
                catch (final IOException e2) {
                    plugin.getLogger().info("Could not connect to projectkorra.com");
                }
                this.checkUpdate();
                return;
            });
        }
        this.currentVersion = plugin.getDescription().getVersion();
        this.pluginName = plugin.getDescription().getName();
    }
    
    private void runAsync(final Plugin plugin, final Runnable run) {
        plugin.getServer().getScheduler().runTaskAsynchronously(plugin, run);
    }
    
    public void checkUpdate() {
        if (!this.isEnabled()) {
            return;
        }
        if (this.getUpdateVersion() == null) {
            this.plugin.getLogger().info("Something went wrong while trying to retrieve the latest version.");
            return;
        }
        if (this.updateAvailable()) {
            this.plugin.getLogger().info("===================[Update Available]===================");
            this.plugin.getLogger().info("You are running version " + this.getCurrentVersion());
            this.plugin.getLogger().info("The latest version available is " + this.getUpdateVersion());
        }
        else {
            this.plugin.getLogger().info("You are running the latest version of " + this.pluginName);
        }
    }
    
    public String getUpdateVersion() {
        return this.updateVersion;
    }
    
    public boolean updateAvailable() {
        final String updateVersion = this.getUpdateVersion();
        if (updateVersion == null) {
            return false;
        }
        final String numericUpdateVersion = updateVersion.split(" ")[0];
        final String numericCurrentVersion = this.currentVersion.split(" ")[0];
        final int currentNumber = Integer.parseInt(numericCurrentVersion.replaceAll("[^\\d]", ""));
        final int updateNumber = Integer.parseInt(numericUpdateVersion.replaceAll("[^\\d]", ""));
        return currentNumber < updateNumber || this.currentVersion.hashCode() != updateVersion.hashCode();
    }
    
    public URL getUrl() {
        return this.url;
    }
    
    public String getCurrentVersion() {
        return this.currentVersion;
    }
    
    public boolean isEnabled() {
        return this.checkUpdate;
    }
}
