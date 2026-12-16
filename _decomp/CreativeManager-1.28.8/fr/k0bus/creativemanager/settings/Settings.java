// 
// Decompiled by Procyon v0.6.0
// 

package fr.k0bus.creativemanager.settings;

import fr.k0bus.creativemanager_libs.k0buscore.utils.StringUtils;
import java.util.List;
import org.bukkit.plugin.java.JavaPlugin;
import fr.k0bus.creativemanager.CreativeManager;
import fr.k0bus.creativemanager_libs.k0buscore.config.Configuration;

public class Settings extends Configuration
{
    public Settings(final CreativeManager instance) {
        super("config.yml", instance);
    }
    
    public boolean isLogged() {
        return this.getBoolean("log");
    }
    
    public boolean getProtection(final Protections protections) {
        return this.getBoolean("protections." + protections.getName());
    }
    
    public void setProtection(final Protections protections, final boolean value) {
        this.set("protections." + protections.getName(), value);
    }
    
    public boolean creativeInvEnable() {
        return this.getBoolean("inventory.creative");
    }
    
    public boolean adventureInvEnable() {
        return this.getBoolean("inventory.adventure");
    }
    
    public boolean spectatorInvEnable() {
        return this.getBoolean("inventory.spectator");
    }
    
    public List<String> getPlaceBL() {
        return this.getStringList("blacklist.place");
    }
    
    public List<String> getUseBL() {
        return this.getStringList("blacklist.use");
    }
    
    public List<String> getUseBlockBL() {
        return this.getStringList("blacklist.useblock");
    }
    
    public List<String> getGetBL() {
        return this.getStringList("blacklist.get");
    }
    
    public List<String> getBreakBL() {
        return this.getStringList("blacklist.break");
    }
    
    public List<String> getCommandBL() {
        return this.getStringList("blacklist.commands");
    }
    
    public List<String> getLore() {
        return this.getStringList("creative-lore");
    }
    
    public String getLang() {
        return this.getString("lang");
    }
    
    public String getTag() {
        return StringUtils.translateColor(this.getString("tag"));
    }
}
