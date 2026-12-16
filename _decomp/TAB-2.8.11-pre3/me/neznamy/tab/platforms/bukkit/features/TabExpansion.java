// 
// Decompiled by Procyon v0.6.0
// 

package me.neznamy.tab.platforms.bukkit.features;

import java.util.Map;
import me.neznamy.tab.api.TabPlayer;
import me.neznamy.tab.shared.Property;
import me.neznamy.tab.shared.placeholders.Placeholder;
import me.neznamy.tab.platforms.bukkit.BukkitPlatform;
import me.neznamy.tab.shared.TAB;
import org.bukkit.entity.Player;
import org.bukkit.plugin.Plugin;
import org.bukkit.Bukkit;
import org.bukkit.plugin.java.JavaPlugin;
import me.clip.placeholderapi.expansion.PlaceholderExpansion;

public class TabExpansion extends PlaceholderExpansion
{
    private JavaPlugin plugin;
    
    public TabExpansion(final JavaPlugin plugin) {
        this.plugin = plugin;
        Bukkit.getScheduler().runTask((Plugin)plugin, () -> this.register());
    }
    
    public boolean persist() {
        return true;
    }
    
    public boolean canRegister() {
        return true;
    }
    
    public String getAuthor() {
        return this.plugin.getDescription().getAuthors().toString();
    }
    
    public String getIdentifier() {
        return "tab";
    }
    
    public String getVersion() {
        return this.plugin.getDescription().getVersion();
    }
    
    public String onPlaceholderRequest(final Player player, final String identifier) {
        if (player == null) {
            return "";
        }
        final TabPlayer p = TAB.getInstance().getPlayer(player.getUniqueId());
        if (identifier.equals("scoreboard_visible")) {
            return p.isScoreboardVisible() ? "Enabled" : "Disabled";
        }
        if (identifier.equals("bossbar_visible")) {
            return p.hasBossbarVisible() ? "Enabled" : "Disabled";
        }
        if (identifier.equals("ntpreview")) {
            return p.isPreviewingNametag() ? "Enabled" : "Disabled";
        }
        if (identifier.startsWith("replace_") && TAB.getInstance().getConfiguration().premiumconfig != null) {
            final String placeholder = "%" + identifier.substring(8) + "%";
            final String output = ((BukkitPlatform)TAB.getInstance().getPlatform()).setPlaceholders(player, placeholder);
            final Map<Object, String> replacements = TAB.getInstance().getConfiguration().premiumconfig.getConfigurationSection("placeholder-output-replacements." + placeholder);
            return Placeholder.findReplacement(replacements, output).replace("%value%", output);
        }
        if (identifier.startsWith("placeholder_")) {
            return new Property(p, "%" + identifier.substring(12) + "%").get();
        }
        final String placeholder = identifier.replace("_raw", "");
        final Property prop = p.getProperty(placeholder);
        if (prop == null) {
            return null;
        }
        if (identifier.endsWith("_raw")) {
            return prop.getCurrentRawValue();
        }
        return prop.lastReplacedValue;
    }
}
