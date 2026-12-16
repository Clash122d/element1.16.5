// 
// Decompiled by Procyon v0.6.0
// 

package dev.norska.uar.hooks;

import dev.norska.uar.api.UARAPI;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;
import dev.norska.uar.UltimateAutoRestart;
import me.clip.placeholderapi.expansion.PlaceholderExpansion;

public class UARPlaceholderAPI extends PlaceholderExpansion
{
    private final UltimateAutoRestart main;
    
    public UARPlaceholderAPI(final UltimateAutoRestart main) {
        this.main = main;
    }
    
    public boolean canRegister() {
        return true;
    }
    
    @NotNull
    public String getAuthor() {
        return "www.norska.dev";
    }
    
    @NotNull
    public String getIdentifier() {
        return "ultimateautorestart";
    }
    
    @NotNull
    public String getVersion() {
        return this.main.getDescription().getVersion();
    }
    
    public String onPlaceholderRequest(final Player player, final String identifier) {
        if (identifier.equalsIgnoreCase("seconds")) {
            return Integer.toString(UARAPI.getInterval(this.main));
        }
        if (identifier.equalsIgnoreCase("formatted")) {
            return this.main.getNUtils().convertSecondsToFormattedString(this.main, UARAPI.getInterval(this.main));
        }
        if (identifier.equalsIgnoreCase("last_seconds")) {
            return Integer.toString(this.main.getAfterRestartTask().getAfterRebootCounter());
        }
        if (identifier.equalsIgnoreCase("last_formatted")) {
            return this.main.getNUtils().convertSecondsToFormattedString(this.main, this.main.getAfterRestartTask().getAfterRebootCounter());
        }
        return null;
    }
    
    public boolean persist() {
        return true;
    }
}
