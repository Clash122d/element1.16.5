// 
// Decompiled by Procyon v0.6.0
// 

package pk.ajneb97.api;

import org.bukkit.entity.Player;
import pk.ajneb97.PlayerKits;
import me.clip.placeholderapi.expansion.PlaceholderExpansion;

public class ExpansionPlayerKits extends PlaceholderExpansion
{
    private PlayerKits plugin;
    
    public ExpansionPlayerKits(final PlayerKits plugin) {
        this.plugin = plugin;
    }
    
    public boolean persist() {
        return true;
    }
    
    public boolean canRegister() {
        return true;
    }
    
    public String getAuthor() {
        return "Ajneb97";
    }
    
    public String getIdentifier() {
        return "playerkits";
    }
    
    public String getVersion() {
        return this.plugin.getDescription().getVersion();
    }
    
    public String onPlaceholderRequest(final Player player, final String identifier) {
        if (player == null) {
            return "";
        }
        if (!identifier.startsWith("cooldown_")) {
            return null;
        }
        final String kit = identifier.replace("cooldown_", "");
        final String result = PlayerKitsAPI.getCooldown(player, kit);
        if (result == null) {
            return "%playerkits_" + identifier + "%";
        }
        return result;
    }
}
