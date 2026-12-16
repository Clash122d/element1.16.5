// 
// Decompiled by Procyon v0.6.0
// 

package com.onarandombox.MultiverseCore.utils;

import java.util.HashSet;
import org.bukkit.entity.Player;
import java.util.Collections;
import java.io.IOException;
import java.util.logging.Level;
import java.util.Iterator;
import java.util.Set;
import org.bukkit.configuration.ConfigurationSection;
import com.dumptruckman.minecraft.util.Logging;
import org.bukkit.configuration.file.YamlConfiguration;
import java.io.File;
import java.util.HashMap;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.Location;
import java.util.Map;
import com.onarandombox.MultiverseCore.MultiverseCore;

public class AnchorManager
{
    private MultiverseCore plugin;
    private Map<String, Location> anchors;
    private FileConfiguration anchorConfig;
    
    public AnchorManager(final MultiverseCore plugin) {
        this.plugin = plugin;
        this.anchors = new HashMap<String, Location>();
    }
    
    public void loadAnchors() {
        this.anchors = new HashMap<String, Location>();
        this.anchorConfig = (FileConfiguration)YamlConfiguration.loadConfiguration(new File(this.plugin.getDataFolder(), "anchors.yml"));
        this.ensureConfigIsPrepared();
        final ConfigurationSection anchorsSection = this.anchorConfig.getConfigurationSection("anchors");
        final Set<String> anchorKeys = anchorsSection.getKeys(false);
        for (final String key : anchorKeys) {
            final Location anchorLocation = this.plugin.getLocationManipulation().stringToLocation(anchorsSection.getString(key, ""));
            if (anchorLocation != null) {
                Logging.config("Loading anchor:  '%s'...", key);
                this.anchors.put(key, anchorLocation);
            }
            else {
                Logging.warning("The location for anchor '%s' is INVALID.", key);
            }
        }
    }
    
    private void ensureConfigIsPrepared() {
        if (this.anchorConfig.getConfigurationSection("anchors") == null) {
            this.anchorConfig.createSection("anchors");
        }
    }
    
    public boolean saveAnchors() {
        try {
            this.anchorConfig.save(new File(this.plugin.getDataFolder(), "anchors.yml"));
            return true;
        }
        catch (final IOException e) {
            this.plugin.log(Level.SEVERE, "Failed to save anchors.yml. Please check your file permissions.");
            return false;
        }
    }
    
    public Location getAnchorLocation(final String anchor) {
        if (this.anchors.containsKey(anchor)) {
            return this.anchors.get(anchor);
        }
        return null;
    }
    
    public boolean saveAnchorLocation(final String anchor, final String location) {
        final Location parsed = this.plugin.getLocationManipulation().stringToLocation(location);
        return parsed != null && this.saveAnchorLocation(anchor, parsed);
    }
    
    public boolean saveAnchorLocation(final String anchor, final Location l) {
        if (l == null) {
            return false;
        }
        this.anchorConfig.set("anchors." + anchor, (Object)this.plugin.getLocationManipulation().locationToString(l));
        this.anchors.put(anchor, l);
        return this.saveAnchors();
    }
    
    public Set<String> getAllAnchors() {
        return Collections.unmodifiableSet((Set<? extends String>)this.anchors.keySet());
    }
    
    public Set<String> getAnchors(final Player p) {
        if (p == null) {
            return this.anchors.keySet();
        }
        final Set<String> myAnchors = new HashSet<String>();
        for (final String anchor : this.anchors.keySet()) {
            final Location ancLoc = this.anchors.get(anchor);
            if (ancLoc == null) {
                continue;
            }
            final String worldPerm = "multiverse.access." + ancLoc.getWorld().getName();
            if (!this.plugin.getMVConfig().getEnforceAccess() || (this.plugin.getMVConfig().getEnforceAccess() && p.hasPermission(worldPerm))) {
                myAnchors.add(anchor);
            }
            else {
                Logging.finer(String.format("Not adding anchor %s to the list, user %s doesn't have the %s permission and 'enforceaccess' is enabled!", anchor, p.getName(), worldPerm), new Object[0]);
            }
        }
        return Collections.unmodifiableSet((Set<? extends String>)myAnchors);
    }
    
    public boolean deleteAnchor(final String s) {
        if (this.anchors.containsKey(s)) {
            this.anchors.remove(s);
            this.anchorConfig.set("anchors." + s, (Object)null);
            return this.saveAnchors();
        }
        return false;
    }
}
