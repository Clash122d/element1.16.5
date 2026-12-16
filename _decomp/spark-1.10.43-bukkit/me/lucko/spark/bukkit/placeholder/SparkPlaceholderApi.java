// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.spark.bukkit.placeholder;

import me.lucko.spark.common.util.SparkPlaceholder;
import org.bukkit.OfflinePlayer;
import org.bukkit.entity.Player;
import me.lucko.spark.common.SparkPlatform;
import me.lucko.spark.bukkit.BukkitSparkPlugin;
import me.clip.placeholderapi.expansion.PlaceholderExpansion;

public class SparkPlaceholderApi extends PlaceholderExpansion
{
    private final BukkitSparkPlugin plugin;
    private final SparkPlatform platform;
    
    public SparkPlaceholderApi(final BukkitSparkPlugin plugin, final SparkPlatform platform) {
        this.plugin = plugin;
        this.platform = platform;
        this.register();
    }
    
    public String onPlaceholderRequest(final Player p, final String params) {
        return this.onRequest(null, params);
    }
    
    public String onRequest(final OfflinePlayer p, final String params) {
        return SparkPlaceholder.resolveFormattingCode(this.platform, params);
    }
    
    public String getIdentifier() {
        return "spark";
    }
    
    public String getAuthor() {
        return String.join(", ", this.plugin.getDescription().getAuthors());
    }
    
    public String getVersion() {
        return this.plugin.getVersion();
    }
    
    public boolean persist() {
        return true;
    }
    
    public boolean canRegister() {
        return true;
    }
}
