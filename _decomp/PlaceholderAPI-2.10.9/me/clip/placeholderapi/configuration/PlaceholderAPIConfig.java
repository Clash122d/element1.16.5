// 
// Decompiled by Procyon v0.6.0
// 

package me.clip.placeholderapi.configuration;

import java.util.Optional;
import org.jetbrains.annotations.NotNull;
import me.clip.placeholderapi.PlaceholderAPIPlugin;

public final class PlaceholderAPIConfig
{
    @NotNull
    private final PlaceholderAPIPlugin plugin;
    
    public PlaceholderAPIConfig(@NotNull final PlaceholderAPIPlugin plugin) {
        this.plugin = plugin;
    }
    
    public boolean checkUpdates() {
        return this.plugin.getConfig().getBoolean("check_updates");
    }
    
    public boolean cloudAllowUnverifiedExpansions() {
        return this.plugin.getConfig().getBoolean("cloud_allow_unverified_expansions");
    }
    
    public boolean isCloudEnabled() {
        return this.plugin.getConfig().getBoolean("cloud_enabled");
    }
    
    public void setCloudEnabled(final boolean state) {
        this.plugin.getConfig().set("cloud_enabled", (Object)state);
        this.plugin.saveConfig();
    }
    
    public boolean isDebugMode() {
        return this.plugin.getConfig().getBoolean("debug", false);
    }
    
    public Optional<ExpansionSort> getExpansionSort() {
        final String option = this.plugin.getConfig().getString("cloud_sorting", ExpansionSort.LATEST.name());
        try {
            return Optional.of(ExpansionSort.valueOf(option.toUpperCase()));
        }
        catch (final IllegalArgumentException ignored) {
            return Optional.empty();
        }
    }
    
    @NotNull
    public String dateFormat() {
        return this.plugin.getConfig().getString("date_format", "MM/dd/yy HH:mm:ss");
    }
    
    @NotNull
    public String booleanTrue() {
        return this.plugin.getConfig().getString("boolean.true", "true");
    }
    
    @NotNull
    public String booleanFalse() {
        return this.plugin.getConfig().getString("boolean.false", "false");
    }
}
