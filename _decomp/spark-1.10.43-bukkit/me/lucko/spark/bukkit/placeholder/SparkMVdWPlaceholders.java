// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.spark.bukkit.placeholder;

import me.lucko.spark.common.util.SparkPlaceholder;
import be.maximvdw.placeholderapi.PlaceholderReplaceEvent;
import org.bukkit.plugin.Plugin;
import be.maximvdw.placeholderapi.PlaceholderAPI;
import me.lucko.spark.bukkit.BukkitSparkPlugin;
import me.lucko.spark.common.SparkPlatform;
import be.maximvdw.placeholderapi.PlaceholderReplacer;

public class SparkMVdWPlaceholders implements PlaceholderReplacer
{
    private final SparkPlatform platform;
    
    public SparkMVdWPlaceholders(final BukkitSparkPlugin plugin, final SparkPlatform platform) {
        this.platform = platform;
        PlaceholderAPI.registerPlaceholder((Plugin)plugin, "spark_*", (PlaceholderReplacer)this);
    }
    
    public String onPlaceholderReplace(final PlaceholderReplaceEvent event) {
        final String placeholder = event.getPlaceholder();
        if (!placeholder.startsWith("spark_")) {
            return null;
        }
        final String identifier = placeholder.substring("spark_".length());
        return SparkPlaceholder.resolveFormattingCode(this.platform, identifier);
    }
}
