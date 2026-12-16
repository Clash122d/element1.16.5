// 
// Decompiled by Procyon v0.6.0
// 

package net.Zrips.CMILib.Placeholders;

import org.bukkit.entity.Player;
import net.Zrips.CMILib.commands.CommandsHandler;
import net.Zrips.CMILib.CMILib;
import me.clip.placeholderapi.expansion.PlaceholderExpansion;

public class PlaceholderAPIHook extends PlaceholderExpansion
{
    private CMILib plugin;
    
    public PlaceholderAPIHook(final CMILib plugin) {
        this.plugin = plugin;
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
        return CommandsHandler.getLabel();
    }
    
    public String getVersion() {
        return this.plugin.getDescription().getVersion();
    }
    
    public String onPlaceholderRequest(final Player player, final String identifier) {
        if (player == null) {
            return "";
        }
        final Placeholder.CMIPlaceHolders placeHolder = Placeholder.CMIPlaceHolders.getByName("%" + CommandsHandler.getLabel() + "_" + identifier + "%");
        if (placeHolder == null) {
            return null;
        }
        return this.plugin.getPlaceholderAPIManager().translateOwnPlaceHolder(player, "%cmi_" + identifier + "%");
    }
}
