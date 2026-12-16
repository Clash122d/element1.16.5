// 
// Decompiled by Procyon v0.6.0
// 

package dev.norska.uar.update;

import java.net.URLConnection;
import java.io.Reader;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.MalformedURLException;
import org.bukkit.plugin.java.JavaPlugin;
import java.net.URL;

public class UpdateChecker
{
    private final int project;
    private URL checkURL;
    private String newVersion;
    private final JavaPlugin plugin;
    
    public UpdateChecker(final JavaPlugin plugin, final int projectID) {
        this.plugin = plugin;
        this.newVersion = plugin.getDescription().getVersion();
        this.project = projectID;
        try {
            this.checkURL = new URL("https://api.polymart.org/v1/getResourceInfoSimple?resource_id=" + projectID + "&key=version");
        }
        catch (final MalformedURLException ex) {}
    }
    
    public int getProjectID() {
        return this.project;
    }
    
    public JavaPlugin getPlugin() {
        return this.plugin;
    }
    
    public String getLatestVersion() {
        return this.newVersion;
    }
    
    public boolean checkForUpdates() throws Exception {
        final URLConnection con = this.checkURL.openConnection();
        this.newVersion = new BufferedReader(new InputStreamReader(con.getInputStream())).readLine();
        return !this.plugin.getDescription().getVersion().equals(this.newVersion);
    }
}
